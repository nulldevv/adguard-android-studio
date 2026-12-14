package com.adguard.mobile.multikit.common.ui.extension;

/** LifecycleOwnerExtensions.kt */
public final class j {
    private j() {}

    public static final B3.b a(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        kotlin.jvm.internal.p.g((Object) lifecycleOwner, "<this>");
        com.adguard.mobile.multikit.common.ui.extension.OwnerConnector ownerConnector = new com.adguard.mobile.multikit.common.ui.extension.OwnerConnector();
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) ownerConnector);
        return ownerConnector;
    }
}
