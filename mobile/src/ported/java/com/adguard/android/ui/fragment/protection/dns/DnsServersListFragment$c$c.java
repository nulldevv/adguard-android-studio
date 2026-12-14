package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final X4.a i;

    public DnsServersListFragment$c$c(C5.a item, X4.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C5.a item = this.e;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        C5.a item3 = com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c.j(it);
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag2 = item4.booleanValue();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        X4.a item5 = it.k();
        X4.a item6 = this.i;
        if (item5 != item6) {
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
