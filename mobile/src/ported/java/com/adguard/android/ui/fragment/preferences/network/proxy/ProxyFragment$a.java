package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyFragment.kt */
public final class ProxyFragment$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public ProxyFragment$a(Object object) {
        super(2, object, com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
    }

    public final void b(int value, android.os.Bundle bundle) {
        Object object = this.receiver;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment proxyFragment = (com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) object;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment.F(proxyFragment, value, bundle);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.b(value, bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
