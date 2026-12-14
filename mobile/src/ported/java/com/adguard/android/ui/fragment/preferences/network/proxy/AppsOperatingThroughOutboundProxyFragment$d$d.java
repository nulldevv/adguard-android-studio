package com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt */
public final class AppsOperatingThroughOutboundProxyFragment$d$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final int i;
    public final X4.a j;

    public AppsOperatingThroughOutboundProxyFragment$d$d(String text, int value, X4.a item) {
        super(1);
        this.e = text;
        this.i = value;
        this.j = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.k();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        int value = this.i;
        int value2 = it.m();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        X4.a item = this.j;
        X4.a item2 = it.j();
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d item = (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
