package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$m$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.e$e e;
    public final V2.e$f i;
    public final com.adguard.android.storage.DatePeriod j;
    public final C5.a k;
    public final C5.b l;

    public ApplicationStatisticsFragment$m$c(V2.e$e item, V2.e$f item2, com.adguard.android.storage.DatePeriod datePeriod, C5.a item3, C5.b item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = datePeriod;
        this.k = item3;
        this.l = item4;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        V2.e$e item = this.e;
        long value = item.a();
        V2.e$e item2 = it.i();
        long value2 = item2.a();
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return Boolean.valueOf(false);
        }
        V2.e$e item3 = this.e;
        long value4 = item3.b();
        V2.e$e item4 = it.i();
        long value5 = item4.b();
        int value6 = Long.compare(value4, value5);
        if (value6 != 0) {
            return Boolean.valueOf(false);
        }
        V2.e$e item5 = this.e;
        long value7 = item5.c();
        V2.e$e item6 = it.i();
        long value8 = item6.c();
        int value9 = Long.compare(value7, value8);
        if (value9 != 0) {
            return Boolean.valueOf(false);
        }
        V2.e$f item7 = this.i;
        V2.e$f item8 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) item7, (Object) item8);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.storage.DatePeriod datePeriod = this.j;
        com.adguard.android.storage.DatePeriod datePeriod2 = it.l();
        if (datePeriod != datePeriod2) {
            return Boolean.valueOf(false);
        }
        C5.a item9 = this.k;
        Object object = item9.a();
        Boolean item10 = (Boolean) object;
        boolean flag2 = item10.booleanValue();
        C5.a item11 = it.k();
        Object object2 = item11.a();
        Boolean item12 = (Boolean) object2;
        boolean flag3 = item12.booleanValue();
        if (flag2 != flag3) {
            return Boolean.valueOf(false);
        }
        C5.b item13 = this.l;
        Object object3 = item13.a();
        C5.b item14 = it.m();
        Object object4 = item14.a();
        if (object3 != object4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m item = (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
