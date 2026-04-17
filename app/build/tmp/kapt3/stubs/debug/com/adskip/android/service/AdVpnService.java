package com.adskip.android.service;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\"\u0010$\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0016J\u0016\u0010\'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010)J\b\u0010*\u001a\u00020#H\u0002J\b\u0010+\u001a\u00020#H\u0002J \u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u001dH\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2 = {"Lcom/adskip/android/service/AdVpnService;", "Landroid/net/VpnService;", "()V", "eventLogger", "Lcom/adskip/android/data/EventLogger;", "getEventLogger", "()Lcom/adskip/android/data/EventLogger;", "setEventLogger", "(Lcom/adskip/android/data/EventLogger;)V", "ruleEngine", "Lcom/adskip/android/engine/RuleEngine;", "getRuleEngine", "()Lcom/adskip/android/engine/RuleEngine;", "setRuleEngine", "(Lcom/adskip/android/engine/RuleEngine;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "vpnInterface", "Landroid/os/ParcelFileDescriptor;", "vpnJob", "Lkotlinx/coroutines/Job;", "buildNotification", "Landroid/app/Notification;", "ipv4HeaderChecksum", "", "packet", "", "headerLen", "isUdpDnsPacket", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onDestroy", "", "onStartCommand", "flags", "startId", "runPacketLoop", "fd", "(Landroid/os/ParcelFileDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startVpn", "stopVpn", "wrapInIpUdp", "payload", "original", "swapSrcDst", "Companion", "app_debug"})
public final class AdVpnService extends android.net.VpnService {
    @javax.inject.Inject()
    public com.adskip.android.engine.RuleEngine ruleEngine;
    @javax.inject.Inject()
    public com.adskip.android.data.EventLogger eventLogger;
    @org.jetbrains.annotations.Nullable()
    private android.os.ParcelFileDescriptor vpnInterface;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job vpnJob;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_START = "com.adskip.android.VPN_START";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STOP = "com.adskip.android.VPN_STOP";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "adskip_vpn";
    private static final int NOTIFICATION_ID = 42;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AdSkip/VPN";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String VPN_ADDRESS = "10.0.0.1";
    private static final int BUFFER_SIZE = 32767;
    private static final int DNS_PORT = 53;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String REAL_DNS = "8.8.8.8";
    private static final int UDP_PROTOCOL = 17;
    private static final int UDP_HEADER_SIZE = 8;
    private static final int MIN_IPV4_UDP_DNS_PACKET_SIZE = 28;
    private static final boolean DNS_EXPERIMENTAL_ENABLED = false;
    @org.jetbrains.annotations.NotNull()
    public static final com.adskip.android.service.AdVpnService.Companion Companion = null;
    
    public AdVpnService() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.adskip.android.engine.RuleEngine getRuleEngine() {
        return null;
    }
    
    public final void setRuleEngine(@org.jetbrains.annotations.NotNull()
    com.adskip.android.engine.RuleEngine p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.adskip.android.data.EventLogger getEventLogger() {
        return null;
    }
    
    public final void setEventLogger(@org.jetbrains.annotations.NotNull()
    com.adskip.android.data.EventLogger p0) {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.os.IBinder onBind(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
        return null;
    }
    
    private final void startVpn() {
    }
    
    private final java.lang.Object runPacketLoop(android.os.ParcelFileDescriptor fd, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final void stopVpn() {
    }
    
    private final boolean isUdpDnsPacket(byte[] packet) {
        return false;
    }
    
    private final byte[] wrapInIpUdp(byte[] payload, byte[] original, boolean swapSrcDst) {
        return null;
    }
    
    private final int ipv4HeaderChecksum(byte[] packet, int headerLen) {
        return 0;
    }
    
    private final android.app.Notification buildNotification() {
        return null;
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/adskip/android/service/AdVpnService$Companion;", "", "()V", "ACTION_START", "", "ACTION_STOP", "BUFFER_SIZE", "", "CHANNEL_ID", "DNS_EXPERIMENTAL_ENABLED", "", "DNS_PORT", "MIN_IPV4_UDP_DNS_PACKET_SIZE", "NOTIFICATION_ID", "REAL_DNS", "TAG", "UDP_HEADER_SIZE", "UDP_PROTOCOL", "VPN_ADDRESS", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}