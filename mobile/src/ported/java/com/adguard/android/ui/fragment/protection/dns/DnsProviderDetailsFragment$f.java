package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$f extends N4.v {
    public final X4.a g;

    public DnsProviderDetailsFragment$f(String website, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f$a(colorStrategy, website), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f$c(colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) website, "website");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.g = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f item) {
        return item.g;
    }
}
