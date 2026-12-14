package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$i$w$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.management.protection.PauseDuration e;
    public final com.adguard.android.ui.fragment.HomeFragment i;

    public HomeFragment$i$w$a(com.adguard.android.management.protection.PauseDuration pauseDuration, com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(1);
        this.e = pauseDuration;
        this.i = homeFragment;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        m7.a item2 = com.adguard.android.management.protection.PauseDuration.getEntries();
        item.f((java.util.List) item2);
        com.adguard.android.management.protection.PauseDuration pauseDuration = this.e;
        item.e((Object) pauseDuration);
        com.adguard.android.ui.fragment.HomeFragment$i$w$a$a item3 = com.adguard.android.ui.fragment.HomeFragment$i$w$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item3);
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.i;
        com.adguard.android.ui.fragment.HomeFragment$i$w$a$b item4 = new com.adguard.android.ui.fragment.HomeFragment$i$w$a$b(homeFragment);
        item.d((kotlin.jvm.functions.Function2) item4);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
