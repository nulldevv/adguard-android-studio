package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c1.e e;

    public ApplicationStatisticsFragment$h$b(c1.e item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        c1.e item = this.e;
        t1.c item2 = item.c();
        String text = item2.e();
        c1.e item3 = it.i();
        t1.c item4 = item3.c();
        String text2 = item4.e();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h item = (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
