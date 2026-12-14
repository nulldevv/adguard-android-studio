package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment e;
    public final android.view.View i;

    public RegionalListsFragment$f$a(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment, android.view.View view) {
        super(1);
        this.e = regionalListsFragment;
        this.i = view;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment = this.e;
        I2.X item = com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.G(regionalListsFragment);
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment regionalListsFragment2 = this.e;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$a$a item2 = new com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$f$a$a(regionalListsFragment2, view);
        item.l(flag, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
