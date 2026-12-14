package w4;

/** ChartPackager.kt */
public final class b {
    public final com.adguard.mobile.multikit.common.ui.view.chart.ChartView a;
    public final android.content.Context b;
    public x4.d c;
    public w4.d d;
    public w4.f e;
    public w4.e f;

    public b(com.adguard.mobile.multikit.common.ui.view.chart.ChartView view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        this.a = view;
        android.content.Context context = ((android.view.View) view).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = i3.b.e;
        android.content.Context context2 = y3.l.a(context, value);
        android.content.Context context3 = ((android.view.View) view).getContext();
        kotlin.jvm.internal.p.f((Object) context3, "getContext(...)");
        int value2 = i3.b.Q;
        android.content.Context context4 = com.adguard.mobile.multikit.common.ui.extension.e.e(context2, context3, value2);
        this.b = context4;
        x4.d item = new x4.d(context4);
        this.c = item;
        w4.f item2 = new w4.f(context4);
        this.e = item2;
        w4.e item3 = new w4.e(context4);
        this.f = item3;
    }

    public final void a(java.util.Collection points, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) points, "points");
        kotlin.jvm.internal.p.g((Object) block, "block");
        android.content.Context context = this.b;
        w4.d item = new w4.d(points, context);
        block.invoke((Object) item);
        this.d = item;
    }

    public final void b(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        android.content.Context context = this.b;
        x4.d item = new x4.d(context);
        block.invoke((Object) item);
        this.c = item;
    }

    public final void c(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        w4.e item = this.f;
        block.invoke((Object) item);
    }

    public final void d() {
        com.adguard.mobile.multikit.common.ui.view.chart.ChartView chartView = this.a;
        w4.d item = this.d;
        if (item == null) {
            chartView.setAdapter((m5.d) null);
            return;
        }
        android.content.Context context = this.b;
        java.util.Collection collection = ((w4.a) item).c();
        float value = item.k();
        int value2 = item.h();
        boolean flag = item.i();
        float value3 = item.j();
        w4.f item2 = this.e;
        float value4 = item2.e();
        w4.f item3 = this.e;
        float value5 = item3.d();
        x4.d item4 = this.c;
        x4.b item5 = item4.b();
        int value6 = item5.e();
        x4.d item6 = this.c;
        x4.b item7 = item6.b();
        float value7 = item7.g();
        x4.d item8 = this.c;
        x4.b item9 = item8.b();
        float value8 = item9.f();
        x4.d item10 = this.c;
        x4.c item11 = item10.c();
        float value9 = item11.j();
        x4.d item12 = this.c;
        x4.c item13 = item12.c();
        float value10 = item13.i();
        x4.d item14 = this.c;
        x4.c item15 = item14.c();
        android.graphics.Typeface typeface = item15.k();
        x4.d item16 = this.c;
        x4.c item17 = item16.c();
        int value11 = item17.h();
        x4.d item18 = this.c;
        x4.c item19 = item18.c();
        kotlin.jvm.functions.Function1 function1 = ((x4.g) item19).e();
        x4.d item20 = this.c;
        x4.a item21 = item20.a();
        int value12 = item21.d();
        x4.d item22 = this.c;
        x4.a item23 = item22.a();
        float value13 = item23.e();
        w4.e item24 = this.f;
        String text = item24.l();
        w4.e item25 = this.f;
        String text2 = item25.k();
        w4.e item26 = this.f;
        int value14 = item26.m();
        w4.e item27 = this.f;
        float value15 = item27.p();
        w4.e item28 = this.f;
        float value16 = item28.n();
        w4.e item29 = this.f;
        float value17 = item29.o();
        w4.e item30 = this.f;
        android.graphics.Typeface typeface2 = item30.q();
        m5.d item31 = new m5.d(context, collection, value, value2, flag, value3, value4, value5, value6, value7, value9, value10, typeface, value11, value12, value13, value8, function1, text, text2, value14, value15, value16, value17, typeface2);
        chartView.setAdapter(item31);
    }
}
