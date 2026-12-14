package com.adguard.android.ui.fragment.preferences.network.proxy;
import y4.d$b;
import y4.b;
import t7.a;
import m3.P;
import m3.N;
import e7.E;
import e.l;
import a2.d;
import D4.j;
import D4.e;

/** AppsOperatingThroughOutboundProxyFragment.kt */
public final class AppsOperatingThroughOutboundProxyFragment$o$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment e;

    public AppsOperatingThroughOutboundProxyFragment$o$a$a(com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment) {
        super(1);
        this.e = appsOperatingThroughOutboundProxyFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, b item, j item2) {
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o$a$a.c(appsOperatingThroughOutboundProxyFragment, item, item2);
    }

    private static final void c(com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, b dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) appsOperatingThroughOutboundProxyFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        progress.start();
        N item = com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment.J(appsOperatingThroughOutboundProxyFragment);
        P item2 = item.getBackground();
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o$a$a$a item3 = new com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o$a$a$a(appsOperatingThroughOutboundProxyFragment, progress, dialog);
        item2.d((a) item3);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        i5.d item2 = item.d();
        int value = l.Hq;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment = this.e;
        d item3 = new d(appsOperatingThroughOutboundProxyFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
