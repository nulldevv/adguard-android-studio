package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I3.b e;

    public DnsServersListFragment$d$b(I3.b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I3.b item = it.k();
        int value = item.a();
        I3.b item2 = this.e;
        int value2 = item2.a();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d item = (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
