package com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final S2.h$c e;

    public RoutingModeFragment$c$c(S2.h$c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        S2.h$c item = this.e;
        boolean flag = item.c();
        S2.h$c item2 = it.i();
        boolean flag2 = item2.c();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        S2.h$c item3 = this.e;
        boolean flag3 = item3.a();
        S2.h$c item4 = it.i();
        boolean flag4 = item4.a();
        if (flag3 != flag4) {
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
