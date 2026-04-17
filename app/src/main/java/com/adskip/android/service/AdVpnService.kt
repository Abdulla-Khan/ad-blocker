package com.adskip.android.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.net.VpnService
import android.os.IBinder
import android.os.ParcelFileDescriptor
import android.util.Log
import androidx.core.app.NotificationCompat
import com.adskip.android.R
import com.adskip.android.data.BlockType
import com.adskip.android.data.EventLogger
import com.adskip.android.data.prefs.UserPreferences
import com.adskip.android.engine.DnsPacketParser
import com.adskip.android.engine.RuleEngine
import dagger.hilt.android.AndroidEntryPoint
import java.io.FileOutputStream
import java.io.FileInputStream
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class AdVpnService : VpnService() {
    @Inject
    lateinit var ruleEngine: RuleEngine

    @Inject
    lateinit var eventLogger: EventLogger

    private var vpnInterface: ParcelFileDescriptor? = null
    private var vpnJob: Job? = null
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startVpn()
            ACTION_STOP -> {
                stopVpn()
                stopSelf()
            }
        }
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? {
        return super.onBind(intent)
    }

    private fun startVpn() {
        // Safety fallback: disable experimental DNS interception path to avoid connectivity regressions.
        if (!DNS_EXPERIMENTAL_ENABLED) {
            Log.w(TAG, "DNS interception disabled (safe mode)")
            UserPreferences(this).setVpnEnabled(false)
            stopSelf()
            return
        }

        if (vpnInterface != null) return

        startForeground(NOTIFICATION_ID, buildNotification())

        vpnInterface = Builder()
            .addAddress(VPN_ADDRESS, 32)
            // DNS-only route: avoid capturing all device traffic.
            .addRoute(VPN_ADDRESS, 32)
            .addDnsServer(VPN_ADDRESS)
            .setSession("AdSkip")
            .setBlocking(true)
            .establish()

        if (vpnInterface == null) {
            Log.e(TAG, "Failed to establish VPN interface")
            stopSelf()
            return
        }

        UserPreferences(this).setVpnEnabled(true)
        vpnJob = scope.launch { runPacketLoop(vpnInterface!!) }
        Log.i(TAG, "VPN started")
    }

    private suspend fun runPacketLoop(fd: ParcelFileDescriptor) {
        val inputStream = FileInputStream(fd.fileDescriptor)
        val outputStream = FileOutputStream(fd.fileDescriptor)
        val buffer = ByteArray(BUFFER_SIZE)

        val forwardSocket = DatagramSocket().also { protect(it) }

        while (scope.isActive) {
            val length = try {
                inputStream.read(buffer)
            } catch (_: Exception) {
                break
            }
            if (length <= 0) continue

            val packet = buffer.copyOf(length)
            if (!isUdpDnsPacket(packet)) continue

            val ipHeaderLength = (packet[0].toInt() and 0x0F) * 4
            val udpPayload = packet.copyOfRange(ipHeaderLength + UDP_HEADER_SIZE, length)

            val domain = DnsPacketParser.extractQueryDomain(udpPayload)
            if (domain != null && ruleEngine.isBlockedDomain(domain)) {
                val nxDomainPayload = DnsPacketParser.buildNxDomainResponse(udpPayload)
                val response = wrapInIpUdp(
                    payload = nxDomainPayload,
                    original = packet,
                    swapSrcDst = true
                )
                outputStream.write(response)
                eventLogger.logBlocked(domain, BlockType.DNS)
                Log.d(TAG, "Blocked DNS query for $domain")
                continue
            }

            try {
                val queryPacket = DatagramPacket(
                    udpPayload,
                    udpPayload.size,
                    InetAddress.getByName(REAL_DNS),
                    DNS_PORT
                )
                forwardSocket.send(queryPacket)

                val responseBuffer = ByteArray(BUFFER_SIZE)
                val responsePacket = DatagramPacket(responseBuffer, responseBuffer.size)
                forwardSocket.soTimeout = 1500
                forwardSocket.receive(responsePacket)

                val wrappedResponse = wrapInIpUdp(
                    payload = responseBuffer.copyOf(responsePacket.length),
                    original = packet,
                    swapSrcDst = true
                )
                outputStream.write(wrappedResponse)
            } catch (e: Exception) {
                Log.w(TAG, "Failed to forward DNS query: ${e.message}")
            }
        }

        forwardSocket.close()
    }

    private fun stopVpn() {
        vpnJob?.cancel()
        vpnJob = null
        vpnInterface?.close()
        vpnInterface = null
        UserPreferences(this).setVpnEnabled(false)
        stopForeground(STOP_FOREGROUND_REMOVE)
        Log.i(TAG, "VPN stopped")
    }

    private fun isUdpDnsPacket(packet: ByteArray): Boolean {
        if (packet.size < MIN_IPV4_UDP_DNS_PACKET_SIZE) return false
        val protocol = packet[9].toInt() and 0xFF
        if (protocol != UDP_PROTOCOL) return false
        val ipHeaderLength = (packet[0].toInt() and 0x0F) * 4
        if (packet.size < ipHeaderLength + UDP_HEADER_SIZE) return false
        val destPort = ((packet[ipHeaderLength + 2].toInt() and 0xFF) shl 8) or
            (packet[ipHeaderLength + 3].toInt() and 0xFF)
        return destPort == DNS_PORT
    }

    private fun wrapInIpUdp(payload: ByteArray, original: ByteArray, swapSrcDst: Boolean): ByteArray {
        val ipHeaderLen = (original[0].toInt() and 0x0F) * 4
        val totalLength = ipHeaderLen + UDP_HEADER_SIZE + payload.size
        val result = ByteArray(totalLength)

        System.arraycopy(original, 0, result, 0, ipHeaderLen)
        result[2] = (totalLength shr 8).toByte()
        result[3] = (totalLength and 0xFF).toByte()
        // Reset then recompute IPv4 header checksum.
        result[10] = 0
        result[11] = 0

        val udpStart = ipHeaderLen
        if (swapSrcDst) {
            for (i in 0..3) {
                result[12 + i] = original[16 + i]
                result[16 + i] = original[12 + i]
            }

            result[udpStart] = original[ipHeaderLen + 2]
            result[udpStart + 1] = original[ipHeaderLen + 3]
            result[udpStart + 2] = original[ipHeaderLen]
            result[udpStart + 3] = original[ipHeaderLen + 1]
        } else {
            System.arraycopy(original, ipHeaderLen, result, udpStart, 4)
        }

        val udpLength = UDP_HEADER_SIZE + payload.size
        result[udpStart + 4] = (udpLength shr 8).toByte()
        result[udpStart + 5] = (udpLength and 0xFF).toByte()
        result[udpStart + 6] = 0
        result[udpStart + 7] = 0

        System.arraycopy(payload, 0, result, udpStart + UDP_HEADER_SIZE, payload.size)
        val ipChecksum = ipv4HeaderChecksum(result, ipHeaderLen)
        result[10] = (ipChecksum shr 8).toByte()
        result[11] = (ipChecksum and 0xFF).toByte()
        return result
    }

    private fun ipv4HeaderChecksum(packet: ByteArray, headerLen: Int): Int {
        var sum = 0L
        var i = 0
        while (i < headerLen) {
            if (i == 10) {
                i += 2
                continue
            }
            val word = ((packet[i].toInt() and 0xFF) shl 8) or (packet[i + 1].toInt() and 0xFF)
            sum += word.toLong()
            while ((sum and 0xFFFF0000L) != 0L) {
                sum = (sum and 0xFFFFL) + (sum shr 16)
            }
            i += 2
        }
        return (sum.inv() and 0xFFFFL).toInt()
    }

    private fun buildNotification(): Notification {
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_ID, "AdSkip VPN", NotificationManager.IMPORTANCE_LOW)
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_warning)
            .setContentTitle(getString(R.string.vpn_notification_title))
            .setContentText(getString(R.string.vpn_notification_body))
            .setOngoing(true)
            .build()
    }

    companion object {
        const val ACTION_START = "com.adskip.android.VPN_START"
        const val ACTION_STOP = "com.adskip.android.VPN_STOP"
        private const val CHANNEL_ID = "adskip_vpn"
        private const val NOTIFICATION_ID = 42
        private const val TAG = "AdSkip/VPN"
        private const val VPN_ADDRESS = "10.0.0.1"
        private const val BUFFER_SIZE = 32767
        private const val DNS_PORT = 53
        private const val REAL_DNS = "8.8.8.8"
        private const val UDP_PROTOCOL = 17
        private const val UDP_HEADER_SIZE = 8
        private const val MIN_IPV4_UDP_DNS_PACKET_SIZE = 28
        private const val DNS_EXPERIMENTAL_ENABLED = false
    }

    override fun onDestroy() {
        stopVpn()
        scope.cancel()
        super.onDestroy()
    }
}
