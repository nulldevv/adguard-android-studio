package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$j$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.m$d e;
    public final V2.m$e i;
    public final com.adguard.android.storage.DatePeriod j;
    public final C5.a k;
    public final C5.b l;

    public StatisticsFragment$j$c(V2.m$d item, V2.m$e item2, com.adguard.android.storage.DatePeriod datePeriod, C5.a item3, C5.b item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = datePeriod;
        this.k = item3;
        this.l = item4;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.StatisticsFragment$j it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        V2.m$d item = this.e;
        long value = item.a();
        V2.m$d item2 = it.i();
        long value2 = item2.a();
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        V2.m$d item3 = this.e;
        long value4 = item3.b();
        V2.m$d item4 = it.i();
        long value5 = item4.b();
        int value6 = Long.compare(value4, value5);
        if (value6 != 0) {
            return Boolean.valueOf(false);
        }
        V2.m$e item5 = this.i;
        V2.m$e item6 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) item5, (Object) item6);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.storage.DatePeriod datePeriod = this.j;
        com.adguard.android.storage.DatePeriod datePeriod2 = it.l();
        if (datePeriod != datePeriod2) {
            return Boolean.valueOf(false);
        }
        C5.a item7 = this.k;
        Object object = item7.a();
        Boolean item8 = (Boolean) object;
        boolean flag2 = item8.booleanValue();
        C5.a item9 = it.k();
        Object object2 = item9.a();
        Boolean item10 = (Boolean) object2;
        boolean flag3 = item10.booleanValue();
        if (flag2 != flag3) {
            return Boolean.valueOf(false);
        }
        C5.b item11 = this.l;
        Object object3 = item11.a();
        C5.b item12 = it.m();
        Object object4 = item12.a();
        if (object3 != object4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$j item = (com.adguard.android.ui.fragment.statistics.StatisticsFragment$j) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
