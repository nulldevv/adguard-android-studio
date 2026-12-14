package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment i;
    public final I3.a j;
    public final boolean k;

    public DnsServersListFragment$c$a$a(C5.a item, com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment, I3.a item2, boolean flag) {
        super(1);
        this.e = item;
        this.i = dnsServersListFragment;
        this.j = item2;
        this.k = flag;
    }

    public final void a(boolean flag) {
        C5.a item = this.e;
        Boolean item2 = Boolean.TRUE;
        item.b((Object) item2);
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.i;
        L2.f item3 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.G(dnsServersListFragment);
        I3.a item4 = this.j;
        item3.F(item4);
        boolean flag2 = this.k;
        if (!flag2) {
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment2 = this.i;
            I3.a item5 = this.j;
            F5.f item6 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.C(dnsServersListFragment2);
            String text = item5.f(item6);
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.O(dnsServersListFragment2, text);
            return;
        }
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
