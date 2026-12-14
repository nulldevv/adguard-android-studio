package com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt */
public final class AllApplicationsStatisticsFragment$g$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final V2.a$b e;
    public final com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment i;

    public AllApplicationsStatisticsFragment$g$a$b(V2.a$b item, com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
        super(2);
        this.e = item;
        this.i = allApplicationsStatisticsFragment;
    }

    public final void a(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        V2.a$b item = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = item.b();
        if (sortedBy != groupedStatisticsSortedBy) {
            com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment = this.i;
            V2.a item2 = com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment.H(allApplicationsStatisticsFragment);
            item2.i(sortedBy);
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
