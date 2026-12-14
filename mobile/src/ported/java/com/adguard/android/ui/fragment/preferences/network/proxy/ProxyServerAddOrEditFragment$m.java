package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerAddOrEditFragment.kt */
public final class ProxyServerAddOrEditFragment$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment e;
    public final android.view.View i;

    public ProxyServerAddOrEditFragment$m(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, android.view.View view) {
        super(1);
        this.e = proxyServerAddOrEditFragment;
        this.i = view;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = it.a();
        S2.f$a item = (S2.f$a) object;
        if (item != null) {
            com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment = this.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.F(proxyServerAddOrEditFragment);
            if (constructITS == null) {
                com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment2 = this.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.G(proxyServerAddOrEditFragment2);
                if (constructITS2 == null) {
                    com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment3 = this.e;
                    android.view.View view = this.i;
                    com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.J(proxyServerAddOrEditFragment3, view, it);
                    return;
                }
                X4.a item2 = item.a();
                X4.b.h((p5.m) constructITS2, item2);
                com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment4 = this.e;
                android.view.View view2 = this.i;
                com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.J(proxyServerAddOrEditFragment4, view2, it);
                return;
            }
            X4.a item3 = item.a();
            X4.b.h((p5.m) constructITS, item3);
            com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment5 = this.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS3 = com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.G(proxyServerAddOrEditFragment5);
            if (constructITS3 == null) {
                com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment6 = this.e;
                android.view.View view3 = this.i;
                com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.J(proxyServerAddOrEditFragment6, view3, it);
                return;
            }
            X4.a item4 = item.a();
            X4.b.h((p5.m) constructITS3, item4);
            com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment7 = this.e;
            android.view.View view4 = this.i;
            com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment.J(proxyServerAddOrEditFragment7, view4, it);
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
