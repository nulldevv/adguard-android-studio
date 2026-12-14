package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$i$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;
    public final I2.X$b i;

    public RegionalListsFragment$i$b$a(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, I2.X$b item) {
        super(1);
        this.e = regionalListsFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        I2.X item = com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.G(regionalListsFragment);
        I2.X$b item2 = this.i;
        java.util.List list = item2.b();
        item.m(list, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
