package com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt */
public final class AnnoyancesBlockingFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment e;
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a i;

    public AnnoyancesBlockingFragment$b$a$a(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment, com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item) {
        super(1);
        this.e = annoyancesBlockingFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment = this.e;
        I2.h item = com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.E(annoyancesBlockingFragment);
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item2 = this.i;
        p1.d item3 = item2.b();
        item.l(item3, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
