package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$H extends kotlin.jvm.internal.r implements t7.a {
    public final android.content.Context e;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment i;

    public TrackingProtectionFragment$H(android.content.Context context, com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment) {
        super(0);
        this.e = context;
        this.i = trackingProtectionFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        android.content.Context context = this.e;
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.i;
        z.e item2 = trackingProtectionFragment.Z();
        android.os.Bundle bundle2 = x3.c.i(bundle, (J3.k) item2);
        Class type = com.adguard.android.ui.activity.PromoActivity.class;
        g5.k.x(item, context, type, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
    }
}
