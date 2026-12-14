package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$r$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;

    public StatisticsFragment$r$c(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        super(1);
        this.e = groupedStatisticsSortedBy;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.StatisticsFragment$r it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy2 = it.i();
        if (groupedStatisticsSortedBy != groupedStatisticsSortedBy2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$r item = (com.adguard.android.ui.fragment.statistics.StatisticsFragment$r) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
