package com.adguard.android.ui.fragment.statistics;

/** AllCompaniesStatisticsFragment.kt */
public final class AllCompaniesStatisticsFragment$g$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final V2.b$b e;
    public final com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment i;
    public final String j;

    public AllCompaniesStatisticsFragment$g$a$b(V2.b$b item, com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment, String text) {
        super(2);
        this.e = item;
        this.i = allCompaniesStatisticsFragment;
        this.j = text;
    }

    public final void a(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        V2.b$b item = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = item.c();
        if (sortedBy != groupedStatisticsSortedBy) {
            com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment = this.i;
            V2.b item2 = com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment.G(allCompaniesStatisticsFragment);
            String text = this.j;
            item2.i(sortedBy, text);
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
