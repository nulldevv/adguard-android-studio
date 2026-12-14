package w4;

/** ChartPackager.kt */
public final class c {
    private c() {}

    public static final void a(com.adguard.mobile.multikit.common.ui.view.chart.ChartView view, android.view.ViewGroup viewGroup, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) block, "block");
        w4.b item = new w4.b(view);
        block.invoke((Object) item);
        item.d();
        e7.E item2 = e7.E.a;
        ((android.view.View) view).requestLayout();
        if (viewGroup == null) {
            return;
        }
        w4.c$a item3 = new w4.c$a(viewGroup);
        w4.c$b item4 = new w4.c$b(viewGroup);
        n5.a item5 = new n5.a(view, (t7.a) item3, (t7.a) item4);
        ((android.view.View) viewGroup).setOnTouchListener((android.view.View.OnTouchListener) item5);
    }

    public static void b(com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView, android.view.ViewGroup viewGroup, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            w4.c.a(chartView, viewGroup, function1);
            return;
        }
        w4.c.a(chartView, (android.view.ViewGroup) null, function1);
    }
}
