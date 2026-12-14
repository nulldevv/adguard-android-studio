package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$a extends N4.s {
    public final W2.b g;
    public final java.util.List h;
    public final C5.a i;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment j;

    public StatisticsFragment$a(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, W2.b applicationStatistic, java.util.List appCompanies, C5.a openedHolder) {
        super((t7.o) new com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a(statisticsFragment, applicationStatistic, openedHolder, appCompanies), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$b(applicationStatistic), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$c(applicationStatistic), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) applicationStatistic, "applicationStatistic");
        kotlin.jvm.internal.p.g((Object) appCompanies, "appCompanies");
        kotlin.jvm.internal.p.g((Object) openedHolder, "openedHolder");
        this.j = statisticsFragment;
        this.g = applicationStatistic;
        this.h = appCompanies;
        this.i = openedHolder;
    }

    public final W2.b i() {
        return this.g;
    }
}
