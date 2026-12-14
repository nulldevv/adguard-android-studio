package com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment e;
    public final S2.h$c i;

    public RoutingModeFragment$c$a$a(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, S2.h$c item) {
        super(1);
        this.e = routingModeFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment = this.e;
        S2.h item = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.D(routingModeFragment);
        S2.h$c item2 = this.i;
        com.adguard.android.storage.RoutingMode routingMode = item2.b();
        item.g(routingMode);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
