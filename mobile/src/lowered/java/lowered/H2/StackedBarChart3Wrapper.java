package lowered.H2;

/** StackedBarChart3Wrapper.kt (H2.g) */
public final class StackedBarChart3Wrapper {
    /** Landroid/content/Context; */
    public Object context;
    public int barsTopMargin;
    public int minBarWidthPx;
    public int zeroBarWidthPx;
    /** Landroid/view/ViewGroup; */
    public Object barsContainer;
    /** Landroid/view/View; */
    public Object startBar;
    /** Landroid/view/View; */
    public Object middleBar;
    /** Landroid/view/View; */
    public Object endBar;
    /** Landroid/view/View; */
    public Object dividerStartMiddle;
    /** Landroid/view/View; */
    public Object dividerMiddleEnd;
    /** Ljava/util/List; */
    public Object lastValues;

    /** <init>(Landroid/content/Context;IIIIIIIIILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object context, int barsTopMargin, int minBarWidth, int zeroBarWidth, int startValue, int startColor, int middleValue, int middleColor, int endValue, int endColor, Object findViewById) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "findViewById";
                    api.kotlin.jvm.internal.Intrinsics.g(findViewById, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.H2.StackedBarChart3Wrapper) self).context = context;
                    ((api.H2.StackedBarChart3Wrapper) self).barsTopMargin = barsTopMargin;
                    oA2 = ((api.android.content.Context) context).getResources();
                    barsTopMargin = ((api.android.content.res.Resources) oA2).getDimensionPixelSize(minBarWidth);
                    ((api.H2.StackedBarChart3Wrapper) self).minBarWidthPx = barsTopMargin;
                    context = ((api.android.content.Context) context).getResources();
                    iA1 = ((api.android.content.res.Resources) context).getDimensionPixelSize(zeroBarWidth);
                    ((api.H2.StackedBarChart3Wrapper) self).zeroBarWidthPx = iA1;
                    context = api.f7.q.m();
                    ((api.H2.StackedBarChart3Wrapper) self).lastValues = context;
                    ((api.H2.StackedBarChart3Wrapper) self).f(findViewById, startColor);
                    ((api.H2.StackedBarChart3Wrapper) self).e(findViewById, middleColor);
                    ((api.H2.StackedBarChart3Wrapper) self).d(findViewById, endColor);
                    ((api.H2.StackedBarChart3Wrapper) self).c(findViewById);
                    iA1 = api.e.f.q1;
                    context = api.java.lang.Integer.valueOf(iA1);
                    context = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(context);
                    barsTopMargin = (context instanceof api.android.view.ViewGroup ? 1 : 0);
                    minBarWidth = 0;
                    oA3 = null;
                    if (barsTopMargin == 0) { block = 2; continue; }
                case 1:
                    context = bridge.Runtime.cast(context, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    context = oA3;
                case 3:
                    if (context == null) { block = 5; continue; }
                case 4:
                    oA2 = api.H2.f.$allocate();
                    ((api.H2.f) oA2).$init(self);
                    ((api.android.view.View) context).addOnLayoutChangeListener(oA2);
                    oA3 = context;
                case 5:
                    ((api.H2.StackedBarChart3Wrapper) self).barsContainer = oA3;
                    ((api.H2.StackedBarChart3Wrapper) self).i(startValue, middleValue, endValue);
                    return;
            }
        }
    }

    /** a(LH2/g;Landroid/view/View;IIIIIIII)V */
    public static void a(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        api.H2.StackedBarChart3Wrapper.g(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
        return;
    }

    /** g(LH2/g;Landroid/view/View;IIIIIIII)V */
    public static void g(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.H2.StackedBarChart3Wrapper) arg1).b();
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H2.StackedBarChart3Wrapper) self).barsContainer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.H2.StackedBarChart3Wrapper) self).startBar;
                    o2 = ((api.H2.StackedBarChart3Wrapper) self).middleBar;
                    o3 = ((api.H2.StackedBarChart3Wrapper) self).endBar;
                    o1 = new api.android.view.View[] {(api.android.view.View) o1, (api.android.view.View) o2, (api.android.view.View) o3};
                    o1 = api.f7.q.r(o1);
                    i2 = ((api.java.util.List) o1).size();
                    o3 = ((api.H2.StackedBarChart3Wrapper) self).lastValues;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.H2.StackedBarChart3Wrapper) self).dividerStartMiddle;
                    o3 = ((api.H2.StackedBarChart3Wrapper) self).dividerMiddleEnd;
                    o2 = new api.android.view.View[] {(api.android.view.View) o2, (api.android.view.View) o3};
                    o2 = api.f7.q.r(o2);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 5:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.android.view.View.class);
                    o5 = ((api.android.view.View) o5).getLayoutParams();
                    if (o5 == null) { block = 8; continue; }
                case 7:
                    i5 = ((api.android.view.ViewGroup$LayoutParams) o5).width;
                    block = 9; continue;
                case 8:
                    i5 = i3;
                case 9:
                    i4 = i4 + i5;
                    block = 5; continue;
                case 10:
                    i2 = ((api.android.view.View) o0).getWidth();
                    i3 = ((api.android.view.View) o0).getPaddingLeft();
                    i2 = i2 - i3;
                    i0 = ((api.android.view.View) o0).getPaddingRight();
                    i2 = i2 - i0;
                    i2 = i2 - i4;
                    if (i2 > 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    o0 = api.H2.StackedBarWidthCalculator.a;
                    o3 = ((api.H2.StackedBarChart3Wrapper) self).lastValues;
                    i2 = api.H2.Pixels.b(i2);
                    i4 = ((api.H2.StackedBarChart3Wrapper) self).minBarWidthPx;
                    i4 = api.H2.Pixels.b(i4);
                    i5 = ((api.H2.StackedBarChart3Wrapper) self).zeroBarWidthPx;
                    i5 = api.H2.Pixels.b(i5);
                    o0 = ((api.H2.StackedBarWidthCalculator) o0).a(o3, i2, i4, i5);
                    o0 = api.f7.q.h1(o1, o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    o1 = ((api.e7.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.H2.Pixels.class);
                    i1 = ((api.H2.Pixels) o1).f();
                    ((api.H2.StackedBarChart3Wrapper) self).h(o2, i1);
                    block = 13; continue;
                case 15:
                    return;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object findViewById) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.e.f.Z2;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
        o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
        ((api.H2.StackedBarChart3Wrapper) self).dividerStartMiddle = o0;
        i0 = api.e.f.Y2;
        o0 = api.java.lang.Integer.valueOf(i0);
        findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
        findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
        ((api.H2.StackedBarChart3Wrapper) self).dividerMiddleEnd = findViewById;
        return;
    }

    /** d(Lkotlin/jvm/functions/Function1;I)V */
    public static void d(Object self, Object findViewById, int color) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.s3;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
                    o0 = ((api.H2.StackedBarChart3Wrapper) self).context;
                    i1 = api.e.e.a;
                    o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (color == 0) { block = 4; continue; }
                case 2:
                    o1 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_ATOP;
                    ((api.android.graphics.PorterDuffColorFilter) o1).$init(color, o2);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.android.view.View) findViewById).setBackground(o0);
                    i2 = ((api.H2.StackedBarChart3Wrapper) self).barsTopMargin;
                    i9 = 253;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = findViewById;
                    api.W4.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    ((api.H2.StackedBarChart3Wrapper) self).endBar = findViewById;
                    return;
            }
        }
    }

    /** e(Lkotlin/jvm/functions/Function1;I)V */
    public static void e(Object self, Object findViewById, int color) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.F6;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
                    o0 = ((api.H2.StackedBarChart3Wrapper) self).context;
                    i1 = api.e.e.b;
                    o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (color == 0) { block = 4; continue; }
                case 2:
                    o1 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_ATOP;
                    ((api.android.graphics.PorterDuffColorFilter) o1).$init(color, o2);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.android.view.View) findViewById).setBackground(o0);
                    i2 = ((api.H2.StackedBarChart3Wrapper) self).barsTopMargin;
                    i9 = 253;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = findViewById;
                    api.W4.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    ((api.H2.StackedBarChart3Wrapper) self).middleBar = findViewById;
                    return;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;I)V */
    public static void f(Object self, Object findViewById, int color) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.U8;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
                    o0 = ((api.H2.StackedBarChart3Wrapper) self).context;
                    i1 = api.e.e.c;
                    o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (color == 0) { block = 4; continue; }
                case 2:
                    o1 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_ATOP;
                    ((api.android.graphics.PorterDuffColorFilter) o1).$init(color, o2);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.android.view.View) findViewById).setBackground(o0);
                    i2 = ((api.H2.StackedBarChart3Wrapper) self).barsTopMargin;
                    i9 = 253;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = findViewById;
                    api.W4.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    ((api.H2.StackedBarChart3Wrapper) self).startBar = findViewById;
                    return;
            }
        }
    }

    /** h(Landroid/view/View;I)V */
    public static void h(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = (o0 instanceof api.android.widget.LinearLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout$LayoutParams.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.widget.LinearLayout$LayoutParams) o0).width = arg2;
                    arg2 = 0;
                    oA2 = null;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).weight = Float.intBitsToFloat(arg2);
                    ((api.android.view.View) arg1).setLayoutParams(o0);
                case 5:
                    return;
            }
        }
    }

    /** i(III)V */
    public static void i(Object self, int start, int middle, int end) throws Throwable {
        Object o0 = null;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        l1 = (long) start;
        l3 = (long) middle;
        l5 = (long) end;
        o0 = self;
        ((api.H2.StackedBarChart3Wrapper) o0).j(l1, l3, l5);
        return;
    }

    /** j(JJJ)V */
    public static void j(Object self, long start, long middle, long end) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        oA1 = api.java.lang.Long.valueOf(start);
        oA2 = api.java.lang.Long.valueOf(middle);
        oA3 = api.java.lang.Long.valueOf(end);
        oA1 = new api.java.lang.Long[] {(api.java.lang.Long) oA1, (api.java.lang.Long) oA2, (api.java.lang.Long) oA3};
        oA1 = api.f7.q.p(oA1);
        ((api.H2.StackedBarChart3Wrapper) self).lastValues = oA1;
        ((api.H2.StackedBarChart3Wrapper) self).b();
        return;
    }
}
