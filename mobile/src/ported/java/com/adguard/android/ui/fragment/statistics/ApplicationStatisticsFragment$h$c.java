package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$h$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c1.e e;

    public ApplicationStatisticsFragment$h$c(c1.e item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        c1.e item = this.e;
        long value = item.e();
        c1.e item2 = it.i();
        long value2 = item2.e();
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        c1.e item3 = this.e;
        long value4 = item3.a();
        c1.e item4 = it.i();
        long value5 = item4.a();
        int value6 = Long.compare(value4, value5);
        if (value6 != 0) {
            return Boolean.valueOf(false);
        }
        c1.e item5 = this.e;
        long value7 = item5.b();
        c1.e item6 = it.i();
        long value8 = item6.b();
        int value9 = Long.compare(value7, value8);
        if (value9 != 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h item = (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
