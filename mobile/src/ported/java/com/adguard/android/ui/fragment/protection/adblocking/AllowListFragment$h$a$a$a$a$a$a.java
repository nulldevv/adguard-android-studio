package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$h$a$a$a$a$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment e;
    public final D4.j i;
    public final y4.b j;

    public AllowListFragment$h$a$a$a$a$a$a(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, D4.j item, y4.b item2) {
        super(0);
        this.e = allowListFragment;
        this.i = item;
        this.j = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.e;
        I2.g item = com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.H(allowListFragment);
        boolean flag = item.m();
        if (!flag) {
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment2 = this.e;
            com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.M(allowListFragment2);
            D4.j item2 = this.i;
            item2.stop();
            y4.b item3 = this.j;
            ((y4.d) item3).dismiss();
            return;
        }
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment3 = this.e;
        N4.Q item4 = com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.F(allowListFragment3);
        if (item4 == null) {
            D4.j item5 = this.i;
            item5.stop();
            y4.b item6 = this.j;
            ((y4.d) item6).dismiss();
            return;
        }
        item4.a();
        D4.j item7 = this.i;
        item7.stop();
        y4.b item8 = this.j;
        ((y4.d) item8).dismiss();
    }
}
