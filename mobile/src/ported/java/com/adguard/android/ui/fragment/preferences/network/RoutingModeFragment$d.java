package com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final android.view.View j;

    public RoutingModeFragment$d(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view) {
        super(1);
        this.e = routingModeFragment;
        this.i = recyclerView;
        this.j = view;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.C(routingModeFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recycler");
            N4.Q item2 = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.G(routingModeFragment2, recyclerView, it);
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.F(routingModeFragment2, item2);
            h5.a item3 = h5.a.a;
            android.view.View view = this.j;
            kotlin.jvm.internal.p.f((Object) view, "$preloader");
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
            kotlin.jvm.internal.p.f((Object) recyclerView2, "$recycler");
            h5.a.p(item3, view, (android.view.View) recyclerView2, (t7.a) null, 4, (Object) null);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
