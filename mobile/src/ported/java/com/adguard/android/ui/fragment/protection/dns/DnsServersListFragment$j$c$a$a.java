package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$j$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment i;
    public final C5.b j;
    public final C5.b k;

    public DnsServersListFragment$j$c$a$a(kotlin.jvm.internal.E item, com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment, C5.b item2, C5.b item3) {
        super(1);
        this.e = item;
        this.i = dnsServersListFragment;
        this.j = item2;
        this.k = item3;
    }

    public final void a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$action");
        boolean flag = item instanceof com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d;
        if (flag) {
            kotlin.jvm.internal.E item2 = this.e;
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.i;
            L2.f item3 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.G(dnsServersListFragment);
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d item4 = (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) item;
            I3.b item5 = item4.k();
            int value = item5.a();
            int value2 = item3.C(value);
            item2.e = value2;
            C5.b item6 = this.j;
            C5.b item7 = this.k;
            Object object = item7.a();
            L2.f$e item8 = (L2.f$e) object;
            if (item8 == null) {
                item6.e((Object) null);
                return;
            }
            L2.f$g item9 = item8.k();
            if (item9 == null) {
                item6.e((Object) null);
                return;
            }
            boolean flag2 = item9 instanceof L2.f$g$c;
            if (!flag2) {
                if (0 == 0) {
                    item6.e((Object) null);
                    return;
                }
                com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment2 = this.i;
                L2.f item10 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.G(dnsServersListFragment2);
                item10.J();
                item6.e((Object) null);
                return;
            }
            L2.f$g$c item11 = (L2.f$g$c) item9;
            int value3 = item11.a();
            I3.b item12 = item4.k();
            int value4 = item12.a();
            if (value3 != value4) {
                if (0 == 0) {
                    item6.e((Object) null);
                    return;
                }
                com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment3 = this.i;
                L2.f item13 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.G(dnsServersListFragment3);
                item13.J();
                item6.e((Object) null);
                return;
            }
            if (item9 == null) {
                item6.e((Object) null);
                return;
            }
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment4 = this.i;
            L2.f item14 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.G(dnsServersListFragment4);
            item14.J();
            item6.e((Object) item9);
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
