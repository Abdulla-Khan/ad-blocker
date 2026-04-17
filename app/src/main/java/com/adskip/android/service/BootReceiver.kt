package com.adskip.android.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.adskip.android.data.prefs.UserPreferences

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action !in setOf(Intent.ACTION_BOOT_COMPLETED, Intent.ACTION_MY_PACKAGE_REPLACED)) {
            return
        }

        val prefs = UserPreferences(context)
        if (prefs.vpnEnabled) {
            val vpnIntent = Intent(context, AdVpnService::class.java).setAction(AdVpnService.ACTION_START)
            context.startForegroundService(vpnIntent)
        }

        Log.i(TAG, "Boot complete. VPN restarted: ${prefs.vpnEnabled}")
    }

    companion object {
        private const val TAG = "AdSkip/Boot"
    }
}
