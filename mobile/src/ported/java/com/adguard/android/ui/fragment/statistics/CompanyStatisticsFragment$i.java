package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$i extends N4.v {
    public final String g;
    public final String h;
    public final long i;
    public final long j;
    public final long k;
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment l;

    public CompanyStatisticsFragment$i(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, String text, String text2, long value, long value2, long value3) {
        super((t7.o) new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i$a(companyStatisticsFragment, text, text2, value, value2, value3), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i$b(text2), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i$c(value, value2, value3), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "companyName");
        kotlin.jvm.internal.p.g((Object) text2, "domain");
        this.l = companyStatisticsFragment;
        this.g = text;
        this.h = text2;
        this.i = value;
        this.j = value2;
        this.k = value3;
    }

    public final long i() {
        return this.i;
    }

    public final long j() {
        return this.j;
    }

    public final String k() {
        return this.h;
    }

    public final long l() {
        return this.k;
    }
}
