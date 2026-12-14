package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$a extends N4.w {
    public final String g;
    public final String h;
    public final int i;
    public final V2.e$a j;
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment k;

    public ApplicationStatisticsFragment$a(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment, String packageName, String appName, int value, V2.e$a settings) {
        super((t7.o) new com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a(applicationStatisticsFragment, packageName, appName, settings, value), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$b(value), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$c(settings), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) appName, "appName");
        kotlin.jvm.internal.p.g((Object) settings, "settings");
        this.k = applicationStatisticsFragment;
        this.g = packageName;
        this.h = appName;
        this.i = value;
        this.j = settings;
    }

    public final V2.e$a i() {
        return this.j;
    }

    public final int j() {
        return this.i;
    }
}
