package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$E$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment e;
    public final android.widget.ImageView i;

    public TrackingProtectionFragment$E$a(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = trackingProtectionFragment;
        this.i = imageView;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.e;
        I2.b0 item = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(trackingProtectionFragment);
        item.A(flag);
        android.widget.ImageView imageView = this.i;
        if (imageView == null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment2 = this.e;
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.P(trackingProtectionFragment2, imageView, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
