package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment e;
    public final android.view.View i;

    public DnsProviderDetailsFragment$g(com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment, android.view.View view) {
        super(1);
        this.e = dnsProviderDetailsFragment;
        this.i = view;
    }

    public final void a(C5.b configurationHolder) {
        kotlin.jvm.internal.p.g((Object) configurationHolder, "configurationHolder");
        Object object = configurationHolder.a();
        if (object != null) {
            com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment = this.e;
            N4.Q item = com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.x(dnsProviderDetailsFragment);
            if (item == null) {
                com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment2 = this.e;
                android.view.View view = this.i;
                com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.D(dnsProviderDetailsFragment2, view, configurationHolder);
                com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment3 = this.e;
                android.view.View view2 = this.i;
                N4.Q item2 = com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.C(dnsProviderDetailsFragment3, view2, configurationHolder);
                com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.B(dnsProviderDetailsFragment3, item2);
                return;
            }
            item.a();
            return;
        }
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment4 = this.e;
        com.adguard.mobile.multikit.common.ui.extension.i.b((androidx.fragment.app.Fragment) dnsProviderDetailsFragment4, false, (t7.a) null, 3, (Object) null);
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
