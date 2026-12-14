package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$C$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment i;

    public StatisticsFragment$C$a(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(1);
        this.e = groupedStatisticsSortedBy;
        this.i = statisticsFragment;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy[] array = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.values();
        java.util.List list = f7.i.y0((Object[]) array);
        item.f(list);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.e;
        item.e((Object) groupedStatisticsSortedBy);
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$C$a$a item2 = com.adguard.android.ui.fragment.statistics.StatisticsFragment$C$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item2);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy2 = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.i;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$C$a$b item3 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$C$a$b(groupedStatisticsSortedBy2, statisticsFragment);
        item.d((kotlin.jvm.functions.Function2) item3);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
