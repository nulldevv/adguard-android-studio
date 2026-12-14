package com.adguard.android.ui.fragment.statistics;
import e7.E;
import e.f;
import L4.e;

/** StatisticsFragment.kt */
public final class StatisticsFragment$z extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment i;

    public StatisticsFragment$z(android.view.View view, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(1);
        this.e = view;
        this.i = statisticsFragment;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.f2;
        android.view.View view = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.i;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$z$a item2 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$z$a(view, statisticsFragment);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
