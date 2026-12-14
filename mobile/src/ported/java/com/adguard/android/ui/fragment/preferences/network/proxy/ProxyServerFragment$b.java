package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt */
public final class ProxyServerFragment$b extends N4.y {
    public final I0.c g;
    public final boolean h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment j;

    public ProxyServerFragment$b(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment, I0.c proxy, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a(proxy, proxyServerFragment, colorStrategy, flag), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$b(proxy), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) proxy, "proxy");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.j = proxyServerFragment;
        this.g = proxy;
        this.h = flag;
        this.i = colorStrategy;
    }

    public final X4.a i() {
        return this.i;
    }

    public final I0.c j() {
        return this.g;
    }

    public final boolean k() {
        return this.h;
    }
}
