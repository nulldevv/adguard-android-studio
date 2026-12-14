package lowered.com.adguard.android.ui.view;

/** com.adguard.android.ui.view.BrowserWebView */
public final class BrowserWebView {
    /** Lcom/adguard/android/ui/view/BrowserWebView$a; */
    public static Object A;
    /** LC3/a; */
    public static Object B;
    public static String C;
    public boolean e;
    /** Lv2/d; */
    public Object i;
    /** Lv2/n; */
    public Object j;
    /** Landroidx/core/view/NestedScrollingChildHelper; */
    public Object k;
    /** Landroid/widget/OverScroller; */
    public Object l;
    /** Landroid/widget/EdgeEffect; */
    public Object m;
    /** Landroid/widget/EdgeEffect; */
    public Object n;
    /** Ljava/util/HashSet; */
    public Object o;
    public int p;
    public boolean q;
    /** Landroid/view/VelocityTracker; */
    public Object r;
    public int s;
    public int t;
    public int u;
    public int v;
    /** [I */
    public int[] w;
    /** [I */
    public int[] x;
    public int y;
    public int z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.view.BrowserWebView$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.view.BrowserWebView$a) o0).$init(o1);
        api.com.adguard.android.ui.view.BrowserWebView.A = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.com.adguard.android.ui.view.BrowserWebView.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.com.adguard.android.ui.view.BrowserWebView.B = o0;
        o0 = "(function() {\n    var hasOnbeforeunload = typeof window.onbeforeunload === \'function\';\n    var hasEventListeners = false;\n    if (window.getEventListeners) {\n        var listeners = window.getEventListeners(window);\n        hasEventListeners = listeners && listeners.beforeunload && listeners.beforeunload.length > 0;\n    }\n    return hasOnbeforeunload || hasEventListeners;\n})();";
        api.com.adguard.android.ui.view.BrowserWebView.C = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.android.webkit.WebView) self).$init(arg1, arg2);
        o0 = api.v2.d.$allocate();
        ((api.v2.d) o0).$init();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).i = o0;
        o1 = api.v2.n.$allocate();
        ((api.v2.n) o1).$init();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).j = o1;
        o2 = api.androidx.core.view.NestedScrollingChildHelper.$allocate();
        ((api.androidx.core.view.NestedScrollingChildHelper) o2).$init(self);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).k = o2;
        o2 = api.android.widget.OverScroller.$allocate();
        ((api.android.widget.OverScroller) o2).$init(arg1);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).l = o2;
        o2 = api.androidx.core.widget.EdgeEffectCompat.create(arg1, arg2);
        o3 = "create(...)";
        api.kotlin.jvm.internal.p.f(o2, o3);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).m = o2;
        arg2 = api.androidx.core.widget.EdgeEffectCompat.create(arg1, arg2);
        api.kotlin.jvm.internal.p.f(arg2, o3);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).n = arg2;
        arg2 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg2).$init();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).o = arg2;
        arg2 = api.android.view.VelocityTracker.obtain();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).r = arg2;
        iA2 = -1;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).v = iA2;
        iA2 = 2;
        o2 = new int[iA2];
        ((api.com.adguard.android.ui.view.BrowserWebView) self).w = o2;
        o2 = new int[iA2];
        ((api.com.adguard.android.ui.view.BrowserWebView) self).x = o2;
        i2 = 1;
        ((api.v2.d) o0).d(i2);
        ((api.v2.n) o1).e(i2);
        ((api.android.view.View) self).setOverScrollMode(iA2);
        ((api.android.view.View) self).setFocusable(i2);
        iA2 = 0x40000;
        ((api.android.view.ViewGroup) self).setDescendantFocusability(iA2);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).setNestedScrollingEnabled(i2);
        iA2 = 0;
        arg2 = null;
        ((api.android.view.View) self).setWillNotDraw(iA2);
        api.android.webkit.WebView.setWebContentsDebuggingEnabled(i2);
        arg1 = api.android.view.ViewConfiguration.get(arg1);
        iA2 = ((api.android.view.ViewConfiguration) arg1).getScaledTouchSlop();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).s = iA2;
        iA2 = ((api.android.view.ViewConfiguration) arg1).getScaledMinimumFlingVelocity();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).t = iA2;
        iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledMaximumFlingVelocity();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).u = iA1;
        return;
    }

    /** a(Lt7/a;Lt7/a;Ljava/lang/String;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.view.BrowserWebView.h(arg1, arg2, arg3);
        return;
    }

    /** b(Lv2/c$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, long arg6) throws Throwable {
        api.com.adguard.android.ui.view.BrowserWebView.f(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** f(Lv2/c$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, long arg6) throws Throwable {
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "$bundle";
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    if (arg5 == null) { block = 6; continue; }
                case 1:
                    iA2 = api.N8.o.y(arg5);
                    iA5 = 1;
                    iA2 = iA2 ^ iA5;
                    if (iA2 != iA5) { block = 6; continue; }
                case 2:
                    if (arg4 == null) { block = 6; continue; }
                case 3:
                    iA2 = api.N8.o.y(arg4);
                    iA2 = iA2 ^ iA5;
                    if (iA2 != iA5) { block = 6; continue; }
                case 4:
                    arg1 = ((api.v2.c$c) arg1).a();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg3 = api.v2.p$a.$allocate();
                    api.kotlin.jvm.internal.p.d(arg2);
                    api.kotlin.jvm.internal.p.d(arg4);
                    api.kotlin.jvm.internal.p.d(arg5);
                    ((api.v2.p$a) arg3).$init(arg2, arg4, arg5);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                case 6:
                    return;
            }
        }
    }

    /** getScrollRange()I */
    public static int getScrollRange(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) self).computeVerticalScrollRange();
        return i0;
    }

    /** h(Lt7/a;Lt7/a;Ljava/lang/String;)V */
    public static void h(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$action";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$fallback";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "true";
                    iA2 = api.kotlin.jvm.internal.p.b(arg3, o0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.t7.a) arg1).invoke();
                    block = 3; continue;
                case 2:
                    ((api.t7.a) arg2).invoke();
                case 3:
                    return;
            }
        }
    }

    /** k(I)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o6 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).l;
        i1 = ((api.android.view.View) self).getScrollX();
        i2 = ((api.android.view.View) self).getScrollY();
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i3 = 0;
        o3 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = -2147483648;
        i8 = 0x7fffffff;
        i4 = arg1;
        ((api.android.widget.OverScroller) o0).fling(i1, i2, i3, i4, i5, i6, i7, i8, i9, i10);
        arg1 = 1;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).u(arg1);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).l;
        ((api.android.widget.OverScroller) o0).abortAnimation();
        i0 = 1;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).stopNestedScroll(i0);
        return;
    }

    /** computeScroll()V */
    public static void computeScroll(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.webkit.WebView) self).$parent$computeScroll();
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).l;
                    i0 = ((api.android.widget.OverScroller) o0).isFinished();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).l;
                    ((api.android.widget.OverScroller) o0).computeScrollOffset();
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).l;
                    i0 = ((api.android.widget.OverScroller) o0).getCurrY();
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).z;
                    i6 = i0 - i1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).z = i0;
                    o3 = ((api.com.adguard.android.ui.view.BrowserWebView) self).x;
                    i9 = 1;
                    i10 = 0;
                    o10 = null;
                    ((int[]) o3)[i9] = i10;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    i1 = 0;
                    o1 = null;
                    o0 = self;
                    i2 = i6;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).x;
                    i0 = ((int[]) o0)[i9];
                    i11 = i6 - i0;
                    i12 = ((api.com.adguard.android.ui.view.BrowserWebView) self).getScrollRange();
                    if (i11 == 0) { block = 6; continue; }
                case 5:
                    i13 = ((api.android.view.View) self).getScrollY();
                    i3 = ((api.android.view.View) self).getScrollX();
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i1 = 0;
                    o1 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    i2 = i11;
                    i4 = i13;
                    i6 = i12;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o0).q(i1, i2, i3, i4, i5, i6, i7, i8);
                    i0 = ((api.android.view.View) self).getScrollY();
                    i2 = i0 - i13;
                    i11 = i11 - i2;
                    o7 = ((api.com.adguard.android.ui.view.BrowserWebView) self).x;
                    ((int[]) o7)[i9] = i10;
                    o5 = ((api.com.adguard.android.ui.view.BrowserWebView) self).w;
                    i6 = 1;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i4 = i11;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).x;
                    i0 = ((int[]) o0)[i9];
                    i11 = i11 - i0;
                case 6:
                    if (i11 == 0) { block = 16; continue; }
                case 7:
                    i0 = ((api.android.view.View) self).getOverScrollMode();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    if (i0 != i9) { block = 15; continue; }
                case 9:
                    if (i12 <= 0) { block = 15; continue; }
                case 10:
                    if (i11 >= 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).l;
                    i1 = Float.floatToRawIntBits(((api.android.widget.OverScroller) o1).getCurrVelocity());
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(i1);
                    block = 15; continue;
                case 13:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).l;
                    i1 = Float.floatToRawIntBits(((api.android.widget.OverScroller) o1).getCurrVelocity());
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(i1);
                case 15:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).c();
                case 16:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).l;
                    i0 = ((api.android.widget.OverScroller) o0).isFinished();
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    block = 19; continue;
                case 18:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).stopNestedScroll(i9);
                case 19:
                    return;
            }
        }
    }

    /** d(Lcom/adguard/android/ui/view/BrowserWebView$b;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).o;
        ((api.java.util.HashSet) o0).add(arg1);
        return;
    }

    /** dispatchNestedFling(FFZ)Z */
    public static int dispatchNestedFling(Object self, float arg1, float arg2, int arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        bits1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedFling(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg3);
        return bits1;
    }

    /** dispatchNestedPreFling(FF)Z */
    public static int dispatchNestedPreFling(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        bits1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreFling(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return bits1;
    }

    /** dispatchNestedPreScroll(II[I[I)Z */
    public static int dispatchNestedPreScroll(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        arg1 = ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return arg1;
    }

    /** dispatchNestedPreScroll(II[I[II)Z */
    public static int dispatchNestedPreScroll$2(Object self, int arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        i1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        i5 = arg5;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return arg1;
    }

    /** dispatchNestedScroll(IIII[II[I)V */
    public static void dispatchNestedScroll(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        o0 = "consumed";
        o8 = arg7;
        api.kotlin.jvm.internal.p.g(o8, o0);
        o0 = self;
        o1 = ((api.com.adguard.android.ui.view.BrowserWebView) o0).k;
        i2 = arg1;
        i3 = arg2;
        i4 = arg3;
        i5 = arg4;
        o6 = arg5;
        i7 = arg6;
        ((api.androidx.core.view.NestedScrollingChildHelper) o1).dispatchNestedScroll(i2, i3, i4, i5, o6, i7, o8);
        return;
    }

    /** dispatchNestedScroll(IIII[I)Z */
    public static int dispatchNestedScroll$2(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5);
        return arg1;
    }

    /** dispatchNestedScroll(IIII[II)Z */
    public static int dispatchNestedScroll$3(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        i6 = arg6;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6);
        return arg1;
    }

    /** dispatchProvideStructure(Landroid/view/ViewStructure;)V */
    public static void dispatchProvideStructure(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i0 = ((api.k3.a) o0).d();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        ((api.android.view.View) self).$parent$dispatchProvideStructure(arg1);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.com.adguard.android.ui.view.BrowserWebView.B;
                    o1 = "Caught error on Android 9 in dispatchProvideStructure";
                    ((api.C3.a) o0).error(o1, arg1);
                    block = 5; continue;
                case 4:
                    ((api.android.view.View) self).$parent$dispatchProvideStructure(arg1);
                case 5:
                    return;
            }
        }
    }

    /** e(Lv2/c$c;Z)V */
    public static void e(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bundle";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.c$c) arg1).b();
                    o1 = ((api.s1.a) o1).a();
                    i1 = ((api.s1.b) o1).c();
                    ((api.android.webkit.WebSettings) o0).setJavaScriptEnabled(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.c$c) arg1).b();
                    o1 = ((api.s1.a) o1).a();
                    i1 = ((api.s1.b) o1).a();
                    ((api.android.webkit.WebSettings) o0).setDomStorageEnabled(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.c$c) arg1).b();
                    o1 = ((api.s1.a) o1).a();
                    i1 = ((api.s1.b) o1).e();
                    ((api.android.webkit.WebSettings) o0).setMediaPlaybackRequiresUserGesture(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.c$c) arg1).b();
                    o1 = ((api.s1.a) o1).a();
                    i1 = ((api.s1.b) o1).d();
                    ((api.android.webkit.WebSettings) o0).setLoadWithOverviewMode(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.c$c) arg1).b();
                    o1 = ((api.s1.a) o1).a();
                    i1 = ((api.s1.b) o1).b();
                    ((api.android.webkit.WebSettings) o0).setJavaScriptCanOpenWindowsAutomatically(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.c$c) arg1).b();
                    o1 = ((api.s1.a) o1).a();
                    i1 = ((api.s1.b) o1).f();
                    ((api.android.webkit.WebSettings) o0).setSupportZoom(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.c$c) arg1).b();
                    o1 = ((api.s1.a) o1).a();
                    i1 = ((api.s1.b) o1).f();
                    ((api.android.webkit.WebSettings) o0).setBuiltInZoomControls(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    i1 = 0;
                    o1 = null;
                    ((api.android.webkit.WebSettings) o0).setDisplayZoomControls(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.android.webkit.WebSettings) o1).getUserAgentString();
                    o2 = "getUserAgentString(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).r(o1);
                    ((api.android.webkit.WebSettings) o0).setUserAgentString(o1);
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).l(arg2);
                    oA2 = ((api.v2.c$c) arg1).e();
                    ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) oA2).prepareWebView(self);
                    ((api.android.webkit.WebView) self).setWebViewClient(oA2);
                    oA2 = ((api.v2.c$c) arg1).d();
                    ((api.android.webkit.WebView) self).setWebChromeClient(oA2);
                    oA2 = api.F2.d.$allocate();
                    ((api.F2.d) oA2).$init(arg1);
                    ((api.android.webkit.WebView) self).setDownloadListener(oA2);
                    arg1 = api.android.webkit.CookieManager.getInstance();
                    arg2 = 1;
                    ((api.android.webkit.CookieManager) arg1).setAcceptCookie(arg2);
                    arg1 = api.android.webkit.CookieManager.getInstance();
                    ((api.android.webkit.CookieManager) arg1).setAcceptThirdPartyCookies(self, arg2);
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).e = arg2;
                    return;
            }
        }
    }

    /** g(Lt7/a;Lt7/a;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "fallback";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.com.adguard.android.ui.view.BrowserWebView.C;
        o1 = api.F2.c.$allocate();
        ((api.F2.c) o1).$init(arg1, arg2);
        ((api.android.webkit.WebView) self).evaluateJavascript(o0, o1);
        return;
    }

    /** getConfigured()Z */
    public static int getConfigured(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).e;
        return i0;
    }

    /** getNestedScrollAxes()I */
    public static int getNestedScrollAxes(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        return i0;
    }

    /** hasNestedScrollingParent()Z */
    public static int hasNestedScrollingParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).hasNestedScrollingParent(i0);
        return i0;
    }

    /** hasNestedScrollingParent(I)Z */
    public static int hasNestedScrollingParent$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).hasNestedScrollingParent(arg1);
        return arg1;
    }

    /** i(I)Z */
    public static int i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
                    arg1 = -arg1;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(arg1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(arg1);
                case 5:
                    arg1 = 1;
                case 6:
                    return arg1;
            }
        }
    }

    /** isNestedScrollingEnabled()Z */
    public static int isNestedScrollingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        i0 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).isNestedScrollingEnabled();
        return i0;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).q = i0;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).s();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).stopNestedScroll(i0);
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
        ((api.android.widget.EdgeEffect) o0).onRelease();
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
        ((api.android.widget.EdgeEffect) o0).onRelease();
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.k3.a.a;
                    arg1 = ((api.k3.a) oA1).i();
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.adguard.android.ui.view.BrowserWebView.B;
                    o0 = "API < 33, skipping dark mode configuration";
                    ((api.C3.a) oA1).debug(o0);
                    return;
                case 4:
                    try {
                        oA1 = ((api.android.webkit.WebView) self).getSettings();
                        i0 = 1;
                        api.F2.a.a(oA1, i0);
                        oA1 = api.com.adguard.android.ui.view.BrowserWebView.B;
                        o0 = "Algorithmic darkening enabled";
                        ((api.C3.a) oA1).debug(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = caughtError;
                    o0 = api.com.adguard.android.ui.view.BrowserWebView.B;
                    o1 = "Failed to configure dark mode for WebView";
                    ((api.C3.a) o0).m(o1, oA1);
                case 7:
                    return;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).r;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).r = o0;
                case 2:
                    return;
            }
        }
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).computeHorizontalScrollRange();
                    i1 = ((api.android.view.View) self).computeHorizontalScrollExtent();
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** o(Landroid/view/MotionEvent;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o10 = arg1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).m();
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i11 = 0;
                    o11 = null;
                    i12 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).y = i11;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).w;
                    ((int[]) o1)[i12] = i11;
                case 2:
                    o13 = api.android.view.MotionEvent.obtain(arg1);
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).y;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.MotionEvent) o13).offsetLocation(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    i1 = 2;
                    if (i0 == 0) { block = 59; continue; }
                case 3:
                    i3 = -1;
                    if (i0 == i12) { block = 52; continue; }
                case 4:
                    if (i0 == i1) { block = 17; continue; }
                case 5:
                    i1 = 3;
                    if (i0 == i1) { block = 13; continue; }
                case 6:
                    i1 = 5;
                    if (i0 == i1) { block = 12; continue; }
                case 7:
                    i1 = 6;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    block = 65; continue;
                case 9:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).p(arg1);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).v;
                    i0 = ((api.android.view.MotionEvent) o10).findPointerIndex(i0);
                    if (i0 != i3) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).v;
                    i0 = ((api.android.view.MotionEvent) o10).findPointerIndex(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getY(i0));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).p = i0;
                    block = 65; continue;
                case 12:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getY(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).p = i1;
                    i0 = ((api.android.view.MotionEvent) o10).getPointerId(i0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).v = i0;
                    block = 65; continue;
                case 13:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).q;
                    if (i0 == 0) { block = 16; continue; }
                case 14:
                    o14 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).l;
                    i15 = ((api.android.view.View) self).getScrollX();
                    i16 = ((api.android.view.View) self).getScrollY();
                    i19 = 0;
                    o19 = null;
                    i20 = ((api.com.adguard.android.ui.view.BrowserWebView) self).getScrollRange();
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i0 = ((api.android.widget.OverScroller) o14).springBack(i15, i16, i17, i18, i19, i20);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 16:
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).v = i3;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).j();
                    block = 65; continue;
                case 17:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).v;
                    i14 = ((api.android.view.MotionEvent) o10).findPointerIndex(i0);
                    if (i14 != i3) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getY(i14));
                    i6 = (int) Float.intBitsToFloat(i0);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).p;
                    i0 = i0 - i6;
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getX(i14));
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).t(i0, Float.intBitsToFloat(i1));
                    i0 = i0 - i1;
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).q;
                    if (i1 != 0) { block = 25; continue; }
                case 20:
                    l1 = Double.doubleToRawLongBits((double) i0);
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l1)));
                    i3 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).s;
                    l3 = Double.doubleToRawLongBits((double) i3);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3));
                    if (i1 <= 0) { block = 25; continue; }
                case 21:
                    o1 = ((api.android.view.View) self).getParent();
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    ((api.android.view.ViewParent) o1).requestDisallowInterceptTouchEvent(i12);
                case 23:
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).q = i12;
                    if (i0 <= 0) { block = 26; continue; }
                case 24:
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).s;
                    i0 = i0 - i1;
                case 25:
                    i7 = i0;
                    block = 27; continue;
                case 26:
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).s;
                    i0 = i0 + i1;
                    block = 25; continue;
                case 27:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).q;
                    if (i0 == 0) { block = 65; continue; }
                case 28:
                    o3 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).x;
                    o4 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).w;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = self;
                    i2 = i7;
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).x;
                    i0 = ((int[]) o0)[i12];
                    i7 = i7 - i0;
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).y;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).w;
                    i1 = ((int[]) o1)[i12];
                    i0 = i0 + i1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).y = i0;
                case 30:
                    i15 = i7;
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).w;
                    i0 = ((int[]) o0)[i12];
                    i6 = i6 - i0;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).p = i6;
                    i16 = ((api.android.view.View) self).getScrollY();
                    i8 = ((api.com.adguard.android.ui.view.BrowserWebView) self).getScrollRange();
                    i0 = ((api.android.view.View) self).getOverScrollMode();
                    if (i0 == 0) { block = 35; continue; }
                case 31:
                    if (i0 != i12) { block = 34; continue; }
                case 32:
                    if (i8 <= 0) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    i17 = i11;
                    block = 36; continue;
                case 35:
                    i17 = i12;
                case 36:
                    i4 = ((api.android.view.View) self).getScrollY();
                    i7 = 0;
                    o7 = null;
                    i18 = 0;
                    o18 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    i2 = i15;
                    i6 = i8;
                    i21 = i8;
                    i8 = i18;
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o0).q(i1, i2, i3, i4, i5, i6, i7, i8);
                    if (i0 == 0) { block = 39; continue; }
                case 37:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).hasNestedScrollingParent(i11);
                    if (i0 != 0) { block = 39; continue; }
                case 38:
                    i8 = i12;
                    block = 40; continue;
                case 39:
                    i8 = i11;
                case 40:
                    i0 = ((api.android.view.View) self).getScrollY();
                    i2 = i0 - i16;
                    i4 = i15 - i2;
                    o7 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).x;
                    ((int[]) o7)[i12] = i11;
                    o5 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).w;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).p;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).w;
                    i1 = ((int[]) o1)[i12];
                    i0 = i0 - i1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).p = i0;
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).y;
                    i0 = i0 + i1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).y = i0;
                    if (i17 == 0) { block = 50; continue; }
                case 41:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).x;
                    i0 = ((int[]) o0)[i12];
                    i15 = i15 - i0;
                    i0 = i16 + i15;
                    if (i0 >= 0) { block = 44; continue; }
                case 42:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).m;
                    i1 = Float.floatToRawIntBits((float) i15);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    i2 = ((api.android.view.View) self).getHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getX(i14));
                    i3 = ((api.android.view.View) self).getWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).n;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 47; continue; }
                case 43:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).n;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                    block = 47; continue;
                case 44:
                    i1 = i21;
                    if (i0 <= i1) { block = 47; continue; }
                case 45:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).n;
                    i1 = Float.floatToRawIntBits((float) i15);
                    i2 = ((api.android.view.View) self).getHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getX(i14));
                    i3 = ((api.android.view.View) self).getWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i3 = 0x3f800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).m;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 47; continue; }
                case 46:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).m;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                case 47:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).m;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 49; continue; }
                case 48:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).n;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    block = 65; continue;
                case 50:
                    if (i8 == 0) { block = 65; continue; }
                case 51:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).r;
                    ((api.android.view.VelocityTracker) o0).clear();
                    block = 65; continue;
                case 52:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).r;
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).u;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i4 = 1000;
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i4, Float.intBitsToFloat(i1));
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).v;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getYVelocity(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    l4 = Double.doubleToRawLongBits((double) i0);
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l4)));
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).t;
                    l6 = Double.doubleToRawLongBits((double) i1);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i1 < 0) { block = 56; continue; }
                case 53:
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).i(i0);
                    if (i1 != 0) { block = 58; continue; }
                case 54:
                    i1 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    i4 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).dispatchNestedPreFling(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 != 0) { block = 58; continue; }
                case 55:
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).dispatchNestedFling(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1), i12);
                    i0 = -i0;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).k(i0);
                    block = 58; continue;
                case 56:
                    o14 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).l;
                    i15 = ((api.android.view.View) self).getScrollX();
                    i16 = ((api.android.view.View) self).getScrollY();
                    i19 = 0;
                    o19 = null;
                    i20 = ((api.com.adguard.android.ui.view.BrowserWebView) self).getScrollRange();
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i0 = ((api.android.widget.OverScroller) o14).springBack(i15, i16, i17, i18, i19, i20);
                    if (i0 == 0) { block = 58; continue; }
                case 57:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 58:
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).v = i3;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).j();
                    block = 65; continue;
                case 59:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).q;
                    if (i0 == 0) { block = 62; continue; }
                case 60:
                    o0 = ((api.android.view.View) self).getParent();
                    if (o0 == null) { block = 62; continue; }
                case 61:
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(i12);
                case 62:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).l;
                    i0 = ((api.android.widget.OverScroller) o0).isFinished();
                    if (i0 != 0) { block = 64; continue; }
                case 63:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).c();
                case 64:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).p = i0;
                    i0 = ((api.android.view.MotionEvent) o10).getPointerId(i11);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).v = i0;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).startNestedScroll(i1, i11);
                case 65:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).r;
                    if (o0 == null) { block = 67; continue; }
                case 66:
                    ((api.android.view.VelocityTracker) o0).addMovement(o13);
                case 67:
                    ((api.android.view.MotionEvent) o13).recycle();
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.webkit.WebView) self).$parent$onAttachedToWindow();
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).i;
        ((api.v2.d) o0).b(self);
        return;
    }

    /** onOverScrolled(IIZZ)V */
    public static void onOverScrolled(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).j;
        ((api.v2.n) o0).b();
        ((api.android.webkit.WebView) self).$parent$onOverScrolled(arg1, arg2, arg3, arg4);
        oA1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).i;
        oA2 = api.F2.b.$allocate();
        ((api.F2.b) oA2).$init(oA1);
        ((api.android.view.View) self).post(oA2);
        return;
    }

    /** onScrollChanged(IIII)V */
    public static void onScrollChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).j;
                    ((api.v2.n) o0).b();
                    ((api.android.webkit.WebView) self).$parent$onScrollChanged(arg1, arg2, arg3, arg4);
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).o;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.ui.view.BrowserWebView$b.class);
                    ((api.com.adguard.android.ui.view.BrowserWebView$b) o1).a(arg1, arg2, arg3, arg4);
                    block = 1; continue;
                case 3:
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
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).getScrollRange();
                    i1 = ((api.android.view.View) self).getHeight();
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.webkit.WebView) self).$parent$onTouchEvent(arg1);
                    return iA1;
                case 2:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.android.view.MotionEvent) arg1).getPointerCount();
                    i1 = 1;
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).j;
                    i0 = ((api.v2.n) o0).c(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).o(arg1);
                case 6:
                    iA1 = ((api.android.webkit.WebView) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** overScrollBy(IIIIIIIIZ)Z */
    public static int overScrollBy(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) self).$parent$overScrollBy(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
                    return arg1;
                case 2:
                    arg9 = ((api.com.adguard.android.ui.view.BrowserWebView) self).q;
                    if (arg9 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).q(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
                case 4:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** p(Landroid/view/MotionEvent;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    i1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    i2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).v;
                    if (i1 != i2) { block = 6; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).p = i1;
                    iA1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).v = iA1;
                    arg1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).r;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.VelocityTracker) arg1).clear();
                case 6:
                    return;
            }
        }
    }

    /** q(IIIIIIII)Z */
    public static int q(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null, o4 = null, o7 = null, o8 = null, o10 = null, o11 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.android.view.View) self).getOverScrollMode();
                    i2 = ((api.android.view.View) self).computeHorizontalScrollRange();
                    i3 = ((api.android.view.View) self).computeHorizontalScrollExtent();
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i2 <= i3) { block = 2; continue; }
                case 1:
                    i2 = i5;
                    block = 3; continue;
                case 2:
                    i2 = i4;
                case 3:
                    i3 = ((api.android.view.View) self).computeVerticalScrollRange();
                    i6 = ((api.android.view.View) self).computeVerticalScrollExtent();
                    if (i3 <= i6) { block = 5; continue; }
                case 4:
                    i3 = i5;
                    block = 6; continue;
                case 5:
                    i3 = i4;
                case 6:
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    if (i1 != i5) { block = 10; continue; }
                case 8:
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i2 = i4;
                    block = 12; continue;
                case 11:
                    i2 = i5;
                case 12:
                    if (i1 == 0) { block = 17; continue; }
                case 13:
                    if (i1 != i5) { block = 16; continue; }
                case 14:
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i1 = i4;
                    block = 18; continue;
                case 17:
                    i1 = i5;
                case 18:
                    i3 = arg3 + arg1;
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    i2 = i4;
                    block = 21; continue;
                case 20:
                    i2 = arg7;
                case 21:
                    i6 = arg4 + arg2;
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    i1 = i4;
                    block = 24; continue;
                case 23:
                    i1 = arg8;
                case 24:
                    i7 = -i2;
                    i2 = i2 + arg5;
                    i8 = -i1;
                    i1 = i1 + arg6;
                    if (i3 <= i2) { block = 26; continue; }
                case 25:
                    i3 = i2;
                    i2 = i5;
                    block = 29; continue;
                case 26:
                    if (i3 >= i7) { block = 28; continue; }
                case 27:
                    i2 = i5;
                    i3 = i7;
                    block = 29; continue;
                case 28:
                    i2 = i4;
                case 29:
                    if (i6 <= i1) { block = 31; continue; }
                case 30:
                    i6 = i1;
                    i1 = i5;
                    block = 34; continue;
                case 31:
                    if (i6 >= i8) { block = 33; continue; }
                case 32:
                    i1 = i5;
                    i6 = i8;
                    block = 34; continue;
                case 33:
                    i1 = i4;
                case 34:
                    if (i1 == 0) { block = 37; continue; }
                case 35:
                    i7 = ((api.com.adguard.android.ui.view.BrowserWebView) self).hasNestedScrollingParent(i5);
                    if (i7 != 0) { block = 37; continue; }
                case 36:
                    o7 = ((api.com.adguard.android.ui.view.BrowserWebView) o0).l;
                    i8 = 0;
                    o8 = null;
                    i9 = ((api.com.adguard.android.ui.view.BrowserWebView) self).getScrollRange();
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    oA1 = o7;
                    arg2 = i3;
                    arg3 = i6;
                    arg4 = i10;
                    arg5 = i11;
                    arg6 = i8;
                    arg7 = i9;
                    ((api.android.widget.OverScroller) oA1).springBack(arg2, arg3, arg4, arg5, arg6, arg7);
                case 37:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).onOverScrolled(i3, i6, i2, i1);
                    if (i2 != 0) { block = 39; continue; }
                case 38:
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    i4 = i5;
                case 40:
                    return i4;
            }
        }
    }

    /** r(Ljava/lang/String;)Ljava/lang/String; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N8.k.$allocate();
                    o1 = "Chrome/(\\d+)";
                    ((api.N8.k) o0).$init(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.N8.k.c(o0, arg1, i1, i2, o3);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.N8.i) arg1).c();
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    i0 = 1;
                    arg1 = ((api.N8.h) arg1).get(i0);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o3 = ((api.N8.g) arg1).a();
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = "100";
                case 6:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    o0 = ".0.0.0 Mobile Safari/537.36";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).r;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).r = o0;
                    return;
            }
        }
    }

    /** setNestedScrollingEnabled(Z)V */
    public static void setNestedScrollingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).setNestedScrollingEnabled(arg1);
        return;
    }

    /** startNestedScroll(I)Z */
    public static int startNestedScroll(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).startNestedScroll(arg1, i0);
        return arg1;
    }

    /** startNestedScroll(II)Z */
    public static int startNestedScroll$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).startNestedScroll(arg1, arg2);
        return arg1;
    }

    /** stopNestedScroll()V */
    public static void stopNestedScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).stopNestedScroll(i0);
        return;
    }

    /** stopNestedScroll(I)V */
    public static void stopNestedScroll$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).k;
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).stopNestedScroll(arg1);
        return;
    }

    /** t(IF)I */
    public static int t(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i0));
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
                    i2 = 1;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(arg1), Float.intBitsToFloat(i2)));
                    oA2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
                    bits2 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(oA2));
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits2 != 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n;
                    ((api.android.widget.EdgeEffect) oA2).onRelease();
                case 5:
                    i1 = arg1;
                    block = 8; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(arg1), Float.intBitsToFloat(bits2)));
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg1));
                    oA2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
                    bits2 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(oA2));
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits2 != 0) { block = 5; continue; }
                case 7:
                    oA2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).m;
                    ((api.android.widget.EdgeEffect) oA2).onRelease();
                    block = 5; continue;
                case 8:
                    arg1 = ((api.android.view.View) self).getHeight();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(arg1));
                    arg1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    ((api.android.view.View) self).invalidate();
                case 10:
                    return arg1;
            }
        }
    }

    /** u(Z)V */
    public static void u(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 2;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).startNestedScroll(arg1, i0);
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).stopNestedScroll(i0);
                case 3:
                    arg1 = ((api.android.view.View) self).getScrollY();
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).z = arg1;
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    return;
            }
        }
    }
}
