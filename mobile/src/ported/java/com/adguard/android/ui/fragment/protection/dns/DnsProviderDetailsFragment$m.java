package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$m extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment i;

    public DnsProviderDetailsFragment$m(C5.b item, com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment) {
        super(0);
        this.e = item;
        this.i = dnsProviderDetailsFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        L2.e$b item2 = (L2.e$b) object;
        if (item2 == null) {
            return;
        }
        I3.a item3 = item2.h();
        if (item3 == null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment = this.i;
        L2.e item4 = com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.z(dnsProviderDetailsFragment);
        int value = item3.d();
        item4.o(value);
    }
}
