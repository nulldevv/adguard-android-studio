package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment e;
    public final I2.b0$a i;

    public TrackingProtectionFragment$q(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, I2.b0$a item) {
        super(1);
        this.e = trackingProtectionFragment;
        this.i = item;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.e;
        I2.b0$a item = this.i;
        String text = item.g();
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.T(trackingProtectionFragment, text, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
