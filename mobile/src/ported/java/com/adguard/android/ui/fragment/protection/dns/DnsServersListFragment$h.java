package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment e;
    public final android.view.View i;

    public DnsServersListFragment$h(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment, android.view.View view) {
        super(1);
        this.e = dnsServersListFragment;
        this.i = view;
    }

    public final void a(C5.b configurationHolder) {
        kotlin.jvm.internal.p.g((Object) configurationHolder, "configurationHolder");
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.z(dnsServersListFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment2 = this.e;
            android.view.View view = this.i;
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.N(dnsServersListFragment2, view, configurationHolder);
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment3 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.E(dnsServersListFragment3);
            if (recyclerView == null) {
                com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.L(dnsServersListFragment3, (N4.Q) null);
                return;
            }
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment4 = this.e;
            N4.Q item2 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.M(dnsServersListFragment4, recyclerView, configurationHolder);
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.L(dnsServersListFragment3, item2);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
