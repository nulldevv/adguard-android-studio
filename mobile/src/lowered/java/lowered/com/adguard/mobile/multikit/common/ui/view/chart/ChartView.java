package lowered.com.adguard.mobile.multikit.common.ui.view.chart;

/** com.adguard.mobile.multikit.common.ui.view.chart.ChartView */
public final class ChartView {
    /** Lm5/d; */
    public Object e;
    /** Landroid/graphics/Bitmap; */
    public Object i;
    public int j;
    public int k;
    public int l;
    public float m;
    public float n;
    /** Landroid/graphics/Paint; */
    public Object o;
    /** Landroid/graphics/Rect; */
    public Object p;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.android.view.View) self).$init(arg1, arg2, arg3, arg4);
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).i(arg2, arg3, arg4);
        arg1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) arg1).$init();
        iA2 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).l;
        ((api.android.graphics.Paint) arg1).setColor(iA2);
        arg2 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) arg1).setStyle(arg2);
        iA2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).m);
        ((api.android.graphics.Paint) arg1).setStrokeWidth(Float.intBitsToFloat(iA2));
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).o = arg1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).p = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.i3.b.d;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;F)V */
    public static void a(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) arg1).n = Float.intBitsToFloat(bits1);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) arg1).l = arg2;
        return;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V */
    public static void c(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) arg1).k = arg2;
        return;
    }

    /** d(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;F)V */
    public static void d(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) arg1).m = Float.intBitsToFloat(bits1);
        return;
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V */
    public static void e(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) arg1).j = arg2;
        return;
    }

    /** f(Ljava/util/List;Landroid/graphics/Rect;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).k;
                    i1 = 1;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = i0 - i1;
                    i2 = ((api.android.graphics.Rect) arg2).height();
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).k;
                    i2 = i2 / i3;
                    if (i1 > i0) { block = 5; continue; }
                case 3:
                    o3 = api.m5.f.$allocate();
                    o4 = api.m5.e.$allocate();
                    i5 = ((api.android.graphics.Rect) arg2).left;
                    i6 = ((api.android.graphics.Rect) arg2).top;
                    i7 = i2 * i1;
                    i6 = i6 + i7;
                    ((api.m5.e) o4).$init(i5, i6);
                    o5 = api.m5.e.$allocate();
                    i6 = ((api.android.graphics.Rect) arg2).right;
                    i8 = ((api.android.graphics.Rect) arg2).top;
                    i8 = i8 + i7;
                    ((api.m5.e) o5).$init(i6, i8);
                    ((api.m5.f) o3).$init(o4, o5);
                    ((api.java.util.List) arg1).add(o3);
                    if (i1 == i0) { block = 5; continue; }
                case 4:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** g(Ljava/util/List;Landroid/graphics/Rect;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).j;
                    i1 = 1;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).j;
                    i3 = i2 % 2;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i2 = i2 / 2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 5; continue;
                case 4:
                    i2 = i2 / 2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.ArrayList) o0).add(o2);
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).j;
                    i2 = i2 / 2;
                    i2 = i2 + i1;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.ArrayList) o0).add(o2);
                case 5:
                    i2 = ((api.android.graphics.Rect) arg2).width();
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).j;
                    i2 = i2 / i3;
                    i3 = i3 - i1;
                    if (i1 > i3) { block = 11; continue; }
                case 6:
                    o4 = api.java.lang.Integer.valueOf(i1);
                    i4 = ((api.java.util.ArrayList) o0).contains(o4);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = 0;
                    o4 = null;
                    block = 9; continue;
                case 8:
                    i4 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).n);
                case 9:
                    o5 = api.m5.f.$allocate();
                    o6 = api.m5.e.$allocate();
                    i7 = i2 * i1;
                    i8 = ((api.android.graphics.Rect) arg2).top;
                    i8 = Float.floatToRawIntBits((float) i8);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i4));
                    ((api.m5.e) o6).$init(i7, Float.intBitsToFloat(i8));
                    o8 = api.m5.e.$allocate();
                    i9 = ((api.android.graphics.Rect) arg2).bottom;
                    i9 = Float.floatToRawIntBits((float) i9);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i4));
                    ((api.m5.e) o8).$init(i7, Float.intBitsToFloat(i9));
                    ((api.m5.f) o5).$init(o6, o8);
                    ((api.java.util.List) arg1).add(o5);
                    if (i1 == i3) { block = 11; continue; }
                case 10:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 11:
                    return;
            }
        }
    }

    /** getAdapter()Lm5/d; */
    public static Object getAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).e;
        return o0;
    }

    /** h(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).i;
                    o1 = "cachedGridBitmap";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.p.x(o1);
                    o0 = o3;
                case 3:
                    ((api.android.graphics.Canvas) arg1).drawBitmap(o0, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    return;
                case 4:
                    i0 = ((api.android.graphics.Canvas) arg1).getWidth();
                    i4 = ((api.android.graphics.Canvas) arg1).getHeight();
                    o5 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o0 = api.android.graphics.Bitmap.createBitmap(i0, i4, o5);
                    o4 = "createBitmap(...)";
                    api.kotlin.jvm.internal.p.f(o0, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).i = o0;
                    o0 = api.android.graphics.Canvas.$allocate();
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).i;
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.p.x(o1);
                    o4 = o3;
                case 6:
                    ((api.android.graphics.Canvas) o0).$init(o4);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).g(o4, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).f(o4, arg2);
                    arg2 = ((api.java.lang.Iterable) o4).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) arg2).next();
                    o4 = bridge.Runtime.cast(o4, api.m5.f.class);
                    o5 = ((api.m5.f) o4).b();
                    o5 = ((api.m5.a) o5).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o5).floatValue());
                    o5 = ((api.m5.f) o4).b();
                    o5 = ((api.m5.a) o5).b();
                    i7 = Float.floatToRawIntBits(((api.java.lang.Number) o5).floatValue());
                    o5 = ((api.m5.f) o4).a();
                    o5 = ((api.m5.a) o5).a();
                    i8 = Float.floatToRawIntBits(((api.java.lang.Number) o5).floatValue());
                    o4 = ((api.m5.f) o4).a();
                    o4 = ((api.m5.a) o4).b();
                    i9 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    o10 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).o;
                    o5 = o0;
                    ((api.android.graphics.Canvas) o5).drawLine(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), o10);
                    block = 7; continue;
                case 9:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).i;
                    if (arg2 != null) { block = 11; continue; }
                case 10:
                    api.kotlin.jvm.internal.p.x(o1);
                    arg2 = o3;
                case 11:
                    ((api.android.graphics.Canvas) arg1).drawBitmap(arg2, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    return;
            }
        }
    }

    /** i(Landroid/util/AttributeSet;II)V */
    public static void i(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o2 = api.i3.j.B;
        o1 = "ChartView";
        api.kotlin.jvm.internal.p.f(o2, o1);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView$a) o5).$init(self);
        o1 = arg1;
        i3 = arg2;
        i4 = arg3;
        api.y3.j.d(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i0 = ((api.android.view.View) self).getVisibility();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.android.graphics.Canvas) arg1).getWidth();
                    if (i0 <= 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.android.graphics.Canvas) arg1).getHeight();
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).p;
                    ((api.android.view.View) self).getDrawingRect(o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).p;
                    ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).h(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).e;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).p;
                    iA1 = ((api.m5.d) o0).d(arg1, o1);
                    i0 = 1;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                case 7:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i1 = -2147483648;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    block = 4; continue;
                case 3:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).j;
                    arg2 = arg1 / arg2;
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).k;
                    arg2 = arg2 * i0;
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.view.View) self).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = ((api.m5.d) o0).j(arg1, Float.intBitsToFloat(i1));
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) self).invalidate();
                    return i1;
                case 3:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** setAdapter(Lm5/d;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) self).e = arg1;
        return;
    }
}
