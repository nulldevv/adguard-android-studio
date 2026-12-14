package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment i;

    public DnsServersListFragment$j(C5.b item, com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment) {
        super(1);
        this.e = item;
        this.i = dnsServersListFragment;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.i;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$a item3 = new com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$a(item2, dnsServersListFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$b item4 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment2 = this.i;
        C5.b item5 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c item6 = new com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c(dnsServersListFragment2, item5);
        ((N4.a) item).v((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
