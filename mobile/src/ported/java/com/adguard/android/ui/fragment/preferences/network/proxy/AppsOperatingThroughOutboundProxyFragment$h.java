package com.adguard.android.ui.fragment.preferences.network.proxy;
import e7.E;
import e.f;
import L4.e;

/** AppsOperatingThroughOutboundProxyFragment.kt */
public final class AppsOperatingThroughOutboundProxyFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment e;
    public final android.view.View i;

    public AppsOperatingThroughOutboundProxyFragment$h(com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, android.view.View view) {
        super(1);
        this.e = appsOperatingThroughOutboundProxyFragment;
        this.i = view;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.q3;
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment = this.e;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h$a item2 = new com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h$a(appsOperatingThroughOutboundProxyFragment, view);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
        int value2 = f.V2;
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment2 = this.e;
        android.view.View view2 = this.i;
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h$b item3 = new com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h$b(appsOperatingThroughOutboundProxyFragment2, view2);
        item.c(value2, (kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
