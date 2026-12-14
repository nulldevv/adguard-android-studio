package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$q$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;

    public CompanyStatisticsFragment$q$c(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        super(1);
        this.e = groupedStatisticsSortedBy;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy2 = it.i();
        if (groupedStatisticsSortedBy != groupedStatisticsSortedBy2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q item = (com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
