package com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt */
public final class DnsProviderDetailsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment i;
    public final android.view.View j;

    public DnsProviderDetailsFragment$i(C5.b item, com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment, android.view.View view) {
        super(1);
        this.e = item;
        this.i = dnsProviderDetailsFragment;
        this.j = view;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment dnsProviderDetailsFragment = this.i;
        android.view.View view = this.j;
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a item3 = new com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a(item2, dnsProviderDetailsFragment, view);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$b item4 = com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
