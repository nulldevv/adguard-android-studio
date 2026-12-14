package com.adguard.android.ui.fragment.protection.dns;
import z.e;
import x3.c;
import t7.o;
import p5.m;
import h2.t;
import e7.E;
import e.l;
import e.f;
import X4.b;
import X2.a;
import N4.e0$a;
import N4.P$b;
import L2.c$b;
import J3.k;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$f$a extends kotlin.jvm.internal.r implements o {
    public final c$b e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment i;

    public DnsFiltersFragment$f$a(c$b item, com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment) {
        super(3);
        this.e = item;
        this.i = dnsFiltersFragment;
    }

    public static void a(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment, android.view.View view) {
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f$a.c(dnsFiltersFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) dnsFiltersFragment, "this$0");
        int value = f.k;
        android.os.Bundle bundle = new android.os.Bundle();
        a item = a.DnsFilter;
        bundle.putSerializable("user_filter_mode", (java.io.Serializable) item);
        e item2 = dnsFiltersFragment.K();
        c.i(bundle, (k) item2);
        E item3 = E.a;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.D(dnsFiltersFragment, value, bundle);
    }

    public final void b(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = l.ju;
        view.setMiddleTitle(value);
        int value2 = l.ju;
        view.setSwitchTalkback(value2);
        int value3 = l.gu;
        view.setMiddleSummary(value3);
        c$b item3 = this.e;
        boolean flag = item3.i();
        view.setCheckedQuietly(flag);
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.i;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f$a$a item4 = new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f$a$a(dnsFiltersFragment);
        view.setOnSwitchCheckedChangeListener((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment2 = this.i;
        t item5 = new t(dnsFiltersFragment2);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item5);
        c$b item6 = this.e;
        X4.a item7 = item6.a();
        b.h((m) view, item7);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) object2;
        P$b item2 = (P$b) object3;
        this.b(item, constructITDS, item2);
        E item3 = E.a;
        return item3;
    }
}
