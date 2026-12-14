package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I3.a e;

    public DnsServersListFragment$c$b(I3.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I3.a item = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c.i(it);
        int value = item.d();
        I3.a item2 = this.e;
        int value2 = item2.d();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c item = (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
