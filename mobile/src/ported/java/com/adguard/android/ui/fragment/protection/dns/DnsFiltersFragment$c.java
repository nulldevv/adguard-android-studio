package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$c extends N4.q {
    public final o1.b g;
    public final X4.a h;
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment i;

    public DnsFiltersFragment$c(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment, o1.b filterWithMeta, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a(dnsFiltersFragment, filterWithMeta, colorStrategy), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$b(filterWithMeta), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$c(filterWithMeta, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) filterWithMeta, "filterWithMeta");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.i = dnsFiltersFragment;
        this.g = filterWithMeta;
        this.h = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c item) {
        return item.h;
    }

    public final o1.b j() {
        return this.g;
    }
}
