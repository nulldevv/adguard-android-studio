package com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt */
public final class AllApplicationsStatisticsFragment$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.a$b e;
    public final com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment i;

    public AllApplicationsStatisticsFragment$f$a(V2.a$b item, com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
        super(1);
        this.e = item;
        this.i = allApplicationsStatisticsFragment;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        m7.a item2 = com.adguard.android.storage.DatePeriod.getEntries();
        java.util.List list = f7.q.Z0((Iterable) item2);
        item.f(list);
        V2.a$b item3 = this.e;
        com.adguard.android.storage.DatePeriod datePeriod = item3.a();
        item.e((Object) datePeriod);
        com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$a item4 = com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item4);
        V2.a$b item5 = this.e;
        com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment = this.i;
        com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$b item6 = new com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$b(item5, allApplicationsStatisticsFragment);
        item.d((kotlin.jvm.functions.Function2) item6);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
