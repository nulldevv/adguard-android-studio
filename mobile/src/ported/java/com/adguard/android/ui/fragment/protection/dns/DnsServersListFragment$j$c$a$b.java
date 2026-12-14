package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$j$c$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment e;
    public final kotlin.jvm.internal.E i;
    public final C5.b j;

    public DnsServersListFragment$j$c$a$b(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment, kotlin.jvm.internal.E item, C5.b item2) {
        super(1);
        this.e = dnsServersListFragment;
        this.i = item;
        this.j = item2;
    }

    public final void a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$undo");
        boolean flag = item instanceof com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d;
        if (flag) {
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.e;
            L2.f item2 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.G(dnsServersListFragment);
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d item3 = (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) item;
            I3.b item4 = item3.k();
            kotlin.jvm.internal.E item5 = this.i;
            int value = item5.e;
            item2.D(item4, value);
            C5.b item6 = this.j;
            Object object = item6.a();
            if (object == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment2 = this.e;
            L2.f item7 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.G(dnsServersListFragment2);
            I3.b item8 = item3.k();
            item7.H(item8);
            C5.b item9 = this.j;
            item9.d();
            return;
        }
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
