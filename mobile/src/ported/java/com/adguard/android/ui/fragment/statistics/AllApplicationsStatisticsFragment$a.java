package com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt */
public final class AllApplicationsStatisticsFragment$a extends N4.v {
    public final String g;
    public final String h;
    public final com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment i;

    public AllApplicationsStatisticsFragment$a(com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment, String text, String text2, long value, long value2, long value3) {
        super((t7.o) new com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a(allApplicationsStatisticsFragment, text, text2, value, value2, value3), (t7.a) null, (kotlin.jvm.functions.Function1) null, (kotlin.jvm.functions.Function1) null, false, 30, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "packageName");
        kotlin.jvm.internal.p.g((Object) text2, "name");
        this.i = allApplicationsStatisticsFragment;
        this.g = text;
        this.h = text2;
    }

    public final String i() {
        return this.h;
    }

    public final String j() {
        return this.g;
    }
}
