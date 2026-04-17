package com.adskip.android.engine;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/adskip/android/engine/RuleEngine;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "blockedDomains", "Ljava/util/concurrent/CopyOnWriteArraySet;", "", "extraAdActivityPatterns", "kotlin.jvm.PlatformType", "getDomainCount", "", "isAdActivityClass", "", "className", "isBlockedDomain", "domain", "loadBundledRules", "", "updateDomains", "newDomains", "", "Companion", "app_debug"})
public final class RuleEngine {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.CopyOnWriteArraySet<java.lang.String> blockedDomains = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.CopyOnWriteArraySet<java.lang.String> extraAdActivityPatterns = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "AdSkip/Rules";
    @org.jetbrains.annotations.NotNull()
    public static final com.adskip.android.engine.RuleEngine.Companion Companion = null;
    
    @javax.inject.Inject()
    public RuleEngine(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    public final boolean isBlockedDomain(@org.jetbrains.annotations.NotNull()
    java.lang.String domain) {
        return false;
    }
    
    public final boolean isAdActivityClass(@org.jetbrains.annotations.NotNull()
    java.lang.String className) {
        return false;
    }
    
    public final void updateDomains(@org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> newDomains) {
    }
    
    public final int getDomainCount() {
        return 0;
    }
    
    private final void loadBundledRules() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/adskip/android/engine/RuleEngine$Companion;", "", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}