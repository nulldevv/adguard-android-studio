package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final double e;

    public StatisticsFragment$c$b(double value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.StatisticsFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        double value = it.i();
        double value2 = this.e;
        int value3 = (value == value2 ? 0 : value < value2 ? -1 : 1);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$c item = (com.adguard.android.ui.fragment.statistics.StatisticsFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
