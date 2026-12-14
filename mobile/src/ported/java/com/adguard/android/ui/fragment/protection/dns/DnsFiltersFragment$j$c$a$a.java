package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$j$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment e;

    public DnsFiltersFragment$j$c$a$a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment) {
        super(1);
        this.e = dnsFiltersFragment;
    }

    public final Boolean a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$swipeIf");
        boolean flag = item instanceof com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.e;
        L2.c item2 = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.C(dnsFiltersFragment);
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c item3 = (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c) item;
        o1.b item4 = item3.j();
        p1.a item5 = item4.a();
        boolean flag2 = item2.o(item5);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
