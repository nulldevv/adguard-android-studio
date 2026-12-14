package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$f extends N4.v {
    public final int g;
    public final java.util.List h;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment i;

    public TrackingProtectionFragment$f(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, int value, int value2, java.util.List enabledFilters) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a(value, trackingProtectionFragment, value2, enabledFilters), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$b(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$c(enabledFilters), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) enabledFilters, "enabledFilters");
        this.i = trackingProtectionFragment;
        this.g = value;
        this.h = enabledFilters;
    }

    public final java.util.List i() {
        return this.h;
    }

    public final int j() {
        return this.g;
    }
}
