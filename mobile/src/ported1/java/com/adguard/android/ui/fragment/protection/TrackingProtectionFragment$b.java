package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$b extends N4.q {
    public final int g;
    public final boolean h;
    public final X4.a i;
    public final kotlin.jvm.functions.Function1 j;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment k;

    public TrackingProtectionFragment$b(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, int value, int value2, Integer integer, Object[] array, boolean flag, X4.a item, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b$a(value, value2, integer, flag, function1, item, array, function12), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b$b(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b$c(flag, item), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) array, "parameters");
        kotlin.jvm.internal.p.g((Object) item, "colorStrategy");
        kotlin.jvm.internal.p.g((Object) function1, "onCheckedChanged");
        kotlin.jvm.internal.p.g((Object) function12, "onClick");
        this.k = trackingProtectionFragment;
        this.g = value;
        this.h = flag;
        this.i = item;
        this.j = function12;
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
