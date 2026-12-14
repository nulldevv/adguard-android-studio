package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o1.b e;
    public final X4.a i;

    public DnsFiltersFragment$c$c(o1.b item, X4.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        o1.b item = it.j();
        o1.a item2 = item.c();
        boolean flag = item2.a();
        o1.b item3 = this.e;
        o1.a item4 = item3.c();
        boolean flag2 = item4.a();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        X4.a item5 = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c.i(it);
        X4.a item6 = this.i;
        if (item5 != item6) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c item = (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
