package com.adguard.android.ui.fragment.protection;

/** BrowsingSecurityFragment.kt */
public final class BrowsingSecurityFragment$g extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment e;

    public BrowsingSecurityFragment$g(com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment) {
        super(0);
        this.e = browsingSecurityFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment = this.e;
        android.content.Context context = ((androidx.fragment.app.Fragment) browsingSecurityFragment).getContext();
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment2 = this.e;
        z.e item2 = browsingSecurityFragment2.N();
        android.os.Bundle bundle2 = x3.c.i(bundle, (J3.k) item2);
        Class type = com.adguard.android.ui.activity.PromoActivity.class;
        g5.k.x(item, context, type, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
    }
}
