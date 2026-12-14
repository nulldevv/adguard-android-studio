package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment e;
    public final o1.b i;

    public DnsFiltersFragment$c$a$a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment, o1.b item) {
        super(1);
        this.e = dnsFiltersFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.e;
        L2.c item = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.C(dnsFiltersFragment);
        o1.b item2 = this.i;
        item.x(item2, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
