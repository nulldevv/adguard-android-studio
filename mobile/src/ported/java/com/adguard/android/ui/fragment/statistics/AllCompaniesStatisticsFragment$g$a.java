package com.adguard.android.ui.fragment.statistics;

/** AllCompaniesStatisticsFragment.kt */
public final class AllCompaniesStatisticsFragment$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.b$b e;
    public final com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment i;
    public final String j;

    public AllCompaniesStatisticsFragment$g$a(V2.b$b item, com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment, String text) {
        super(1);
        this.e = item;
        this.i = allCompaniesStatisticsFragment;
        this.j = text;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        m7.a item2 = com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy.getEntries();
        java.util.List list = f7.q.Z0((Iterable) item2);
        item.f(list);
        V2.b$b item3 = this.e;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = item3.c();
        item.e((Object) groupedStatisticsSortedBy);
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$g$a$a item4 = com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$g$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item4);
        V2.b$b item5 = this.e;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$g$a$b item6 = new com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$g$a$b(item5, allCompaniesStatisticsFragment, text);
        item.d((kotlin.jvm.functions.Function2) item6);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
