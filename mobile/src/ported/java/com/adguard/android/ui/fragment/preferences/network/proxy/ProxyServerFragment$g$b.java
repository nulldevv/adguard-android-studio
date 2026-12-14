package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt */
public final class ProxyServerFragment$g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment e;
    public final C5.b i;

    public ProxyServerFragment$g$b(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment, C5.b item) {
        super(1);
        this.e = proxyServerFragment;
        this.i = item;
    }

    public final void a(N4.b0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onSwipe");
        kotlin.jvm.internal.E item2 = new kotlin.jvm.internal.E();
        item2.e = -1;
        N4.Z item3 = N4.Z.Left;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment = this.e;
        C5.b item4 = this.i;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a item5 = new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a(item2, proxyServerFragment, item4);
        item.c(item3, (kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        N4.b0 item = (N4.b0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
