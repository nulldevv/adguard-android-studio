package com.adguard.android.ui.fragment.protection.dns;
import t7.o;
import p5.m;
import e7.E;
import e.l;
import X4.b;
import X4.a;
import N4.e0$a;
import N4.P$b;
import L2.c$b;

/** DnsFiltersFragment.kt */
public final class DnsFiltersFragment$e$a extends kotlin.jvm.internal.r implements o {
    public final c$b e;
    public final com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment i;

    public DnsFiltersFragment$e$a(c$b item, com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment) {
        super(3);
        this.e = item;
        this.i = dnsFiltersFragment;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = l.iu;
        view.setMiddleTitle(value);
        int value2 = l.iu;
        view.setSwitchTalkback(value2);
        c$b item3 = this.e;
        boolean flag = item3.b();
        view.setCheckedQuietly(flag);
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment dnsFiltersFragment = this.i;
        com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e$a$a item4 = new com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e$a$a(dnsFiltersFragment);
        view.setOnSwitchCheckedChangeListener((kotlin.jvm.functions.Function1) item4);
        c$b item5 = this.e;
        a item6 = item5.a();
        b.h((m) view, item6);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructITS, item2);
        E item3 = E.a;
        return item3;
    }
}
