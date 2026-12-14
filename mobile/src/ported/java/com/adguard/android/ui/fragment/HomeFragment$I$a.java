package com.adguard.android.ui.fragment;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import e.g;
import P1.r0;
import I2.G$j;
import I2.G$i$d;
import I2.G$i;
import I2.G;
import C4.f;
import C4.b;
import C4.a;

/** HomeFragment.kt */
public final class HomeFragment$I$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.HomeFragment i;
    public final G$i$d j;
    public final t7.a k;

    public HomeFragment$I$a(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment, G$i$d item, t7.a item2) {
        super(1);
        this.e = fragmentActivity;
        this.i = homeFragment;
        this.j = item;
        this.k = item2;
    }

    public static void a(com.adguard.android.ui.fragment.HomeFragment homeFragment, G$i$d item, t7.a item2, y4.b item3) {
        com.adguard.android.ui.fragment.HomeFragment$I$a.c(homeFragment, item, item2, item3);
    }

    public static final void c(com.adguard.android.ui.fragment.HomeFragment homeFragment, G$i$d item, t7.a item2, y4.b it) {
        kotlin.jvm.internal.p.g((Object) homeFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$config");
        kotlin.jvm.internal.p.g((Object) item2, "$queueElementDoneHandler");
        kotlin.jvm.internal.p.g((Object) it, "it");
        G item3 = com.adguard.android.ui.fragment.HomeFragment.K(homeFragment);
        G$j item4 = item3.a0();
        item4.g((G$i) item);
        item2.invoke();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.PE;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.NE;
        item3.g(value2);
        int value3 = g.U;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.i;
        com.adguard.android.ui.fragment.HomeFragment$I$a$a item4 = new com.adguard.android.ui.fragment.HomeFragment$I$a$a(fragmentActivity, homeFragment);
        item.C(value3, (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity2 = this.e;
        com.adguard.android.ui.fragment.HomeFragment$I$a$b item5 = new com.adguard.android.ui.fragment.HomeFragment$I$a$b(homeFragment2, fragmentActivity2);
        item.A((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.HomeFragment homeFragment3 = this.i;
        G$i$d item6 = this.j;
        t7.a item7 = this.k;
        r0 item8 = new r0(homeFragment3, item6, item7);
        ((a) item).w((d$c) item8);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
