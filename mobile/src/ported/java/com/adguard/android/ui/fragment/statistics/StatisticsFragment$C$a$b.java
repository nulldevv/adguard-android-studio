package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$C$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment i;

    public StatisticsFragment$C$a$b(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(2);
        this.e = groupedStatisticsSortedBy;
        this.i = statisticsFragment;
    }

    public final void a(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.e;
        if (sortedBy != groupedStatisticsSortedBy) {
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.i;
            V2.m item = com.adguard.android.ui.fragment.statistics.StatisticsFragment.I(statisticsFragment);
            item.B(sortedBy);
            ((y4.d) dialog).dismiss();
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = (com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy) object;
        y4.b item = (y4.b) object2;
        this.a(groupedStatisticsSortedBy, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
