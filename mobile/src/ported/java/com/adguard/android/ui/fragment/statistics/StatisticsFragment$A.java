package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** StatisticsFragment.kt */
public final class StatisticsFragment$A extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment e;

    public StatisticsFragment$A(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(1);
        this.e = statisticsFragment;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.DA;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.CA;
        item3.g(value2);
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$A$a item4 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$A$a(statisticsFragment);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
