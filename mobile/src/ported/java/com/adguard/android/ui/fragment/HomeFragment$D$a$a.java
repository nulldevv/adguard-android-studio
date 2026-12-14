package com.adguard.android.ui.fragment;
import i5.d;
import e7.E;
import e.l;
import F4.c;
import C4.f;

/** HomeFragment.kt */
public final class HomeFragment$D$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final int i;

    public HomeFragment$D$a$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, int value) {
        super(1);
        this.e = homeFragment;
        this.i = value;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.Jb;
        item2.h(value);
        f item3 = item.h();
        int value2 = l.Ib;
        item3.g(value2);
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        int value3 = this.i;
        com.adguard.android.ui.fragment.HomeFragment$D$a$a$a item4 = new com.adguard.android.ui.fragment.HomeFragment$D$a$a$a(homeFragment, value3);
        item.d((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
