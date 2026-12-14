package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment e;

    public DnsFiltersFragment$a$a$a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment) {
        super(1);
        this.e = dnsFiltersFragment;
    }

    public final y.b a(String url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.e;
        return com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.F(dnsFiltersFragment, url);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        y.b item = this.a(text);
        return item;
    }
}
