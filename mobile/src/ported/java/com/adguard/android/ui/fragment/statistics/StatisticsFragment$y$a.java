package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$y$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment i;

    public StatisticsFragment$y$a(C5.b item, com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment) {
        super(1);
        this.e = item;
        this.i = statisticsFragment;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "$this$entities");
        C5.b item = this.e;
        Object object = item.a();
        V2.m$j item2 = (V2.m$j) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.i;
            com.adguard.android.ui.fragment.statistics.StatisticsFragment.C(statisticsFragment, list, item2);
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment2 = this.i;
            com.adguard.android.ui.fragment.statistics.StatisticsFragment.z(statisticsFragment2, list, item2);
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment3 = this.i;
            com.adguard.android.ui.fragment.statistics.StatisticsFragment.B(statisticsFragment3, list, item2);
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment4 = this.i;
            com.adguard.android.ui.fragment.statistics.StatisticsFragment.A(statisticsFragment4, list, item2);
            return;
        }
    }
}
