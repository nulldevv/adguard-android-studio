package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$j$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment e;
    public final C5.b i;

    public DnsServersListFragment$j$c(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment, C5.b item) {
        super(1);
        this.e = dnsServersListFragment;
        this.i = item;
    }

    public final void a(N4.b0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onSwipe");
        N4.Z item2 = N4.Z.Left;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.e;
        C5.b item3 = this.i;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a item4 = new com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a(dnsServersListFragment, item3);
        item.c(item2, (kotlin.jvm.functions.Function1) item4);
        N4.Z item5 = N4.Z.Right;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment2 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$b item6 = new com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$b(dnsServersListFragment2);
        item.a(item5, (kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        N4.b0 item = (N4.b0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
