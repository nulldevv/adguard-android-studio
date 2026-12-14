package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W2.b e;

    public StatisticsFragment$a$c(W2.b item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.StatisticsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        W2.b item = this.e;
        long value = item.b();
        W2.b item2 = it.i();
        long value2 = item2.b();
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        W2.b item3 = this.e;
        long value4 = item3.c();
        W2.b item4 = it.i();
        long value5 = item4.c();
        int value6 = Long.compare(value4, value5);
        if (value6 != 0) {
            return Boolean.valueOf(false);
        }
        W2.b item5 = this.e;
        long value7 = item5.e();
        W2.b item6 = it.i();
        long value8 = item6.e();
        int value9 = Long.compare(value7, value8);
        if (value9 != 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$a item = (com.adguard.android.ui.fragment.statistics.StatisticsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
