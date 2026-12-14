package com.adguard.android.ui.fragment.protection;
import e7.E;
import e.g;
import C4.b;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$N extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment i;

    public TrackingProtectionFragment$N(int value, com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment) {
        super(1);
        this.e = value;
        this.i = trackingProtectionFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.R;
        int value2 = this.e;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.i;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a item2 = new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a(value2, trackingProtectionFragment);
        item.C(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
