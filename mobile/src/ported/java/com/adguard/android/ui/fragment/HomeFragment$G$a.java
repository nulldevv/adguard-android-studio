package com.adguard.android.ui.fragment;
import y4.d$f;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import e.g;
import P1.k0;
import P1.j0;
import I2.G$j;
import I2.G$i$b;
import I2.G$i;
import I2.G;
import C4.f;
import C4.b;
import C4.a;

/** HomeFragment.kt */
public final class HomeFragment$G$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final G$i$b i;
    public final t7.a j;

    public HomeFragment$G$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, G$i$b item, t7.a item2) {
        super(1);
        this.e = homeFragment;
        this.i = item;
        this.j = item2;
    }

    public static void a(t7.a item, y4.b item2) {
        com.adguard.android.ui.fragment.HomeFragment$G$a.d(item, item2);
    }

    public static void b(com.adguard.android.ui.fragment.HomeFragment homeFragment, G$i$b item, t7.a item2, y4.b item3) {
        com.adguard.android.ui.fragment.HomeFragment$G$a.e(homeFragment, item, item2, item3);
    }

    private static final void d(t7.a item, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$sendModalPageView");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.invoke();
    }

    public static final void e(com.adguard.android.ui.fragment.HomeFragment homeFragment, G$i$b item, t7.a item2, y4.b it) {
        kotlin.jvm.internal.p.g((Object) homeFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$config");
        kotlin.jvm.internal.p.g((Object) item2, "$queueElementDoneHandler");
        kotlin.jvm.internal.p.g((Object) it, "it");
        G item3 = com.adguard.android.ui.fragment.HomeFragment.K(homeFragment);
        G$j item4 = item3.a0();
        item4.g((G$i) item);
        item2.invoke();
    }

    public final void c(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        com.adguard.android.ui.fragment.HomeFragment$G$a$b item2 = new com.adguard.android.ui.fragment.HomeFragment$G$a$b(homeFragment);
        t7.a item3 = com.adguard.android.ui.fragment.b.b((kotlin.jvm.functions.Function2) item2);
        d item4 = ((a) item).v();
        int value = l.Qb;
        item4.h(value);
        f item5 = ((a) item).o();
        int value2 = l.Pb;
        item5.g(value2);
        int value3 = g.k5;
        com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.e;
        com.adguard.android.ui.fragment.HomeFragment$G$a$a item6 = new com.adguard.android.ui.fragment.HomeFragment$G$a$a(homeFragment2);
        item.C(value3, (kotlin.jvm.functions.Function1) item6);
        j0 item7 = new j0(item3);
        ((a) item).x((d$f) item7);
        com.adguard.android.ui.fragment.HomeFragment homeFragment3 = this.e;
        G$i$b item8 = this.i;
        t7.a item9 = this.j;
        k0 item10 = new k0(homeFragment3, item8, item9);
        ((a) item).w((d$c) item10);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}
