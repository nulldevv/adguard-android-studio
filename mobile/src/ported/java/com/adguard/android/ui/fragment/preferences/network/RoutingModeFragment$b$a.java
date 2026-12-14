package com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final int e;
    public final boolean i;
    public final com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment j;

    public RoutingModeFragment$b$a(int value, boolean flag, com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment) {
        super(3);
        this.e = value;
        this.i = flag;
        this.j = routingModeFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, int value, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b$a.c(routingModeFragment, value, view);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, int value, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) routingModeFragment, "this$0");
        kotlin.jvm.internal.p.d((Object) view);
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.H(routingModeFragment, value, view);
    }

    public final void b(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        String text = String.valueOf(value);
        view.setMiddleSummary(text);
        boolean flag = this.i;
        view.setEnabled(flag);
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment = this.j;
        int value2 = this.e;
        Y1.c item3 = new Y1.c(routingModeFragment, value2);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item3);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.b(item, constructITI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
