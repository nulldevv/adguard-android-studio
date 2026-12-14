package com.adguard.android.ui.fragment.protection;

/** BrowsingSecurityFragment.kt */
public final class BrowsingSecurityFragment$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment e;

    public BrowsingSecurityFragment$b$a(com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment) {
        super(1);
        this.e = browsingSecurityFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment = this.e;
        I2.o item = com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.G(browsingSecurityFragment);
        item.g(flag);
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment browsingSecurityFragment2 = this.e;
        I2.o item2 = com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.G(browsingSecurityFragment2);
        X4.a item3 = item2.f();
        com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.H(browsingSecurityFragment2, item3);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
