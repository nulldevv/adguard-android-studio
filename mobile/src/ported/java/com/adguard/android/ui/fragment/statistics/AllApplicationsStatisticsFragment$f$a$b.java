package com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt */
public final class AllApplicationsStatisticsFragment$f$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final V2.a$b e;
    public final com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment i;

    public AllApplicationsStatisticsFragment$f$a$b(V2.a$b item, com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
        super(2);
        this.e = item;
        this.i = allApplicationsStatisticsFragment;
    }

    public final void a(com.adguard.android.storage.DatePeriod period, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) period, "period");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        V2.a$b item = this.e;
        com.adguard.android.storage.DatePeriod datePeriod = item.a();
        if (period != datePeriod) {
            com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment = this.i;
            V2.a item2 = com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment.H(allApplicationsStatisticsFragment);
            item2.h(period);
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
