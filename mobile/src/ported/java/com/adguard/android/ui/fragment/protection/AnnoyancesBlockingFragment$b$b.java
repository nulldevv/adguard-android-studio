package com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt */
public final class AnnoyancesBlockingFragment$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a e;

    public AnnoyancesBlockingFragment$b$b(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item = this.e;
        p1.d item2 = item.b();
        int value = item2.b();
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item3 = it.i();
        p1.d item4 = item3.b();
        int value2 = item4.b();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b item = (com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
