package com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$c extends N4.y {
    public final S2.h$c g;
    public final boolean h;
    public final boolean i;
    public final com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment j;

    public RoutingModeFragment$c(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, S2.h$c modeToShow, boolean flag, boolean flag2) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a(modeToShow, flag2, routingModeFragment, flag), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$b(modeToShow), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$c(modeToShow), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) modeToShow, "modeToShow");
        this.j = routingModeFragment;
        this.g = modeToShow;
        this.h = flag;
        this.i = flag2;
    }

    public final S2.h$c i() {
        return this.g;
    }
}
