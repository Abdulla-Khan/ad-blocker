package com.adskip.android.service;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010\'\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010(\u001a\u00020\u001aH\u0016J\b\u0010)\u001a\u00020\u001aH\u0016J\b\u0010*\u001a\u00020\u001aH\u0014J\b\u0010+\u001a\u00020\u001dH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006-"}, d2 = {"Lcom/adskip/android/service/AdAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "()V", "adActivityClasses", "", "", "closeButtonKeywords", "", "currentAdPackage", "eventLogger", "Lcom/adskip/android/data/EventLogger;", "getEventLogger", "()Lcom/adskip/android/data/EventLogger;", "setEventLogger", "(Lcom/adskip/android/data/EventLogger;)V", "handler", "Landroid/os/Handler;", "retryRunnable", "Ljava/lang/Runnable;", "ruleEngine", "Lcom/adskip/android/engine/RuleEngine;", "getRuleEngine", "()Lcom/adskip/android/engine/RuleEngine;", "setRuleEngine", "(Lcom/adskip/android/engine/RuleEngine;)V", "cancelRetry", "", "dismissAdWithRetry", "findAndTapCloseButton", "", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "handleWindowChange", "event", "Landroid/view/accessibility/AccessibilityEvent;", "isAdActivity", "className", "packageName", "isCloseButtonByPosition", "onAccessibilityEvent", "onDestroy", "onInterrupt", "onServiceConnected", "tryDismissCurrentAd", "Companion", "app_debug"})
public final class AdAccessibilityService extends android.accessibilityservice.AccessibilityService {
    @javax.inject.Inject()
    public com.adskip.android.engine.RuleEngine ruleEngine;
    @javax.inject.Inject()
    public com.adskip.android.data.EventLogger eventLogger;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<java.lang.String> adActivityClasses = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> closeButtonKeywords = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentAdPackage;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler handler = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Runnable retryRunnable;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AdSkip/Accessibility";
    private static final long RETRY_INTERVAL_MS = 500L;
    private static final int MAX_RETRY_ATTEMPTS = 8;
    @org.jetbrains.annotations.NotNull()
    public static final com.adskip.android.service.AdAccessibilityService.Companion Companion = null;
    
    public AdAccessibilityService() {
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
    public void onAccessibilityEvent(@org.jetbrains.annotations.Nullable()
    android.view.accessibility.AccessibilityEvent event) {
    }
    
    private final void handleWindowChange(android.view.accessibility.AccessibilityEvent event) {
    }
    
    private final boolean isAdActivity(java.lang.String className, java.lang.String packageName) {
        return false;
    }
    
    private final void dismissAdWithRetry() {
    }
    
    private final boolean tryDismissCurrentAd() {
        return false;
    }
    
    private final boolean findAndTapCloseButton(android.view.accessibility.AccessibilityNodeInfo node) {
        return false;
    }
    
    private final boolean isCloseButtonByPosition(android.view.accessibility.AccessibilityNodeInfo node) {
        return false;
    }
    
    private final void cancelRetry() {
    }
    
    @java.lang.Override()
    public void onInterrupt() {
    }
    
    @java.lang.Override()
    protected void onServiceConnected() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/adskip/android/service/AdAccessibilityService$Companion;", "", "()V", "MAX_RETRY_ATTEMPTS", "", "RETRY_INTERVAL_MS", "", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}