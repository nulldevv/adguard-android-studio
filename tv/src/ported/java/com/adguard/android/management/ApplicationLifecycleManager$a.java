package com.adguard.android.management;

/** ApplicationLifecycleManager.kt */
public final class ApplicationLifecycleManager$a extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.ApplicationLifecycleManager e;

    public ApplicationLifecycleManager$a(com.adguard.android.management.ApplicationLifecycleManager applicationLifecycleManager) {
        super(0);
        this.e = applicationLifecycleManager;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        androidx.lifecycle.ProcessLifecycleOwner$Companion companion = androidx.lifecycle.ProcessLifecycleOwner.Companion;
        androidx.lifecycle.LifecycleOwner lifecycleOwner = companion.get();
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        com.adguard.android.management.ApplicationLifecycleManager applicationLifecycleManager = this.e;
        lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) applicationLifecycleManager);
    }
}
