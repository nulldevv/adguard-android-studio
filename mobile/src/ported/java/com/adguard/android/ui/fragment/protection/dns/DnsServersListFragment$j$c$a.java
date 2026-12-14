package com.adguard.android.ui.fragment.protection.dns;
import i5.d;
import e7.E;
import e.l;
import N4.d0;
import N4.a0;
import C5.b;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$j$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment e;
    public final b i;

    public DnsServersListFragment$j$c$a(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment, b item) {
        super(1);
        this.e = dnsServersListFragment;
        this.i = item;
    }

    public final void a(d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$remove");
        b item2 = new b((Object) null, 1, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.E item3 = new kotlin.jvm.internal.E();
        item3.e = -1;
        d item4 = ((a0) item).f();
        int value = l.Ou;
        item4.h(value);
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.e;
        b item5 = this.i;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$a item6 = new com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$a(item3, dnsServersListFragment, item2, item5);
        ((a0) item).a((kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment2 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$b item7 = new com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$b(dnsServersListFragment2, item3, item2);
        ((a0) item).j((kotlin.jvm.functions.Function1) item7);
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$c item8 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$c.e;
        ((a0) item).i((kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object) {
        d0 item = (d0) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
