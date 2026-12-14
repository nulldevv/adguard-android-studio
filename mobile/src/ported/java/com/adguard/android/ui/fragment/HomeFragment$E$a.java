package com.adguard.android.ui.fragment;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import P1.d0;
import C4.f;
import C4.b;
import C4.a;

/** HomeFragment.kt */
public final class HomeFragment$E$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final t7.a i;

    public HomeFragment$E$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, t7.a item) {
        super(1);
        this.e = homeFragment;
        this.i = item;
    }

    public static void a(t7.a item, y4.b item2) {
        com.adguard.android.ui.fragment.HomeFragment$E$a.c(item, item2);
    }

    public static final void c(t7.a item, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$queueElementDoneHandler");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.invoke();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Ob;
        item2.h(value);
        f item3 = ((a) item).o();
        com.adguard.android.ui.fragment.HomeFragment$E$a$a item4 = com.adguard.android.ui.fragment.HomeFragment$E$a$a.e;
        item3.i((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        com.adguard.android.ui.fragment.HomeFragment$E$a$b item5 = new com.adguard.android.ui.fragment.HomeFragment$E$a$b(homeFragment);
        item.A((kotlin.jvm.functions.Function1) item5);
        t7.a item6 = this.i;
        d0 item7 = new d0(item6);
        ((a) item).w((d$c) item7);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
