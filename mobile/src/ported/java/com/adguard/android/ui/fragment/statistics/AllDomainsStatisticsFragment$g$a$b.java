package com.adguard.android.ui.fragment.statistics;

/** AllDomainsStatisticsFragment.kt */
public final class AllDomainsStatisticsFragment$g$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final V2.c$a e;
    public final com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment i;
    public final String j;

    public AllDomainsStatisticsFragment$g$a$b(V2.c$a item, com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment, String text) {
        super(2);
        this.e = item;
        this.i = allDomainsStatisticsFragment;
        this.j = text;
    }

    public final void a(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy sortedBy, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) sortedBy, "sortedBy");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        V2.c$a item = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = item.d();
        if (sortedBy != groupedStatisticsSortedBy) {
            com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.i;
            V2.c item2 = com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment.G(allDomainsStatisticsFragment);
            String text = this.j;
            item2.h(sortedBy, text);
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
