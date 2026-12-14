package com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final S2.h$c e;

    public RoutingModeFragment$c$b(S2.h$c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        S2.h$c item = this.e;
        com.adguard.android.storage.RoutingMode routingMode = item.b();
        S2.h$c item2 = it.i();
        com.adguard.android.storage.RoutingMode routingMode2 = item2.b();
        if (routingMode != routingMode2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c item = (com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
