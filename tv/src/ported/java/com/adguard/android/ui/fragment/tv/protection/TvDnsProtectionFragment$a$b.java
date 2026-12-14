package com.adguard.android.ui.fragment.tv.protection;

/** TvDnsProtectionFragment.kt */
public final class TvDnsProtectionFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment e;

    public TvDnsProtectionFragment$a$b(com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment tvDnsProtectionFragment) {
        super(1);
        this.e = tvDnsProtectionFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment tvDnsProtectionFragment = this.e;
        b2.v item = com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment.m(tvDnsProtectionFragment);
        item.k(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
