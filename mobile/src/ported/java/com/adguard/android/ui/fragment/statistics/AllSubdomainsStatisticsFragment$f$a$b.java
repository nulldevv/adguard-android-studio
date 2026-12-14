package com.adguard.android.ui.fragment.statistics;

/** AllSubdomainsStatisticsFragment.kt */
public final class AllSubdomainsStatisticsFragment$f$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final V2.d$a e;
    public final com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment i;
    public final String j;
    public final String k;

    public AllSubdomainsStatisticsFragment$f$a$b(V2.d$a item, com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String text, String text2) {
        super(2);
        this.e = item;
        this.i = allSubdomainsStatisticsFragment;
        this.j = text;
        this.k = text2;
    }

    public final void a(com.adguard.android.storage.DatePeriod period, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) period, "period");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        V2.d$a item = this.e;
        com.adguard.android.storage.DatePeriod datePeriod = item.c();
        if (period != datePeriod) {
            com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment = this.i;
            V2.d item2 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.G(allSubdomainsStatisticsFragment);
            String text = this.j;
            String text2 = this.k;
            item2.g(period, text, text2);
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
