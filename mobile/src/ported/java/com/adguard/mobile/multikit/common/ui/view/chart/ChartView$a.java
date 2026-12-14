package com.adguard.mobile.multikit.common.ui.view.chart;

/** ChartView.kt */
public final class ChartView$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.chart.ChartView e;

    public ChartView$a(com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView) {
        super(1);
        this.e = chartView;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView = this.e;
        int value = i3.j.C;
        int value2 = typedArray.getInt(value, 0);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView.e(chartView, value2);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView2 = this.e;
        int value3 = i3.j.D;
        int value4 = typedArray.getInt(value3, 0);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView.c(chartView2, value4);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView3 = this.e;
        int value5 = i3.j.F;
        android.content.Context context = ((android.view.View) chartView3).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value6 = com.adguard.mobile.multikit.common.ui.extension.o.a(typedArray, value5, context, 0);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView.b(chartView3, value6);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView4 = this.e;
        int value7 = i3.j.G;
        float value8 = typedArray.getDimension(value7, 0.0f);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView.d(chartView4, value8);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView5 = this.e;
        int value9 = i3.j.E;
        float value10 = typedArray.getDimension(value9, 0.0f);
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView.a(chartView5, value10);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        e7.E item = e7.E.a;
        return item;
    }
}
