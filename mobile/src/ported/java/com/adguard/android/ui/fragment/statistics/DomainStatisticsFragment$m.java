package com.adguard.android.ui.fragment.statistics;

/** DomainStatisticsFragment.kt */
public final class DomainStatisticsFragment$m extends N4.v {
    public final String g;
    public final String h;
    public final String i;
    public final long j;
    public final long k;
    public final long l;
    public final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment m;

    public DomainStatisticsFragment$m(com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment, String text, String text2, String text3, long value, long value2, long value3) {
        super((t7.o) new com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m$a(domainStatisticsFragment, text, text3, value, value2, value3, text2), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m$b(text3), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m$c(value, value2, value3), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "companyName");
        kotlin.jvm.internal.p.g((Object) text2, "domain");
        kotlin.jvm.internal.p.g((Object) text3, "subdomain");
        this.m = domainStatisticsFragment;
        this.g = text;
        this.h = text2;
        this.i = text3;
        this.j = value;
        this.k = value2;
        this.l = value3;
    }

    public final long i() {
        return this.j;
    }

    public final long j() {
        return this.k;
    }

    public final String k() {
        return this.i;
    }

    public final long l() {
        return this.l;
    }
}
