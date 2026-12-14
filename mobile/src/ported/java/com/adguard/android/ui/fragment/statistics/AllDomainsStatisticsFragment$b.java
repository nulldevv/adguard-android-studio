package com.adguard.android.ui.fragment.statistics;

/** AllDomainsStatisticsFragment.kt */
public final class AllDomainsStatisticsFragment$b extends N4.v {
    public final String g;
    public final String h;
    public final com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment i;

    public AllDomainsStatisticsFragment$b(com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment, String text, String text2, long value, long value2, long value3) {
        super((t7.o) new com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$b$a(allDomainsStatisticsFragment, text, text2, value, value2, value3), (t7.a) null, (kotlin.jvm.functions.Function1) null, (kotlin.jvm.functions.Function1) null, false, 30, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "companyName");
        kotlin.jvm.internal.p.g((Object) text2, "domain");
        this.i = allDomainsStatisticsFragment;
        this.g = text;
        this.h = text2;
    }

    public final String i() {
        return this.h;
    }
}
