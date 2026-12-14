package com.adguard.android.ui.fragment.protection.dns;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** AutomaticDnsFragment.kt */
public final class AutomaticDnsFragment$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final java.util.List i;
    public final java.util.List j;
    public final com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment k;

    public AutomaticDnsFragment$n(kotlin.jvm.internal.G item, java.util.List list, java.util.List list2, com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment automaticDnsFragment) {
        super(1);
        this.e = item;
        this.i = list;
        this.j = list2;
        this.k = automaticDnsFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.v3;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.u3;
        item3.g(value2);
        int value3 = g.m5;
        kotlin.jvm.internal.G item4 = this.e;
        java.util.List list = this.i;
        java.util.List list2 = this.j;
        com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$a item5 = new com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$a(item4, list, list2);
        item.C(value3, (kotlin.jvm.functions.Function1) item5);
        kotlin.jvm.internal.G item6 = this.e;
        com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment automaticDnsFragment = this.k;
        com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$b item7 = new com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$b(item6, automaticDnsFragment);
        item.A((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
