package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$s$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment$t e;

    public StatisticsFragment$s$b(com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.StatisticsFragment$s it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item = this.e;
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$t item2 = it.j();
        if (item != item2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$s item = (com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
