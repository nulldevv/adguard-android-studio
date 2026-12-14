package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$G$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.HomeFragment e;

    public HomeFragment$G$a$b(com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(2);
        this.e = homeFragment;
    }

    public final void a(z.e page, z.e referrer) {
        kotlin.jvm.internal.p.g((Object) page, "page");
        kotlin.jvm.internal.p.g((Object) referrer, "referrer");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        I2.G item = com.adguard.android.ui.fragment.HomeFragment.K(homeFragment);
        ((M5.a) item).b((J3.k) page, (J3.k) referrer);
    }

    public Object invoke(Object object, Object object2) {
        z.e item = (z.e) object;
        z.e item2 = (z.e) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
