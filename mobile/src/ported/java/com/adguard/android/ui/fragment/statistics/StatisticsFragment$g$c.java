package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$g$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W2.e e;

    public StatisticsFragment$g$c(W2.e item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.StatisticsFragment$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        W2.e item = this.e;
        long value = item.a();
        W2.e item2 = it.i();
        long value2 = item2.a();
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        W2.e item3 = this.e;
        long value4 = item3.b();
        W2.e item4 = it.i();
        long value5 = item4.b();
        int value6 = Long.compare(value4, value5);
        if (value6 != 0) {
            return Boolean.valueOf(false);
        }
        W2.e item5 = this.e;
        long value7 = item5.f();
        W2.e item6 = it.i();
        long value8 = item6.f();
        int value9 = Long.compare(value7, value8);
        if (value9 != 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$g item = (com.adguard.android.ui.fragment.statistics.StatisticsFragment$g) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
