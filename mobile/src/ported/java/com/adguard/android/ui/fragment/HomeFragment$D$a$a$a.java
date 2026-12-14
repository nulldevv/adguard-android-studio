package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$D$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final int i;

    public HomeFragment$D$a$a$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, int value) {
        super(1);
        this.e = homeFragment;
        this.i = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        int value = this.i;
        com.adguard.android.ui.fragment.HomeFragment$D$a$a$a$a item2 = new com.adguard.android.ui.fragment.HomeFragment$D$a$a$a$a(homeFragment, value);
        item.q((kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
