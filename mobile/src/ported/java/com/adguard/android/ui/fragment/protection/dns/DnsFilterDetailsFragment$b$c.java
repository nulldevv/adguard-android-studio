package com.adguard.android.ui.fragment.protection.dns;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.t$b e;

    public DnsFilterDetailsFragment$b$c(I2.t$b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.t$b item = com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b.i(it);
        X4.a item2 = item.a();
        I2.t$b item3 = this.e;
        X4.a item4 = item3.a();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b item = (com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
