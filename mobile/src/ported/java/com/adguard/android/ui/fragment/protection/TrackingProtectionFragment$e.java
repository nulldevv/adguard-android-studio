package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$e extends N4.x {
    public int g;
    public final boolean h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment j;

    public TrackingProtectionFragment$e(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, int value, int value2, String[] array, boolean flag, X4.a item, kotlin.jvm.functions.Function1 function1) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a(value, value2, array, flag, function1, item), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$b(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$c(flag, item), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) array, "summaryParameters");
        kotlin.jvm.internal.p.g((Object) item, "colorStrategy");
        kotlin.jvm.internal.p.g((Object) function1, "onCheckedChanged");
        this.j = trackingProtectionFragment;
        this.g = value;
        this.h = flag;
        this.i = item;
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
