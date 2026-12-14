package com.adguard.android.ui.fragment.protection;
import e7.E;
import e.g;
import C4.b;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$M extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment i;

    public TrackingProtectionFragment$M(String text, com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment) {
        super(1);
        this.e = text;
        this.i = trackingProtectionFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.P;
        String text = this.e;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.i;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a item2 = new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a(text, trackingProtectionFragment);
        item.C(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
