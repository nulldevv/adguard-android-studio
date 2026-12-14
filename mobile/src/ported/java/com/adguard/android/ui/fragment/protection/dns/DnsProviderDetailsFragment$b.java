package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$b extends N4.v {
    public final String g;
    public final String h;
    public final X4.a i;

    public DnsProviderDetailsFragment$b(String name, String description, int value, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b$a(name, description, value, colorStrategy), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b$c(name, description, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) description, "description");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.g = name;
        this.h = description;
        this.i = colorStrategy;
    }

    public final X4.a i() {
        return this.i;
    }

    public final String j() {
        return this.h;
    }

    public final String k() {
        return this.g;
    }
}
