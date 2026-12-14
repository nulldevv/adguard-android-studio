package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$g$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment e;
    public final com.adguard.android.management.filtering.StealthModeLevel i;

    public TrackingProtectionFragment$g$a$a(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel) {
        super(1);
        this.e = trackingProtectionFragment;
        this.i = stealthModeLevel;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.e;
        I2.b0 item = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(trackingProtectionFragment);
        com.adguard.android.management.filtering.StealthModeLevel stealthModeLevel = this.i;
        item.B(stealthModeLevel);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
