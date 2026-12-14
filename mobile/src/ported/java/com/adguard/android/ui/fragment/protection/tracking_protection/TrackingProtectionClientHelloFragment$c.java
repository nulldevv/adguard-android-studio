package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionClientHelloFragment.kt */
public final class TrackingProtectionClientHelloFragment$c extends N4.y {
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy g;
    public final boolean h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment j;

    public TrackingProtectionClientHelloFragment$c(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, com.adguard.android.management.filtering.ClientHelloSplitStrategy strategy, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$a(trackingProtectionClientHelloFragment, strategy, flag, colorStrategy), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$b(strategy), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) strategy, "strategy");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.j = trackingProtectionClientHelloFragment;
        this.g = strategy;
        this.h = flag;
        this.i = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c item) {
        return item.i;
    }

    public static final boolean j(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c item) {
        return item.h;
    }

    public static final com.adguard.android.management.filtering.ClientHelloSplitStrategy k(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c item) {
        return item.g;
    }
}
