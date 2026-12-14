package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L2.c$b e;

    public DnsFiltersFragment$e$c(L2.c$b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        L2.c$b item = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e.i(it);
        X4.a item2 = item.a();
        L2.c$b item3 = this.e;
        X4.a item4 = item3.a();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e item = (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
