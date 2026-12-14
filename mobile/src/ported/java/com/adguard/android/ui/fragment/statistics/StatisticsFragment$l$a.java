package com.adguard.android.ui.fragment.statistics;
import y3.c;
import t7.o;
import e7.E;
import e.b;
import W2.e;
import V2.m;
import N4.e0$a;
import N4.P$b;

/** StatisticsFragment.kt */
public final class StatisticsFragment$l$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment e;
    public final e i;

    public StatisticsFragment$l$a(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, e item) {
        super(3);
        this.e = statisticsFragment;
        this.i = item;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) view);
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.e;
        m item3 = com.adguard.android.ui.fragment.statistics.StatisticsFragment.I(statisticsFragment);
        e item4 = this.i;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$l$a$a item5 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$l$a$a(weakReference);
        item3.v(item4, (kotlin.jvm.functions.Function1) item5);
        e item6 = this.i;
        String text = item6.c();
        view.setMiddleTitle(text);
        android.content.Context context = ((android.view.View) view).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.g;
        int value2 = c.a(context, value);
        ((android.view.View) view).setBackgroundColor(value2);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructITI, item2);
        E item3 = E.a;
        return item3;
    }
}
