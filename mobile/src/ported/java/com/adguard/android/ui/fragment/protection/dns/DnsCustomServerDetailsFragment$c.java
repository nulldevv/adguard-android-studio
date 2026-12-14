package com.adguard.android.ui.fragment.protection.dns;

/** DnsCustomServerDetailsFragment.kt */
public final class DnsCustomServerDetailsFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment e;
    public final android.view.View i;

    public DnsCustomServerDetailsFragment$c(com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment, android.view.View view) {
        super(1);
        this.e = dnsCustomServerDetailsFragment;
        this.i = view;
    }

    public final void a(C5.b configurationHolder) {
        kotlin.jvm.internal.p.g((Object) configurationHolder, "configurationHolder");
        Object object = configurationHolder.a();
        L2.b$b item = (L2.b$b) object;
        if (item != null) {
            com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment = this.e;
            android.view.View view = this.i;
            com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.H(dnsCustomServerDetailsFragment, view, configurationHolder);
            com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment2 = this.e;
            dnsCustomServerDetailsFragment2.R(item);
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
