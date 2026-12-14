package com.adguard.android.ui.fragment.statistics;

/** AllCompaniesStatisticsFragment.kt */
public final class AllCompaniesStatisticsFragment$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.b$b e;
    public final com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment i;
    public final String j;

    public AllCompaniesStatisticsFragment$f$a(V2.b$b item, com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment, String text) {
        super(1);
        this.e = item;
        this.i = allCompaniesStatisticsFragment;
        this.j = text;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        m7.a item2 = com.adguard.android.storage.DatePeriod.getEntries();
        java.util.List list = f7.q.Z0((Iterable) item2);
        item.f(list);
        V2.b$b item3 = this.e;
        com.adguard.android.storage.DatePeriod datePeriod = item3.b();
        item.e((Object) datePeriod);
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$f$a$a item4 = com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$f$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item4);
        V2.b$b item5 = this.e;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$f$a$b item6 = new com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$f$a$b(item5, allCompaniesStatisticsFragment, text);
        item.d((kotlin.jvm.functions.Function2) item6);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
