package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionClientHelloFragment.kt */
public final class TrackingProtectionClientHelloFragment$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment e;
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy i;

    public TrackingProtectionClientHelloFragment$c$a$a(com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy) {
        super(1);
        this.e = trackingProtectionClientHelloFragment;
        this.i = clientHelloSplitStrategy;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment = this.e;
        I2.Z item = com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment.E(trackingProtectionClientHelloFragment);
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = this.i;
        item.j(clientHelloSplitStrategy);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
