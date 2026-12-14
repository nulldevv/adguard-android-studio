package com.adguard.android.ui.fragment.protection;

/** BrowsingSecurityFragment.kt */
public final class BrowsingSecurityFragment$d$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment e;

    public BrowsingSecurityFragment$d$a(com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment) {
        super(0);
        this.e = browsingSecurityFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.C(browsingSecurityFragment);
        if (animationView == null) {
            com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment2 = this.e;
            android.view.View view = com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.D(browsingSecurityFragment2);
            if (view == null) {
                return;
            }
            W4.r.a(view, true);
            return;
        }
        animationView.d();
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment3 = this.e;
        android.view.View view2 = com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.D(browsingSecurityFragment3);
        if (view2 == null) {
            return;
        }
        W4.r.a(view2, true);
    }
}
