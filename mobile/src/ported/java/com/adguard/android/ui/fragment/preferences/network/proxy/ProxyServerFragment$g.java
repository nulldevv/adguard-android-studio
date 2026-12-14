package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt */
public final class ProxyServerFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment e;
    public final C5.b i;

    public ProxyServerFragment$g(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment, C5.b item) {
        super(1);
        this.e = proxyServerFragment;
        this.i = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.i;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment = this.e;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a item3 = new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a(item2, proxyServerFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment2 = this.e;
        C5.b item4 = this.i;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b item5 = new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b(proxyServerFragment2, item4);
        ((N4.a) item).v((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment3 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.D(proxyServerFragment3);
        if (constructLEIT == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment4 = this.e;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c item6 = new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c(proxyServerFragment4);
        ((N4.a) item).z(constructLEIT, (kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
