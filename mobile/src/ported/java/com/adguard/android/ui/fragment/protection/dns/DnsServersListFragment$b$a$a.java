package com.adguard.android.ui.fragment.protection.dns;
import e7.E;
import e.l;
import L2.f;
import C5.a;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment i;
    public final boolean j;

    public DnsServersListFragment$b$a$a(a item, com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment, boolean flag) {
        super(1);
        this.e = item;
        this.i = dnsServersListFragment;
        this.j = flag;
    }

    public final void a(boolean flag) {
        a item = this.e;
        Boolean item2 = Boolean.TRUE;
        item.b((Object) item2);
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment = this.i;
        f item3 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.G(dnsServersListFragment);
        item3.I();
        boolean flag2 = this.j;
        if (!flag2) {
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment dnsServersListFragment2 = this.i;
            int value = l.Ju;
            Object[] array = new Object[0];
            String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) dnsServersListFragment2, value, array, (String) null, 4, (Object) null);
            com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.O(dnsServersListFragment2, text);
            return;
        }
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
