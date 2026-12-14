package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$d extends N4.x {
    public final int g;
    public final boolean h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment j;

    public TrackingProtectionFragment$d(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, int value, int value2, boolean flag, X4.a colorStrategy, kotlin.jvm.functions.Function1 onCheckedChanged) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d$a(value, value2, flag, onCheckedChanged, colorStrategy), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d$b(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        kotlin.jvm.internal.p.g((Object) onCheckedChanged, "onCheckedChanged");
        this.j = trackingProtectionFragment;
        this.g = value;
        this.h = flag;
        this.i = colorStrategy;
    }

    public final boolean i() {
        return this.h;
    }

    public final X4.a j() {
        return this.i;
    }

    public final int k() {
        return this.g;
    }
}
