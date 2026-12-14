package com.adguard.android.ui.fragment.protection.dns;

/** DnsModuleFragment.kt */
public final class DnsModuleFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment e;

    public DnsModuleFragment$a$c(com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment dnsModuleFragment) {
        super(1);
        this.e = dnsModuleFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment dnsModuleFragment = this.e;
        L2.d item = com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment.E(dnsModuleFragment);
        item.n(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
