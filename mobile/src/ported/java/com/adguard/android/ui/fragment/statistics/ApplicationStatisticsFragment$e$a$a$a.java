package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$e$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d i;

    public ApplicationStatisticsFragment$e$a$a$a(android.view.View view, com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d item) {
        super(1);
        this.e = view;
        this.i = item;
    }

    public final void a(w4.a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$data");
        android.view.View view = this.e;
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView = (com.adguard.mobile.multikit.common.ui.view.chart.ChartView) view;
        android.content.Context context = ((android.view.View) chartView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d item2 = this.i;
        int value = item2.a();
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
    }

    public Object invoke(Object object) {
        w4.a item = (w4.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
