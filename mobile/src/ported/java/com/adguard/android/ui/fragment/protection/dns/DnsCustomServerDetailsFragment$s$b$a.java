package com.adguard.android.ui.fragment.protection.dns;
import y4.d$b;
import i5.d;
import h2.k;
import e7.E;
import e.l;
import I3.b;
import D4.j;
import D4.e;

/** DnsCustomServerDetailsFragment.kt */
public final class DnsCustomServerDetailsFragment$s$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment e;
    public final b i;

    public DnsCustomServerDetailsFragment$s$b$a(com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment, b item) {
        super(1);
        this.e = dnsCustomServerDetailsFragment;
        this.i = item;
    }

    public static void a(com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment, b item, y4.b item2, j item3) {
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$b$a.c(dnsCustomServerDetailsFragment, item, item2, item3);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment, b item, y4.b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) dnsCustomServerDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$server");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        ((y4.d) dialog).dismiss();
        int value = item.a();
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.G(dnsCustomServerDetailsFragment, value);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.h5;
        item2.h(value);
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment = this.e;
        b item3 = this.i;
        k item4 = new k(dnsCustomServerDetailsFragment, item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
