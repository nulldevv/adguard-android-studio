package com.adguard.android.ui.fragment.protection.dns;
import e7.E;
import e.f;
import L4.e;
import I2.t$b;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment i;
    public final t$b j;

    public DnsFilterDetailsFragment$b$a$b(android.view.View view, com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment, t$b item) {
        super(1);
        this.e = view;
        this.i = dnsFilterDetailsFragment;
        this.j = item;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.a8;
        android.view.View view = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment = this.i;
        t$b item2 = this.j;
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b$a item3 = new com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b$a(view, dnsFilterDetailsFragment, item2);
        item.c(value, (kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
