package com.adguard.android.ui.fragment.protection;

/** BrowsingSecurityFragment.kt */
public final class BrowsingSecurityFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment e;

    public BrowsingSecurityFragment$c(com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment) {
        super(1);
        this.e = browsingSecurityFragment;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object it) {
        kotlin.jvm.internal.p.g(it, "it");
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment = this.e;
        android.content.Context context = ((androidx.fragment.app.Fragment) browsingSecurityFragment).getContext();
        if (context != null) {
            com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment2 = this.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.B(browsingSecurityFragment2);
            if (constructITS == null) {
                com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment3 = this.e;
                X4.a item = X4.a.GrayedOut;
                com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.H(browsingSecurityFragment3, item);
                com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment4 = this.e;
                com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.J(browsingSecurityFragment4);
                return;
            }
            com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment5 = this.e;
            com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$c$a item2 = new com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$c$a(constructITS, context, browsingSecurityFragment5);
            constructITS.w(false, (kotlin.jvm.functions.Function1) item2);
            com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment6 = this.e;
            X4.a item3 = X4.a.GrayedOut;
            com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.H(browsingSecurityFragment6, item3);
            com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment7 = this.e;
            com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.J(browsingSecurityFragment7);
            return;
        }
    }
}
