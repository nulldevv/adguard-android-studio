package com.adguard.android.ui.fragment.preferences.network.proxy;
import i5.d;
import e7.E;
import e.l;
import N4.d0;
import N4.a0;
import C5.b;

/** ProxyServerFragment.kt */
public final class ProxyServerFragment$g$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment i;
    public final b j;

    public ProxyServerFragment$g$b$a(kotlin.jvm.internal.E item, com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment, b item2) {
        super(1);
        this.e = item;
        this.i = proxyServerFragment;
        this.j = item2;
    }

    public final void a(d0 item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$remove");
        kotlin.jvm.internal.E item2 = this.e;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment = this.i;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a item3 = new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a(item2, proxyServerFragment);
        ((a0) item).a((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment proxyServerFragment2 = this.i;
        kotlin.jvm.internal.E item4 = this.e;
        b item5 = this.j;
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b item6 = new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b(proxyServerFragment2, item4, item5);
        ((a0) item).j((kotlin.jvm.functions.Function1) item6);
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$c item7 = com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$c.e;
        ((a0) item).i((kotlin.jvm.functions.Function1) item7);
        d item8 = ((a0) item).f();
        int value = l.hr;
        item8.h(value);
    }

    public Object invoke(Object object) {
        d0 item = (d0) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
