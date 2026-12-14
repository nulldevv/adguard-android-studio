package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X4.a e;

    public DnsProviderDetailsFragment$f$c(X4.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        X4.a item = com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f.i(it);
        X4.a item2 = this.e;
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f item = (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
