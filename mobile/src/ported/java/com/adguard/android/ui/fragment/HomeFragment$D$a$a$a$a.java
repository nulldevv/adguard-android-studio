package com.adguard.android.ui.fragment;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import P1.b0;
import I2.G;
import E4.i;
import D4.j;

/** HomeFragment.kt */
public final class HomeFragment$D$a$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final int i;

    public HomeFragment$D$a$a$a$a(com.adguard.android.ui.fragment.HomeFragment homeFragment, int value) {
        super(1);
        this.e = homeFragment;
        this.i = value;
    }

    public static void a(com.adguard.android.ui.fragment.HomeFragment homeFragment, int value, p item, j item2) {
        com.adguard.android.ui.fragment.HomeFragment$D$a$a$a$a.c(homeFragment, value, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.HomeFragment homeFragment, int value, p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) homeFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        G item2 = com.adguard.android.ui.fragment.HomeFragment.K(homeFragment);
        item2.C0(true);
        dialog.e(value);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Hb;
        item2.h(value);
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        int value2 = this.i;
        b0 item3 = new b0(homeFragment, value2);
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
