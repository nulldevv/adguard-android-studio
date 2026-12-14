package com.adguard.android.ui.fragment.preferences.network;
import t7.o;
import e7.E;
import e.l;
import e.b;
import S2.h$c;
import N4.e0$a;
import N4.P$b;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$c$a extends kotlin.jvm.internal.r implements o {
    public final h$c e;
    public final boolean i;
    public final com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment j;
    public final boolean k;

    public RoutingModeFragment$c$a(h$c item, boolean flag, com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment, boolean flag2) {
        super(3);
        this.e = item;
        this.i = flag;
        this.j = routingModeFragment;
        this.k = flag2;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, P$b assistant) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) assistant, "assistant");
        h$c item2 = this.e;
        com.adguard.android.storage.RoutingMode routingMode = item2.b();
        int[] array = com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$b.a;
        int value = ((Enum) routingMode).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            int value3 = l.Gy;
            int value4 = l.Hy;
            view.t(value3, value4);
            view.setMiddleNote((String) null);
            int value5 = l.Gy;
            view.setCompoundButtonTalkback(value5);
            h$c item3 = this.e;
            boolean flag = item3.a();
            view.setEnabled(flag);
            h$c item4 = this.e;
            boolean flag2 = item4.c();
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment = this.j;
            h$c item5 = this.e;
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a item6 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a(routingModeFragment, item5);
            view.v(flag2, (kotlin.jvm.functions.Function1) item6);
            return;
        }
        if (value2 == 2) {
            int value6 = l.Dy;
            int value7 = l.Fy;
            view.t(value6, value7);
            boolean flag3 = this.i;
            if (flag3) {
                view.setMiddleNote((String) null);
                int value8 = b.E;
                view.setMiddleNoteColorByAttr(value8);
                int value9 = l.Dy;
                view.setCompoundButtonTalkback(value9);
                h$c item7 = this.e;
                boolean flag4 = item7.a();
                view.setEnabled(flag4);
                h$c item8 = this.e;
                boolean flag5 = item8.c();
                com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment2 = this.j;
                h$c item9 = this.e;
                com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a item10 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a(routingModeFragment2, item9);
                view.v(flag5, (kotlin.jvm.functions.Function1) item10);
                return;
            }
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment3 = this.j;
            android.content.Context context = ((androidx.fragment.app.Fragment) routingModeFragment3).getContext();
            if (context == null) {
                view.setMiddleNote((String) null);
                int value10 = b.E;
                view.setMiddleNoteColorByAttr(value10);
                int value11 = l.Dy;
                view.setCompoundButtonTalkback(value11);
                h$c item11 = this.e;
                boolean flag6 = item11.a();
                view.setEnabled(flag6);
                h$c item12 = this.e;
                boolean flag7 = item12.c();
                com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment4 = this.j;
                h$c item13 = this.e;
                com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a item14 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a(routingModeFragment4, item13);
                view.v(flag7, (kotlin.jvm.functions.Function1) item14);
                return;
            }
            int value12 = l.Ey;
            String text = context.getString(value12);
            view.setMiddleNote(text);
            int value13 = b.E;
            view.setMiddleNoteColorByAttr(value13);
            int value14 = l.Dy;
            view.setCompoundButtonTalkback(value14);
            h$c item15 = this.e;
            boolean flag8 = item15.a();
            view.setEnabled(flag8);
            h$c item16 = this.e;
            boolean flag9 = item16.c();
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment5 = this.j;
            h$c item17 = this.e;
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a item18 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a(routingModeFragment5, item17);
            view.v(flag9, (kotlin.jvm.functions.Function1) item18);
            return;
        }
        if (value2 == 3) {
            int value15 = l.Iy;
            int value16 = l.Ly;
            view.t(value15, value16);
            boolean flag10 = this.k;
            if (flag10) {
                int value17 = l.Ky;
                view.setMiddleNote(value17);
                int value18 = b.E;
                view.setMiddleNoteColorByAttr(value18);
                h$c item19 = this.e;
                boolean flag11 = item19.a();
                view.setEnabled(flag11);
                h$c item20 = this.e;
                boolean flag12 = item20.c();
                com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment6 = this.j;
                h$c item21 = this.e;
                com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a item22 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a(routingModeFragment6, item21);
                view.v(flag12, (kotlin.jvm.functions.Function1) item22);
                return;
            }
            boolean flag13 = this.i;
            if (flag13) {
                int value19 = l.Ky;
                view.setMiddleNote(value19);
                int value20 = b.E;
                view.setMiddleNoteColorByAttr(value20);
                h$c item23 = this.e;
                boolean flag14 = item23.a();
                view.setEnabled(flag14);
                h$c item24 = this.e;
                boolean flag15 = item24.c();
                com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment7 = this.j;
                h$c item25 = this.e;
                com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a item26 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a(routingModeFragment7, item25);
                view.v(flag15, (kotlin.jvm.functions.Function1) item26);
                return;
            }
            int value21 = l.Jy;
            view.setMiddleNote(value21);
            int value22 = b.E;
            view.setMiddleNoteColorByAttr(value22);
            int value23 = l.Iy;
            view.setCompoundButtonTalkback(value23);
            h$c item27 = this.e;
            boolean flag16 = item27.a();
            view.setEnabled(flag16);
            h$c item28 = this.e;
            boolean flag17 = item28.c();
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment8 = this.j;
            h$c item29 = this.e;
            com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a item30 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a(routingModeFragment8, item29);
            view.v(flag17, (kotlin.jvm.functions.Function1) item30);
            return;
        }
        h$c item31 = this.e;
        boolean flag18 = item31.a();
        view.setEnabled(flag18);
        h$c item32 = this.e;
        boolean flag19 = item32.c();
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment routingModeFragment9 = this.j;
        h$c item33 = this.e;
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a item34 = new com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a(routingModeFragment9, item33);
        view.v(flag19, (kotlin.jvm.functions.Function1) item34);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructRTI, item2);
        E item3 = E.a;
        return item3;
    }
}
