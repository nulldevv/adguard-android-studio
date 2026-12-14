package com.adguard.android.ui.fragment.protection.dns;
import i5.d;
import e7.E;
import e.l;
import N4.d0;
import N4.a0;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$j$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment e;

    public DnsFiltersFragment$j$c$a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment) {
        super(1);
        this.e = dnsFiltersFragment;
    }

    public final void a(d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$remove");
        kotlin.jvm.internal.E item2 = new kotlin.jvm.internal.E();
        item2.e = -1;
        kotlin.jvm.internal.G item3 = new kotlin.jvm.internal.G();
        item3.e = "";
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$a item4 = new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$a(dnsFiltersFragment);
        ((a0) item).i((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment2 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b item5 = new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b(dnsFiltersFragment2, item2, item3);
        ((a0) item).a((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment3 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$c item6 = new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$c(dnsFiltersFragment3, item2, item3);
        ((a0) item).j((kotlin.jvm.functions.Function1) item6);
        d item7 = ((a0) item).f();
        int value = l.du;
        item7.h(value);
    }

    public Object invoke(Object object) {
        d0 item = (d0) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
