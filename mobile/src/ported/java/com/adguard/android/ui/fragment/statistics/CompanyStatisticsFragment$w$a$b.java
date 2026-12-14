package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$w$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.storage.DatePeriod e;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment i;
    public final String j;

    public CompanyStatisticsFragment$w$a$b(com.adguard.android.storage.DatePeriod datePeriod, com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, String text) {
        super(2);
        this.e = datePeriod;
        this.i = companyStatisticsFragment;
        this.j = text;
    }

    public final void a(com.adguard.android.storage.DatePeriod newPeriod, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) newPeriod, "newPeriod");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.storage.DatePeriod datePeriod = this.e;
        if (newPeriod != datePeriod) {
            com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.i;
            V2.f item = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.E(companyStatisticsFragment);
            String text = this.j;
            item.n(newPeriod, text);
            ((y4.d) dialog).dismiss();
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.storage.DatePeriod datePeriod = (com.adguard.android.storage.DatePeriod) object;
        y4.b item = (y4.b) object2;
        this.a(datePeriod, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
