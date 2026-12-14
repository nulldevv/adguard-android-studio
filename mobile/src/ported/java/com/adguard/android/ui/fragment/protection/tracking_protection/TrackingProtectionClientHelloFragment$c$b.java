package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionClientHelloFragment.kt */
public final class TrackingProtectionClientHelloFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy e;

    public TrackingProtectionClientHelloFragment$c$b(com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy) {
        super(1);
        this.e = clientHelloSplitStrategy;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = this.e;
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy2 = com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c.k(it);
        if (clientHelloSplitStrategy != clientHelloSplitStrategy2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c item = (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
