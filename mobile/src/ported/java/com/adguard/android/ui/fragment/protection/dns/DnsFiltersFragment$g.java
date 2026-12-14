package com.adguard.android.ui.fragment.protection.dns;
import e7.E;
import e.f;
import N4.Q;
import A2.b;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment e;
    public final android.view.View i;

    public DnsFiltersFragment$g(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment, android.view.View view) {
        super(1);
        this.e = dnsFiltersFragment;
        this.i = view;
    }

    public final void a(C5.b configurationHolder) {
        kotlin.jvm.internal.p.g((Object) configurationHolder, "configurationHolder");
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.e;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.I(dnsFiltersFragment, view, configurationHolder);
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment2 = this.e;
        b item = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.B(dnsFiltersFragment2);
        if (item == null) {
            com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment3 = this.e;
            Q item2 = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.z(dnsFiltersFragment3);
            if (item2 == null) {
                com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment4 = this.e;
                android.view.View view2 = this.i;
                int value = f.c3;
                android.view.View view3 = view2.findViewById(value);
                kotlin.jvm.internal.p.f((Object) view3, "findViewById(...)");
                androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view3;
                Q item3 = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.H(dnsFiltersFragment4, recyclerView, configurationHolder);
                com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.G(dnsFiltersFragment4, item3);
                return;
            }
            item2.a();
            return;
        }
        item.c();
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment5 = this.e;
        Q item4 = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.z(dnsFiltersFragment5);
        if (item4 == null) {
            com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment6 = this.e;
            android.view.View view4 = this.i;
            int value2 = f.c3;
            android.view.View view5 = view4.findViewById(value2);
            kotlin.jvm.internal.p.f((Object) view5, "findViewById(...)");
            androidx.recyclerview.widget.RecyclerView recyclerView2 = (androidx.recyclerview.widget.RecyclerView) view5;
            Q item5 = com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.H(dnsFiltersFragment6, recyclerView2, configurationHolder);
            com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.G(dnsFiltersFragment6, item5);
            return;
        }
        item4.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
