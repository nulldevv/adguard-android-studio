package com.adguard.android.ui.fragment.protection.dns;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment e;
    public final android.view.View i;

    public DnsFilterDetailsFragment$i(com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment, android.view.View view) {
        super(1);
        this.e = dnsFilterDetailsFragment;
        this.i = view;
    }

    public final void a(C5.b configurationHolder) {
        kotlin.jvm.internal.p.g((Object) configurationHolder, "configurationHolder");
        Object object = configurationHolder.a();
        if (object != null) {
            com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment = this.e;
            android.view.View view = this.i;
            com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.F(dnsFilterDetailsFragment, view, configurationHolder);
            com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment2 = this.e;
            A2.b item = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.z(dnsFilterDetailsFragment2);
            if (item == null) {
                com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment3 = this.e;
                N4.Q item2 = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.y(dnsFilterDetailsFragment3);
                if (item2 == null) {
                    com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment4 = this.e;
                    android.view.View view2 = this.i;
                    N4.Q item3 = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.E(dnsFilterDetailsFragment4, view2, configurationHolder);
                    com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.D(dnsFilterDetailsFragment4, item3);
                    return;
                }
                item2.a();
                return;
            }
            item.c();
            com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment5 = this.e;
            N4.Q item4 = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.y(dnsFilterDetailsFragment5);
            if (item4 == null) {
                com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment6 = this.e;
                android.view.View view3 = this.i;
                N4.Q item5 = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.E(dnsFilterDetailsFragment6, view3, configurationHolder);
                com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.D(dnsFilterDetailsFragment6, item5);
                return;
            }
            item4.a();
            return;
        }
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment7 = this.e;
        com.adguard.mobile.multikit.common.ui.extension.i.b((androidx.fragment.app.Fragment) dnsFilterDetailsFragment7, false, (t7.a) null, 3, (Object) null);
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
