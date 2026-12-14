package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public class TrackingProtectionFragment$g extends N4.y {
    public final com.adguard.android.management.filtering.StealthModeLevel g;
    public final boolean h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment j;

    public TrackingProtectionFragment$g(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, com.adguard.android.management.filtering.StealthModeLevel protectionLevel, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$a(trackingProtectionFragment, protectionLevel, flag, colorStrategy), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$b(protectionLevel), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) protectionLevel, "protectionLevel");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.j = trackingProtectionFragment;
        this.g = protectionLevel;
        this.h = flag;
        this.i = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g item) {
        return item.i;
    }

    public static final com.adguard.android.management.filtering.StealthModeLevel j(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g item) {
        return item.g;
    }

    public static final boolean k(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g item) {
        return item.h;
    }
}
