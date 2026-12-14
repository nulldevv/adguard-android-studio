package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o1.b e;

    public DnsFiltersFragment$c$b(o1.b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        o1.b item = it.j();
        int value = item.b();
        o1.b item2 = this.e;
        int value2 = item2.b();
        if (value != value2) {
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
