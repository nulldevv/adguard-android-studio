package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$E$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment i;

    public TrackingProtectionFragment$E$b(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment) {
        super(1);
        this.e = constructITS;
        this.i = trackingProtectionFragment;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        constructITS.setCheckedQuietly(false);
        g5.k item = g5.k.a;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = this.e;
        android.content.Context context = ((android.view.View) constructITS2).getContext();
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.i;
        z.e item2 = trackingProtectionFragment.Z();
        android.os.Bundle bundle2 = x3.c.i(bundle, (J3.k) item2);
        Class type = com.adguard.android.ui.activity.PromoActivity.class;
        g5.k.x(item, context, type, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
