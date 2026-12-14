package com.adguard.android.ui.fragment.protection.dns;
import y4.d$b;
import o1.b;
import i5.d;
import h2.p;
import e7.E;
import e.l;
import I2.t;
import D4.j;
import D4.e;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$y$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment e;
    public final b i;

    public DnsFilterDetailsFragment$y$b$a(com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment, b item) {
        super(1);
        this.e = dnsFilterDetailsFragment;
        this.i = item;
    }

    public static void a(com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment, b item, y4.b item2, j item3) {
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$y$b$a.c(dnsFilterDetailsFragment, item, item2, item3);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment, b item, y4.b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) dnsFilterDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$filterWithMeta");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        t item3 = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.A(dnsFilterDetailsFragment);
        item3.p(item);
        ((y4.d) dialog).dismiss();
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.B(dnsFilterDetailsFragment);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.Ft;
        item2.h(value);
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment = this.e;
        b item3 = this.i;
        p item4 = new p(dnsFilterDetailsFragment, item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
