package com.adguard.android.ui.fragment.tv.protection;

/** TvBrowsingSecurityFragment.kt */
public final class TvBrowsingSecurityFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment e;

    public TvBrowsingSecurityFragment$a(com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment tvBrowsingSecurityFragment) {
        super(1);
        this.e = tvBrowsingSecurityFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment tvBrowsingSecurityFragment = this.e;
        X1.a item = com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment.m(tvBrowsingSecurityFragment);
        item.b(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
