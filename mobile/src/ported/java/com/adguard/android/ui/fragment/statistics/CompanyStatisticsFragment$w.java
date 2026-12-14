package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import C4.k;
import C4.f;
import C4.a;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$w extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.DatePeriod e;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment i;
    public final String j;

    public CompanyStatisticsFragment$w(com.adguard.android.storage.DatePeriod datePeriod, com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, String text) {
        super(1);
        this.e = datePeriod;
        this.i = companyStatisticsFragment;
        this.j = text;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.EA;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.FA;
        item3.g(value2);
        com.adguard.android.storage.DatePeriod datePeriod = this.e;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$w$a item4 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$w$a(datePeriod, companyStatisticsFragment, text);
        item.A((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
