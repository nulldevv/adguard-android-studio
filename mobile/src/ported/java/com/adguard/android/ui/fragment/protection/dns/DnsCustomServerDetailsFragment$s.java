package com.adguard.android.ui.fragment.protection.dns;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** DnsCustomServerDetailsFragment.kt */
public final class DnsCustomServerDetailsFragment$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I3.b e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment i;

    public DnsCustomServerDetailsFragment$s(I3.b item, com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment) {
        super(1);
        this.e = item;
        this.i = dnsCustomServerDetailsFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.i5;
        item2.h(value);
        f item3 = ((a) item).o();
        I3.b item4 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$a item5 = new com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$a(item4);
        item3.i((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment = this.i;
        I3.b item6 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$b item7 = new com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment$s$b(dnsCustomServerDetailsFragment, item6);
        item.A((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
