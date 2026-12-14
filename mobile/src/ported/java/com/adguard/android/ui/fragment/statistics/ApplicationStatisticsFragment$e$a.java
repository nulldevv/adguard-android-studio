package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$e$a extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d e;

    public ApplicationStatisticsFragment$e$a(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d item) {
        super(3);
        this.e = item;
    }

    public final void a(N4.e0$a item, android.view.View view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView = (com.adguard.mobile.multikit.common.ui.view.chart.ChartView) view;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d item3 = this.e;
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e$a$a item4 = new com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e$a$a(item3, view);
        w4.c.b(chartView, (android.view.ViewGroup) null, (kotlin.jvm.functions.Function1) item4, 2, (Object) null);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        android.view.View view = (android.view.View) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, view, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
