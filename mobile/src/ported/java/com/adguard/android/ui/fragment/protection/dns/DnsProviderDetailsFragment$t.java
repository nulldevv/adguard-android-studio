package com.adguard.android.ui.fragment.protection.dns;
import i5.d;
import e7.E;
import e.l;
import L2.e$b;
import C4.k;
import C4.a;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e$b e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment i;

    public DnsProviderDetailsFragment$t(e$b item, com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment) {
        super(1);
        this.e = item;
        this.i = dnsProviderDetailsFragment;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.wu;
        item2.h(value);
        e$b item3 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment = this.i;
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a item4 = new com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a(item3, dnsProviderDetailsFragment);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
