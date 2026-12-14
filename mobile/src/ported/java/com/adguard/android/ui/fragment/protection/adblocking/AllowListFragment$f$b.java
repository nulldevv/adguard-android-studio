package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$f$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment e;

    public AllowListFragment$f$b(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment) {
        super(1);
        this.e = allowListFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.e;
        I2.g item = com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.H(allowListFragment);
        item.v(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
