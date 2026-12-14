package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import C4.k;
import C4.f;
import C4.a;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$v extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment i;
    public final String j;

    public CompanyStatisticsFragment$v(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, String text) {
        super(1);
        this.e = groupedStatisticsSortedBy;
        this.i = companyStatisticsFragment;
        this.j = text;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.IA;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.JA;
        item3.g(value2);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.e;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$v$a item4 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$v$a(groupedStatisticsSortedBy, companyStatisticsFragment, text);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
