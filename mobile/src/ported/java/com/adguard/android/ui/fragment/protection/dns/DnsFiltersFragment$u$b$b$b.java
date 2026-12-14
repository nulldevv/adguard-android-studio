package com.adguard.android.ui.fragment.protection.dns;
import y4.p;
import y4.d$b;
import i5.d;
import h2.D;
import e7.E;
import e.l;
import E4.i;
import D4.j;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$u$b$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public DnsFiltersFragment$u$b$b$b(int value) {
        super(1);
        this.e = value;
    }

    public static void a(int value, p item, j item2) {
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$b.c(value, item, item2);
    }

    private static final void c(int value, p dialog, j item) {
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        dialog.e(value);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.c();
        int value = l.Yt;
        item2.h(value);
        int value2 = this.e;
        D item3 = new D(value2);
        item.d((d$b) item3);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
