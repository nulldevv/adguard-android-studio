package com.adguard.android.ui.fragment;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import P1.c0;
import E4.i;
import D4.j;

/** HomeFragment.kt */
public final class HomeFragment$D$a$b$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.HomeFragment$D$a$b$a$a$a e;

    static {
        com.adguard.android.ui.fragment.HomeFragment$D$a$b$a$a$a item = new com.adguard.android.ui.fragment.HomeFragment$D$a$b$a$a$a();
        e = item;
    }

    public HomeFragment$D$a$b$a$a$a() {
        super(1);
    }

    public static void a(p item, j item2) {
        com.adguard.android.ui.fragment.HomeFragment$D$a$b$a$a$a.c(item, item2);
    }

    public static final void c(p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Kb;
        item2.h(value);
        c0 item3 = new c0();
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
