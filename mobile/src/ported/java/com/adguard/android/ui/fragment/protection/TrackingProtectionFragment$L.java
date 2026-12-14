package com.adguard.android.ui.fragment.protection;
import e7.E;
import e.g;
import C4.b;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$L extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment e;
    public final String i;

    public TrackingProtectionFragment$L(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, String text) {
        super(1);
        this.e = trackingProtectionFragment;
        this.i = text;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.O;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.e;
        String text = this.i;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$L$a item2 = new com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$L$a(trackingProtectionFragment, text);
        item.C(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
