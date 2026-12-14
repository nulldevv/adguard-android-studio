package com.adguard.android.ui.fragment.protection.dns;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X4.a e;

    public DnsFilterDetailsFragment$f$c(X4.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        X4.a item = this.e;
        X4.a item2 = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f.i(it);
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f item = (com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
