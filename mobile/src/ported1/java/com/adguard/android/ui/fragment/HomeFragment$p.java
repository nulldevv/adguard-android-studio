package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;

    public HomeFragment$p(com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(1);
        this.e = homeFragment;
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$initNavDestination");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        z.e item = homeFragment.f0();
        x3.c.i(bundle, (J3.k) item);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
