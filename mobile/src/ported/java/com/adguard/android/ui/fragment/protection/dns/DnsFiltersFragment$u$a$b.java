package com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$u$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment i;
    public final kotlin.jvm.internal.G j;
    public final kotlin.jvm.functions.Function1 k;
    public final int l;

    public DnsFiltersFragment$u$a$b(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment, kotlin.jvm.internal.G item2, kotlin.jvm.functions.Function1 function1, int value) {
        super(1);
        this.e = item;
        this.i = dnsFiltersFragment;
        this.j = item2;
        this.k = function1;
        this.l = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        item.w(true);
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.i;
        kotlin.jvm.internal.G item3 = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        int value = this.l;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a item4 = new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a(item2, dnsFiltersFragment, item3, function1, value);
        item.q((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$b item5 = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$b.e;
        item.o((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
