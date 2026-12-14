package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt */
public final class ProxyServerFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment e;
    public final I0.c i;

    public ProxyServerFragment$b$a$a(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment, I0.c item) {
        super(1);
        this.e = proxyServerFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment = this.e;
        I2.V item = com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment.F(proxyServerFragment);
        I0.c item2 = this.i;
        item.i(item2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
