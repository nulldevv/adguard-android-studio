package com.adguard.android.ui.fragment.protection.dns;
import e7.E;
import e.f;
import N4.S;
import I3.b;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$j$c$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment e;

    public DnsServersListFragment$j$c$b$a(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment) {
        super(1);
        this.e = dnsServersListFragment;
    }

    public final void a(S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$action");
        boolean flag = item instanceof com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d;
        if (flag) {
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.e;
            int value = f.o;
            android.os.Bundle bundle = new android.os.Bundle();
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d item2 = (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) item;
            b item3 = item2.k();
            int value2 = item3.a();
            ((android.os.BaseBundle) bundle).putInt("server_id", value2);
            E item4 = E.a;
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.H(dnsServersListFragment, value, bundle);
            return;
        }
    }

    public Object invoke(Object object) {
        S item = (S) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
