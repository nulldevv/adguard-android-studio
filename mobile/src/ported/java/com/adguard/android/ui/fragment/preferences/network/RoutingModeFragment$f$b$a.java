package com.adguard.android.ui.fragment.preferences.network;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import S2.h;
import N8.o;
import D4.j;
import D4.e;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$f$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment i;

    public RoutingModeFragment$f$b$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment) {
        super(1);
        this.e = item;
        this.i = routingModeFragment;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, b item2, j item3) {
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$b$a.c(item, routingModeFragment, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) routingModeFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            h item3 = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.D(routingModeFragment);
            boolean flag = item3.c((Integer) null);
            if (flag) {
                if (0 == 0) {
                    ((y4.d) dialog).dismiss();
                    return;
                }
                int value = ((Number) 0).intValue();
                h item4 = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.D(routingModeFragment);
                item4.f(value);
                ((y4.d) dialog).dismiss();
                return;
            }
            Object object2 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object2;
            if (constructLEIT2 == null) {
                return;
            }
            int value2 = l.Sg;
            Long item5 = Long.valueOf(81L);
            Long item6 = Long.valueOf(65535L);
            Object[] array = new Object[] {item5, item6};
            String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) routingModeFragment, value2, array, (String) null, 4, (Object) null);
            constructLEIT2.z((CharSequence) text, 1);
            return;
        }
        String text2 = constructLEIT.getTrimmedText();
        if (text2 == null) {
            h item7 = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.D(routingModeFragment);
            boolean flag2 = item7.c((Integer) null);
            if (flag2) {
                if (0 == 0) {
                    ((y4.d) dialog).dismiss();
                    return;
                }
                int value3 = ((Number) 0).intValue();
                h item8 = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.D(routingModeFragment);
                item8.f(value3);
                ((y4.d) dialog).dismiss();
                return;
            }
            Object object3 = item.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object3;
            if (constructLEIT3 == null) {
                return;
            }
            int value4 = l.Sg;
            Long item9 = Long.valueOf(81L);
            Long item10 = Long.valueOf(65535L);
            Object[] array2 = new Object[] {item9, item10};
            String text3 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) routingModeFragment, value4, array2, (String) null, 4, (Object) null);
            constructLEIT3.z((CharSequence) text3, 1);
            return;
        }
        Integer integer = o.m(text2);
        h item11 = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.D(routingModeFragment);
        boolean flag3 = item11.c(integer);
        if (flag3) {
            if (integer == null) {
                ((y4.d) dialog).dismiss();
                return;
            }
            int value5 = ((Number) integer).intValue();
            h item12 = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment.D(routingModeFragment);
            item12.f(value5);
            ((y4.d) dialog).dismiss();
            return;
        }
        Object object4 = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object4;
        if (constructLEIT4 == null) {
            return;
        }
        int value6 = l.Sg;
        Long item13 = Long.valueOf(81L);
        Long item14 = Long.valueOf(65535L);
        Object[] array3 = new Object[] {item13, item14};
        String text4 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) routingModeFragment, value6, array3, (String) null, 4, (Object) null);
        constructLEIT4.z((CharSequence) text4, 1);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.Tg;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment = this.i;
        Y1.e item4 = new Y1.e(item3, routingModeFragment);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
