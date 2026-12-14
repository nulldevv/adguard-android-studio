package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment e;
    public final p1.d i;

    public TrackingProtectionFragment$s(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, p1.d item) {
        super(1);
        this.e = trackingProtectionFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.e;
        I2.b0 item = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(trackingProtectionFragment);
        p1.d item2 = this.i;
        item.D(item2, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
