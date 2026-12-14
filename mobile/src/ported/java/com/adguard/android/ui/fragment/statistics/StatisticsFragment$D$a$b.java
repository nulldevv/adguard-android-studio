package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$D$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.storage.DatePeriod e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment i;

    public StatisticsFragment$D$a$b(com.adguard.android.storage.DatePeriod datePeriod, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(2);
        this.e = datePeriod;
        this.i = statisticsFragment;
    }

    public final void a(com.adguard.android.storage.DatePeriod period, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) period, "period");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.storage.DatePeriod datePeriod = this.e;
        if (period != datePeriod) {
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.i;
            V2.m item = com.adguard.android.ui.fragment.statistics.StatisticsFragment.I(statisticsFragment);
            item.z(period);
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
