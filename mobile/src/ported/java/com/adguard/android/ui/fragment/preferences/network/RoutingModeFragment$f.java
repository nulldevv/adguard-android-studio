package com.adguard.android.ui.fragment.preferences.network;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.b;
import C4.a;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment i;

    public RoutingModeFragment$f(int value, com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment) {
        super(1);
        this.e = value;
        this.i = routingModeFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        d item3 = ((a) item).v();
        int value = l.Ug;
        item3.h(value);
        int value2 = g.J;
        int value3 = this.e;
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a item4 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a(item2, value3);
        item.C(value2, (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment = this.i;
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$b item5 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$b(item2, routingModeFragment);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
