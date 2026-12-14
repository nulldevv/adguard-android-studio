package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.DatePeriod e;
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment i;
    public final String j;

    public ApplicationStatisticsFragment$t$a(com.adguard.android.storage.DatePeriod datePeriod, com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment, String text) {
        super(1);
        this.e = datePeriod;
        this.i = applicationStatisticsFragment;
        this.j = text;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        com.adguard.android.storage.DatePeriod[] array = com.adguard.android.storage.DatePeriod.values();
        java.util.List list = f7.i.y0((Object[]) array);
        item.f(list);
        com.adguard.android.storage.DatePeriod datePeriod = this.e;
        item.e((Object) datePeriod);
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t$a$a item2 = com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item2);
        com.adguard.android.storage.DatePeriod datePeriod2 = this.e;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t$a$b item3 = new com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t$a$b(datePeriod2, applicationStatisticsFragment, text);
        item.d((kotlin.jvm.functions.Function2) item3);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
