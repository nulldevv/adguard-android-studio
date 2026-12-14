package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$q extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment e;

    public AppsManagementFragment$q(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(0);
        this.e = appsManagementFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.e;
        android.content.Context context = ((androidx.fragment.app.Fragment) appsManagementFragment).getContext();
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment2 = this.e;
        z.e item2 = appsManagementFragment2.m0();
        android.os.Bundle bundle2 = x3.c.i(bundle, (J3.k) item2);
        Class type = com.adguard.android.ui.activity.PromoActivity.class;
        g5.k.x(item, context, type, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
    }
}
