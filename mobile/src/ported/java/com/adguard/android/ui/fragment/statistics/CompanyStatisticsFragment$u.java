package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment i;
    public final String j;

    public CompanyStatisticsFragment$u(C5.b item, com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, String text) {
        super(1);
        this.e = item;
        this.i = companyStatisticsFragment;
        this.j = text;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a item3 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a(item2, companyStatisticsFragment, text);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$b item4 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
