package com.adguard.android.ui.fragment.statistics;

/** AllSubdomainsStatisticsFragment.kt */
public final class AllSubdomainsStatisticsFragment$b extends N4.v {
    public final String g;
    public final String h;
    public final String i;
    public final com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment j;

    public AllSubdomainsStatisticsFragment$b(com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String text, String text2, String text3, long value, long value2, long value3) {
        super((t7.o) new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a(allSubdomainsStatisticsFragment, text, text3, value, value2, value3, text2), (t7.a) null, (kotlin.jvm.functions.Function1) null, (kotlin.jvm.functions.Function1) null, false, 30, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "companyName");
        kotlin.jvm.internal.p.g((Object) text2, "domain");
        kotlin.jvm.internal.p.g((Object) text3, "subdomain");
        this.j = allSubdomainsStatisticsFragment;
        this.g = text;
        this.h = text2;
        this.i = text3;
    }

    public final String i() {
        return this.i;
    }
}
