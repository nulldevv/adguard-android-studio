package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$c {
    public final int a;
    public final java.util.Collection b;
    public final e7.n c;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment d;

    public CompanyStatisticsFragment$c(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, int value, java.util.Collection points, e7.n legend) {
        kotlin.jvm.internal.p.g((Object) points, "points");
        kotlin.jvm.internal.p.g((Object) legend, "legend");
        this.d = companyStatisticsFragment;
        this.a = value;
        this.b = points;
        this.c = legend;
    }

    public final int a() {
        return this.a;
    }

    public final e7.n b() {
        return this.c;
    }

    public final java.util.Collection c() {
        return this.b;
    }
}
