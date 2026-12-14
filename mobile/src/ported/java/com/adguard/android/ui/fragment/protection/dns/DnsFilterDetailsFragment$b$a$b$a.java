package com.adguard.android.ui.fragment.protection.dns;
import t7.a;
import e7.E;
import e.b;
import L4.c;
import I2.t$b;

/** DnsFilterDetailsFragment.kt */
public final class DnsFilterDetailsFragment$b$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment i;
    public final t$b j;

    public DnsFilterDetailsFragment$b$a$b$a(android.view.View view, com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment, t$b item) {
        super(1);
        this.e = view;
        this.i = dnsFilterDetailsFragment;
        this.j = item;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.view.View view = this.e;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment dnsFilterDetailsFragment = this.i;
        t$b item2 = this.j;
        android.view.View view2 = this.e;
        com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b$a$a item3 = new com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b$a$a(dnsFilterDetailsFragment, item2, view2);
        item.f((a) item3);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
