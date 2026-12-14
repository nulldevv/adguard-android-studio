package com.adguard.android.ui.fragment;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import P1.e0;
import D4.j;
import D4.e;

/** HomeFragment.kt */
public final class HomeFragment$E$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.HomeFragment$E$a$b$a e;

    static {
        com.adguard.android.ui.fragment.HomeFragment$E$a$b$a item = new com.adguard.android.ui.fragment.HomeFragment$E$a$b$a();
        e = item;
    }

    public HomeFragment$E$a$b$a() {
        super(1);
    }

    public static void a(b item, j item2) {
        com.adguard.android.ui.fragment.HomeFragment$E$a$b$a.c(item, item2);
    }

    private static final void c(b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        int value = l.Mb;
        d item2 = item.d();
        item2.h(value);
        e0 item3 = new e0();
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
