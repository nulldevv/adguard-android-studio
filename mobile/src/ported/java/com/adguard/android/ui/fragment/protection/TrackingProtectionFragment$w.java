package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$w extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment e;

    public TrackingProtectionFragment$w(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment) {
        super(1);
        this.e = trackingProtectionFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.e;
        I2.b0 item = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(trackingProtectionFragment);
        item.w(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
