package com.adguard.android.ui.fragment;
import z.e;
import x3.c;
import e7.E;
import e.f;
import J3.k;

/** HomeFragment.kt */
public final class HomeFragment$C extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;

    public HomeFragment$C(com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(1);
        this.e = homeFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        int value = f.P;
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.e;
        e item = homeFragment2.f0();
        android.os.Bundle bundle2 = c.i(bundle, (k) item);
        com.adguard.android.ui.fragment.HomeFragment.L(homeFragment, value, bundle2);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        E item = E.a;
        return item;
    }
}
