package com.adguard.android.ui.fragment.statistics;

/** AllDomainsStatisticsFragment.kt */
public final class AllDomainsStatisticsFragment$f$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final V2.c$a e;
    public final com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment i;
    public final String j;

    public AllDomainsStatisticsFragment$f$a$b(V2.c$a item, com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment, String text) {
        super(2);
        this.e = item;
        this.i = allDomainsStatisticsFragment;
        this.j = text;
    }

    public final void a(com.adguard.android.storage.DatePeriod period, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) period, "period");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        V2.c$a item = this.e;
        com.adguard.android.storage.DatePeriod datePeriod = item.c();
        if (period != datePeriod) {
            com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.i;
            V2.c item2 = com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment.G(allDomainsStatisticsFragment);
            String text = this.j;
            item2.g(period, text);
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
