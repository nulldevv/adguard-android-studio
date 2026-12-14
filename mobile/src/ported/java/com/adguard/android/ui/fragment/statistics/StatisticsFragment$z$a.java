package com.adguard.android.ui.fragment.statistics;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** StatisticsFragment.kt */
public final class StatisticsFragment$z$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment i;

    public StatisticsFragment$z$a(android.view.View view, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(1);
        this.e = view;
        this.i = statisticsFragment;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.view.View view = this.e;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.i;
        android.view.View view2 = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$z$a$a item2 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$z$a$a(statisticsFragment, view2);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
