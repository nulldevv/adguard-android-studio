package com.adguard.android.ui.fragment.protection.dns;

/** DnsModuleFragment.kt */
public final class DnsModuleFragment$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment e;
    public final L2.d$b i;

    public DnsModuleFragment$a$a(com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment dnsModuleFragment, L2.d$b item) {
        super(1);
        this.e = dnsModuleFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment dnsModuleFragment = this.e;
        L2.d item = com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment.E(dnsModuleFragment);
        item.o(flag);
        com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment dnsModuleFragment2 = this.e;
        android.widget.ImageView imageView = com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment.C(dnsModuleFragment2);
        if (imageView == null) {
            return;
        }
        L2.d$b item2 = this.i;
        X4.a item3 = item2.a();
        X4.b.g(imageView, item3);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
