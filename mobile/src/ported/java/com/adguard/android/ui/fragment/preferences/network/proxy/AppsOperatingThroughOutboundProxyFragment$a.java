package com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt */
public final class AppsOperatingThroughOutboundProxyFragment$a extends N4.x {
    public final String g;
    public final String h;
    public final int i;
    public final boolean j;
    public final C5.a k;
    public final X4.a l;
    public final com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment m;

    public AppsOperatingThroughOutboundProxyFragment$a(com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, String text, String text2, int value, boolean flag, C5.a item, X4.a item2) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$a(text, flag, appsOperatingThroughOutboundProxyFragment, text2, item2, item, value), (t7.a) new com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$b(appsOperatingThroughOutboundProxyFragment, text, text2, value, flag, item, item2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$c(text2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$d(text, value, item, item2), false, 16, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "name");
        kotlin.jvm.internal.p.g((Object) text2, "packageName");
        kotlin.jvm.internal.p.g((Object) item, "checkedHolder");
        kotlin.jvm.internal.p.g((Object) item2, "colorStrategy");
        this.m = appsOperatingThroughOutboundProxyFragment;
        this.g = text;
        this.h = text2;
        this.i = value;
        this.j = flag;
        this.k = item;
        this.l = item2;
    }

    public final C5.a i() {
        return this.k;
    }

    public final X4.a j() {
        return this.l;
    }

    public final String k() {
        return this.g;
    }

    public final String l() {
        return this.h;
    }

    public final int m() {
        return this.i;
    }
}
