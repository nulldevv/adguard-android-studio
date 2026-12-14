package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$a$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment e;

    public DnsFiltersFragment$a$a$b(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment) {
        super(1);
        this.e = dnsFiltersFragment;
    }

    public final Boolean a(y.b filterInfo) {
        kotlin.jvm.internal.p.g((Object) filterInfo, "filterInfo");
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.e;
        L2.c item = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.C(dnsFiltersFragment);
        boolean flag = item.h(filterInfo);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        y.b item = (y.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
