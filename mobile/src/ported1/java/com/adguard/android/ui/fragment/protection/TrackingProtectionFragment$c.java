package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$c extends N4.q {
    public final int g;
    public final boolean h;
    public final int i;
    public final X4.a j;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment k;

    public TrackingProtectionFragment$c(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, int value, int value2, Integer integer, Object[] array, boolean flag, int value3, X4.a item, kotlin.jvm.functions.Function1 function1) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a(value, value2, integer, flag, function1, item, array, trackingProtectionFragment, value3), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$b(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$c(flag, item), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) array, "parameters");
        kotlin.jvm.internal.p.g((Object) item, "colorStrategy");
        kotlin.jvm.internal.p.g((Object) function1, "onCheckedChanged");
        this.k = trackingProtectionFragment;
        this.g = value;
        this.h = flag;
        this.i = value3;
        this.j = item;
    }

    public final boolean i() {
        return this.h;
    }

    public final X4.a j() {
        return this.j;
    }

    public final int k() {
        return this.g;
    }
}
