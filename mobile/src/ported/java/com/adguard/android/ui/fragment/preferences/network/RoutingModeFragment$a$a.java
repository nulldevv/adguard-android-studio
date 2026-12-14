package com.adguard.android.ui.fragment.preferences.network;
import t7.o;
import g5.k;
import e7.E;
import e.f;
import Y1.b;
import Y1.a;
import N4.e0$a;
import N4.P$b;
import D1.h;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$a$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment e;

    public RoutingModeFragment$a$a(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment) {
        super(3);
        this.e = routingModeFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$a$a.d(routingModeFragment, view);
    }

    public static void b(android.view.View view, com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, android.view.View view2) {
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$a$a.e(view, routingModeFragment, view2);
    }

    public static final void d(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) routingModeFragment, "this$0");
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.E(routingModeFragment);
    }

    public static final void e(android.view.View view, com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, android.view.View view2) {
        kotlin.jvm.internal.p.g((Object) view, "$view");
        kotlin.jvm.internal.p.g((Object) routingModeFragment, "this$0");
        k item = k.a;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        h item2 = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.B(routingModeFragment);
        String text = item2.O();
        k.F(item, context, text, (android.view.View) null, false, 12, (Object) null);
    }

    public final void c(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.n1;
        android.view.View view2 = item.b(value);
        if (view2 == null) {
            int value2 = f.E3;
            android.view.View view3 = item.b(value2);
            if (view3 == null) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment = this.e;
            b item3 = new b(view, routingModeFragment);
            view3.setOnClickListener((android.view.View.OnClickListener) item3);
            return;
        }
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment2 = this.e;
        a item4 = new a(routingModeFragment2);
        view2.setOnClickListener((android.view.View.OnClickListener) item4);
        int value3 = f.E3;
        android.view.View view4 = item.b(value3);
        if (view4 == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment3 = this.e;
        b item5 = new b(view, routingModeFragment3);
        view4.setOnClickListener((android.view.View.OnClickListener) item5);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.c(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
