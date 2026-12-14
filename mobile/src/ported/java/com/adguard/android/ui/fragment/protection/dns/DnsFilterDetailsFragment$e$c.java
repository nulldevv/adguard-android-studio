package com.adguard.android.ui.fragment.protection.dns;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final X4.a i;

    public DnsFilterDetailsFragment$e$c(int value, X4.a item) {
        super(1);
        this.e = value;
        this.i = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        int value2 = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e.j(it);
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        X4.a item = this.i;
        X4.a item2 = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e.i(it);
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e item = (com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
