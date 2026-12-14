package com.adguard.android.ui.fragment.protection.dns;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment e;
    public final I2.t$b i;

    public DnsFilterDetailsFragment$b$a$a(com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment, I2.t$b item) {
        super(1);
        this.e = dnsFilterDetailsFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment = this.e;
        I2.t item = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.A(dnsFilterDetailsFragment);
        I2.t$b item2 = this.i;
        o1.b item3 = item2.b();
        item.s(item3, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
