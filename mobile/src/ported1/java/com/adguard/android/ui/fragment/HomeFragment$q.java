package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;

    public HomeFragment$q(com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(1);
        this.e = homeFragment;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = it.a();
        I2.G$l item = (I2.G$l) object;
        if (item != null) {
            com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
            com.adguard.android.ui.fragment.HomeFragment$h item2 = com.adguard.android.ui.fragment.HomeFragment.G(homeFragment);
            if (item2 == null) {
                return;
            }
            item2.w(item);
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
