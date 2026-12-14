package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$i$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final long e;
    public final long i;
    public final long j;

    public CompanyStatisticsFragment$i$c(long value, long value2, long value3) {
        super(1);
        this.e = value;
        this.i = value2;
        this.j = value3;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        long value = this.e;
        long value2 = it.i();
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        long value4 = this.i;
        long value5 = it.j();
        int value6 = Long.compare(value4, value5);
        if (value6 != 0) {
            return Boolean.valueOf(false);
        }
        long value7 = this.j;
        long value8 = it.l();
        int value9 = Long.compare(value7, value8);
        if (value9 != 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i item = (com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
