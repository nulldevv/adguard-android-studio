package com.adguard.android.ui.fragment.statistics;
import e7.E;
import e.f;
import L4.e;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$o$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment e;
    public final int i;

    public ApplicationStatisticsFragment$o$a$a(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment, int value) {
        super(1);
        this.e = applicationStatisticsFragment;
        this.i = value;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.a1;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment = this.e;
        int value2 = this.i;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a item2 = new com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a(applicationStatisticsFragment, value2);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
