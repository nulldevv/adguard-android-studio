package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final android.view.View i;

    public HomeFragment$t(com.adguard.android.ui.fragment.HomeFragment homeFragment, android.view.View view) {
        super(1);
        this.e = homeFragment;
        this.i = view;
    }

    public final void a(C5.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        com.adguard.android.ui.fragment.HomeFragment$i item = com.adguard.android.ui.fragment.HomeFragment.H(homeFragment);
        if (item == null) {
            return;
        }
        android.view.View view = this.i;
        item.p(view, it);
    }

    public Object invoke(Object object) {
        C5.a item = (C5.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
