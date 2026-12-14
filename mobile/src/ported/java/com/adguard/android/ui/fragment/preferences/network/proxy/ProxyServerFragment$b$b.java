package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt */
public final class ProxyServerFragment$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I0.c e;

    public ProxyServerFragment$b$b(I0.c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I0.c item = this.e;
        Integer integer = item.e();
        I0.c item2 = it.j();
        Integer integer2 = item2.e();
        boolean flag = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b item = (com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
