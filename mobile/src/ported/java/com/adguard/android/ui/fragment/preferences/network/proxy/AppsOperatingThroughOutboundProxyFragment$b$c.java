package com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt */
public final class AppsOperatingThroughOutboundProxyFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public AppsOperatingThroughOutboundProxyFragment$b$c(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        int value2 = it.o();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b item = (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
