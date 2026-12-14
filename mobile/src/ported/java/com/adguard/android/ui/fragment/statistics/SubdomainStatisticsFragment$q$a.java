package com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt */
public final class SubdomainStatisticsFragment$q$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.DatePeriod e;
    public final com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment i;
    public final String j;
    public final String k;
    public final String l;

    public SubdomainStatisticsFragment$q$a(com.adguard.android.storage.DatePeriod datePeriod, com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment, String text, String text2, String text3) {
        super(1);
        this.e = datePeriod;
        this.i = subdomainStatisticsFragment;
        this.j = text;
        this.k = text2;
        this.l = text3;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        com.adguard.android.storage.DatePeriod[] array = com.adguard.android.storage.DatePeriod.values();
        java.util.List list = f7.i.y0((Object[]) array);
        item.f(list);
        com.adguard.android.storage.DatePeriod datePeriod = this.e;
        item.e((Object) datePeriod);
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a$a item2 = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a$a.e;
        item.c((kotlin.jvm.functions.Function2) item2);
        com.adguard.android.storage.DatePeriod datePeriod2 = this.e;
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment = this.i;
        String text = this.j;
        String text2 = this.k;
        String text3 = this.l;
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a$b item3 = new com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a$b(datePeriod2, subdomainStatisticsFragment, text, text2, text3);
        item.d((kotlin.jvm.functions.Function2) item3);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
