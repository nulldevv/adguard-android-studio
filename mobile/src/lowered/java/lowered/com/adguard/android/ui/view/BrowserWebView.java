package lowered.com.adguard.android.ui.view;

/** BrowserWebView.kt (com.adguard.android.ui.view.BrowserWebView) */
public final class BrowserWebView {
    /** Lcom/adguard/android/ui/view/BrowserWebView$a; */
    public static Object A;
    /** LC3/a; */
    public static Object B;
    public static String C;
    public boolean configured;
    /** Lv2/d; */
    public Object coordinatorLayoutChildHelper;
    /** Lv2/n; */
    public Object internalScrollDetector;
    /** Landroidx/core/view/NestedScrollingChildHelper; */
    public Object mChildHelper;
    /** Landroid/widget/OverScroller; */
    public Object mScroller;
    /** Landroid/widget/EdgeEffect; */
    public Object mEdgeGlowTop;
    /** Landroid/widget/EdgeEffect; */
    public Object mEdgeGlowBottom;
    /** Ljava/util/HashSet; */
    public Object scrollChangedListeners;
    public int mLastMotionY;
    public boolean mIsBeingDragged;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;
    public int mTouchSlop;
    public int mMinimumVelocity;
    public int mMaximumVelocity;
    public int mActivePointerId;
    /** [I */
    public int[] mScrollOffset;
    /** [I */
    public int[] mScrollConsumed;
    public int mNestedYOffset;
    public int mLastScrollerY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.view.BrowserWebView$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.view.BrowserWebView$a) o0).$init(o1);
        api.com.adguard.android.ui.view.BrowserWebView.A = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.view.BrowserWebView.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.view.BrowserWebView.B = o0;
        o0 = "(function() {\n    var hasOnbeforeunload = typeof window.onbeforeunload === \'function\';\n    var hasEventListeners = false;\n    if (window.getEventListeners) {\n        var listeners = window.getEventListeners(window);\n        hasEventListeners = listeners && listeners.beforeunload && listeners.beforeunload.length > 0;\n    }\n    return hasOnbeforeunload || hasEventListeners;\n})();";
        api.com.adguard.android.ui.view.BrowserWebView.C = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object context, Object attrs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.android.webkit.WebView) self).$init(context, attrs);
        o0 = api.v2.CoordinatorLayoutChildHelper.$allocate();
        ((api.v2.CoordinatorLayoutChildHelper) o0).$init();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).coordinatorLayoutChildHelper = o0;
        o1 = api.v2.InternalScrollDetector.$allocate();
        ((api.v2.InternalScrollDetector) o1).$init();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).internalScrollDetector = o1;
        o2 = api.androidx.core.view.NestedScrollingChildHelper.$allocate();
        ((api.androidx.core.view.NestedScrollingChildHelper) o2).$init(self);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper = o2;
        o2 = api.android.widget.OverScroller.$allocate();
        ((api.android.widget.OverScroller) o2).$init(context);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller = o2;
        o2 = api.androidx.core.widget.EdgeEffectCompat.create(context, attrs);
        o3 = "create(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop = o2;
        attrs = api.androidx.core.widget.EdgeEffectCompat.create(context, attrs);
        api.kotlin.jvm.internal.Intrinsics.f(attrs, o3);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom = attrs;
        attrs = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) attrs).$init();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).scrollChangedListeners = attrs;
        attrs = api.android.view.VelocityTracker.obtain();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mVelocityTracker = attrs;
        iA2 = -1;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mActivePointerId = iA2;
        iA2 = 2;
        o2 = new int[iA2];
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mScrollOffset = o2;
        o2 = new int[iA2];
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mScrollConsumed = o2;
        i2 = 1;
        ((api.v2.CoordinatorLayoutChildHelper) o0).d(i2);
        ((api.v2.InternalScrollDetector) o1).e(i2);
        ((api.android.view.View) self).setOverScrollMode(iA2);
        ((api.android.view.View) self).setFocusable(i2);
        iA2 = 0x40000;
        ((api.android.view.ViewGroup) self).setDescendantFocusability(iA2);
        ((api.com.adguard.android.ui.view.BrowserWebView) self).setNestedScrollingEnabled(i2);
        iA2 = 0;
        attrs = null;
        ((api.android.view.View) self).setWillNotDraw(iA2);
        api.android.webkit.WebView.setWebContentsDebuggingEnabled(i2);
        context = api.android.view.ViewConfiguration.get(context);
        iA2 = ((api.android.view.ViewConfiguration) context).getScaledTouchSlop();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mTouchSlop = iA2;
        iA2 = ((api.android.view.ViewConfiguration) context).getScaledMinimumFlingVelocity();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mMinimumVelocity = iA2;
        iA1 = ((api.android.view.ViewConfiguration) context).getScaledMaximumFlingVelocity();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mMaximumVelocity = iA1;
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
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
                    arg1 = ((api.v2.BrowserEngine$c) arg1).a();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg3 = api.v2.PrivateBrowserDialog$a.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    api.kotlin.jvm.internal.Intrinsics.d(arg4);
                    api.kotlin.jvm.internal.Intrinsics.d(arg5);
                    ((api.v2.PrivateBrowserDialog$a) arg3).$init(arg2, arg4, arg5);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$fallback";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "true";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg3, o0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.t7.Functions$a) arg1).invoke();
                    block = 3; continue;
                case 2:
                    ((api.t7.Functions$a) arg2).invoke();
                case 3:
                    return;
            }
        }
    }

    /** k(I)V */
    public static void k(Object self, int velocityY) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o6 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller;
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
        i4 = velocityY;
        ((api.android.widget.OverScroller) o0).fling(i1, i2, i3, i4, i5, i6, i7, i8, i9, i10);
        velocityY = 1;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).u(velocityY);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller;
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
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).isFinished();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller;
                    ((api.android.widget.OverScroller) o0).computeScrollOffset();
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).getCurrY();
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mLastScrollerY;
                    i6 = i0 - i1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).mLastScrollerY = i0;
                    o3 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScrollConsumed;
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
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScrollConsumed;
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
                    o7 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScrollConsumed;
                    ((int[]) o7)[i9] = i10;
                    o5 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScrollOffset;
                    i6 = 1;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i4 = i11;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScrollConsumed;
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
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller;
                    i1 = Float.floatToRawIntBits(((api.android.widget.OverScroller) o1).getCurrVelocity());
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(i1);
                    block = 15; continue;
                case 13:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller;
                    i1 = Float.floatToRawIntBits(((api.android.widget.OverScroller) o1).getCurrVelocity());
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(i1);
                case 15:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).c();
                case 16:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mScroller;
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
    public static void d(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).scrollChangedListeners;
        ((api.java.util.HashSet) o0).add(listener);
        return;
    }

    /** dispatchNestedFling(FFZ)Z */
    public static int dispatchNestedFling(Object self, float velocityX, float velocityY, int consumed) throws Throwable {
        int bits1 = Float.floatToRawIntBits(velocityX);
        int bits2 = Float.floatToRawIntBits(velocityY);
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        bits1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedFling(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), consumed);
        return bits1;
    }

    /** dispatchNestedPreFling(FF)Z */
    public static int dispatchNestedPreFling(Object self, float velocityX, float velocityY) throws Throwable {
        int bits1 = Float.floatToRawIntBits(velocityX);
        int bits2 = Float.floatToRawIntBits(velocityY);
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        bits1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreFling(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return bits1;
    }

    /** dispatchNestedPreScroll(II[I[I)Z */
    public static int dispatchNestedPreScroll(Object self, int dx, int dy, Object consumed, Object offsetInWindow) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        i1 = dx;
        i2 = dy;
        o3 = consumed;
        o4 = offsetInWindow;
        dx = ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return dx;
    }

    /** dispatchNestedPreScroll(II[I[II)Z */
    public static int dispatchNestedPreScroll2(Object self, int dx, int dy, Object consumed, Object offsetInWindow, int type) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        i1 = dx;
        i2 = dy;
        o3 = consumed;
        o4 = offsetInWindow;
        i5 = type;
        dx = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return dx;
    }

    /** dispatchNestedScroll(IIII[II[I)V */
    public static void dispatchNestedScroll(Object self, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, Object offsetInWindow, int type, Object consumed) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        o0 = "consumed";
        o8 = consumed;
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = self;
        o1 = ((api.com.adguard.android.ui.view.BrowserWebView) o0).mChildHelper;
        i2 = dxConsumed;
        i3 = dyConsumed;
        i4 = dxUnconsumed;
        i5 = dyUnconsumed;
        o6 = offsetInWindow;
        i7 = type;
        ((api.androidx.core.view.NestedScrollingChildHelper) o1).dispatchNestedScroll(i2, i3, i4, i5, o6, i7, o8);
        return;
    }

    /** dispatchNestedScroll(IIII[I)Z */
    public static int dispatchNestedScroll2(Object self, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, Object offsetInWindow) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        i1 = dxConsumed;
        i2 = dyConsumed;
        i3 = dxUnconsumed;
        i4 = dyUnconsumed;
        o5 = offsetInWindow;
        dxConsumed = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5);
        return dxConsumed;
    }

    /** dispatchNestedScroll(IIII[II)Z */
    public static int dispatchNestedScroll3(Object self, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, Object offsetInWindow, int type) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        i1 = dxConsumed;
        i2 = dyConsumed;
        i3 = dxUnconsumed;
        i4 = dyUnconsumed;
        o5 = offsetInWindow;
        i6 = type;
        dxConsumed = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6);
        return dxConsumed;
    }

    /** dispatchProvideStructure(Landroid/view/ViewStructure;)V */
    public static void dispatchProvideStructure(Object self, Object structure) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidP();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        ((api.android.view.View) self).$parent$dispatchProvideStructure(structure);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    structure = caughtError;
                    o0 = api.com.adguard.android.ui.view.BrowserWebView.B;
                    o1 = "Caught error on Android 9 in dispatchProvideStructure";
                    ((api.C3.AsyncLoggerDecorator) o0).error(o1, structure);
                    block = 5; continue;
                case 4:
                    ((api.android.view.View) self).$parent$dispatchProvideStructure(structure);
                case 5:
                    return;
            }
        }
    }

    /** e(Lv2/c$c;Z)V */
    public static void e(Object self, Object bundle, int isDarkTheme) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bundle";
                    api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).configured;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.BrowserEngine$c) bundle).b();
                    o1 = ((api.s1.BrowserSession) o1).a();
                    i1 = ((api.s1.BrowserSessionConfiguration) o1).c();
                    ((api.android.webkit.WebSettings) o0).setJavaScriptEnabled(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.BrowserEngine$c) bundle).b();
                    o1 = ((api.s1.BrowserSession) o1).a();
                    i1 = ((api.s1.BrowserSessionConfiguration) o1).a();
                    ((api.android.webkit.WebSettings) o0).setDomStorageEnabled(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.BrowserEngine$c) bundle).b();
                    o1 = ((api.s1.BrowserSession) o1).a();
                    i1 = ((api.s1.BrowserSessionConfiguration) o1).e();
                    ((api.android.webkit.WebSettings) o0).setMediaPlaybackRequiresUserGesture(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.BrowserEngine$c) bundle).b();
                    o1 = ((api.s1.BrowserSession) o1).a();
                    i1 = ((api.s1.BrowserSessionConfiguration) o1).d();
                    ((api.android.webkit.WebSettings) o0).setLoadWithOverviewMode(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.BrowserEngine$c) bundle).b();
                    o1 = ((api.s1.BrowserSession) o1).a();
                    i1 = ((api.s1.BrowserSessionConfiguration) o1).b();
                    ((api.android.webkit.WebSettings) o0).setJavaScriptCanOpenWindowsAutomatically(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.BrowserEngine$c) bundle).b();
                    o1 = ((api.s1.BrowserSession) o1).a();
                    i1 = ((api.s1.BrowserSessionConfiguration) o1).f();
                    ((api.android.webkit.WebSettings) o0).setSupportZoom(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.v2.BrowserEngine$c) bundle).b();
                    o1 = ((api.s1.BrowserSession) o1).a();
                    i1 = ((api.s1.BrowserSessionConfiguration) o1).f();
                    ((api.android.webkit.WebSettings) o0).setBuiltInZoomControls(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    i1 = 0;
                    o1 = null;
                    ((api.android.webkit.WebSettings) o0).setDisplayZoomControls(i1);
                    o0 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.android.webkit.WebView) self).getSettings();
                    o1 = ((api.android.webkit.WebSettings) o1).getUserAgentString();
                    o2 = "getUserAgentString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).r(o1);
                    ((api.android.webkit.WebSettings) o0).setUserAgentString(o1);
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).l(isDarkTheme);
                    oA2 = ((api.v2.BrowserEngine$c) bundle).e();
                    ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) oA2).prepareWebView(self);
                    ((api.android.webkit.WebView) self).setWebViewClient(oA2);
                    oA2 = ((api.v2.BrowserEngine$c) bundle).d();
                    ((api.android.webkit.WebView) self).setWebChromeClient(oA2);
                    oA2 = api.F2.d.$allocate();
                    ((api.F2.d) oA2).$init(bundle);
                    ((api.android.webkit.WebView) self).setDownloadListener(oA2);
                    bundle = api.android.webkit.CookieManager.getInstance();
                    isDarkTheme = 1;
                    ((api.android.webkit.CookieManager) bundle).setAcceptCookie(isDarkTheme);
                    bundle = api.android.webkit.CookieManager.getInstance();
                    ((api.android.webkit.CookieManager) bundle).setAcceptThirdPartyCookies(self, isDarkTheme);
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).configured = isDarkTheme;
                    return;
            }
        }
    }

    /** g(Lt7/a;Lt7/a;)V */
    public static void g(Object self, Object action, Object fallback) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        o0 = "fallback";
        api.kotlin.jvm.internal.Intrinsics.g(fallback, o0);
        o0 = api.com.adguard.android.ui.view.BrowserWebView.C;
        o1 = api.F2.c.$allocate();
        ((api.F2.c) o1).$init(action, fallback);
        ((api.android.webkit.WebView) self).evaluateJavascript(o0, o1);
        return;
    }

    /** getConfigured()Z */
    public static int getConfigured(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).configured;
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
    public static int hasNestedScrollingParent2(Object self, int type) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        type = ((api.androidx.core.view.NestedScrollingChildHelper) o0).hasNestedScrollingParent(type);
        return type;
    }

    /** i(I)Z */
    public static int i(Object self, int velocityY) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    velocityY = 0;
                    oA1 = null;
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
                    velocityY = -velocityY;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(velocityY);
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(velocityY);
                case 5:
                    velocityY = 1;
                case 6:
                    return velocityY;
            }
        }
    }

    /** isNestedScrollingEnabled()Z */
    public static int isNestedScrollingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        i0 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).isNestedScrollingEnabled();
        return i0;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).mIsBeingDragged = i0;
        ((api.com.adguard.android.ui.view.BrowserWebView) self).s();
        ((api.com.adguard.android.ui.view.BrowserWebView) self).stopNestedScroll(i0);
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
        ((api.android.widget.EdgeEffect) o0).onRelease();
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
        ((api.android.widget.EdgeEffect) o0).onRelease();
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int isDarkTheme) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (isDarkTheme != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.k3.AndroidVersion.a;
                    isDarkTheme = ((api.k3.AndroidVersion) oA1).isAndroidTOrNewer();
                    if (isDarkTheme != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.adguard.android.ui.view.BrowserWebView.B;
                    o0 = "API < 33, skipping dark mode configuration";
                    ((api.C3.AsyncLoggerDecorator) oA1).debug(o0);
                    return;
                case 4:
                    try {
                        oA1 = ((api.android.webkit.WebView) self).getSettings();
                        i0 = 1;
                        api.F2.a.a(oA1, i0);
                        oA1 = api.com.adguard.android.ui.view.BrowserWebView.B;
                        o0 = "Algorithmic darkening enabled";
                        ((api.C3.AsyncLoggerDecorator) oA1).debug(o0);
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
                    ((api.C3.AsyncLoggerDecorator) o0).m(o1, oA1);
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
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mVelocityTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).mVelocityTracker = o0;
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
    public static void o(Object self, Object ev) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o10 = ev;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).m();
                    i0 = ((api.android.view.MotionEvent) ev).getActionMasked();
                    i11 = 0;
                    o11 = null;
                    i12 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mNestedYOffset = i11;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollOffset;
                    ((int[]) o1)[i12] = i11;
                case 2:
                    o13 = api.android.view.MotionEvent.obtain(ev);
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mNestedYOffset;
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
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).p(ev);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mActivePointerId;
                    i0 = ((api.android.view.MotionEvent) o10).findPointerIndex(i0);
                    if (i0 != i3) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mActivePointerId;
                    i0 = ((api.android.view.MotionEvent) o10).findPointerIndex(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getY(i0));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mLastMotionY = i0;
                    block = 65; continue;
                case 12:
                    i0 = ((api.android.view.MotionEvent) ev).getActionIndex();
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getY(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mLastMotionY = i1;
                    i0 = ((api.android.view.MotionEvent) o10).getPointerId(i0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mActivePointerId = i0;
                    block = 65; continue;
                case 13:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mIsBeingDragged;
                    if (i0 == 0) { block = 16; continue; }
                case 14:
                    o14 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScroller;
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
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mActivePointerId = i3;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).j();
                    block = 65; continue;
                case 17:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mActivePointerId;
                    i14 = ((api.android.view.MotionEvent) o10).findPointerIndex(i0);
                    if (i14 != i3) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getY(i14));
                    i6 = (int) Float.intBitsToFloat(i0);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mLastMotionY;
                    i0 = i0 - i6;
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o10).getX(i14));
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).t(i0, Float.intBitsToFloat(i1));
                    i0 = i0 - i1;
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mIsBeingDragged;
                    if (i1 != 0) { block = 25; continue; }
                case 20:
                    l1 = Double.doubleToRawLongBits((double) i0);
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l1)));
                    i3 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mTouchSlop;
                    l3 = Double.doubleToRawLongBits((double) i3);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3));
                    if (i1 <= 0) { block = 25; continue; }
                case 21:
                    o1 = ((api.android.view.View) self).getParent();
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    ((api.android.view.ViewParent) o1).requestDisallowInterceptTouchEvent(i12);
                case 23:
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mIsBeingDragged = i12;
                    if (i0 <= 0) { block = 26; continue; }
                case 24:
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mTouchSlop;
                    i0 = i0 - i1;
                case 25:
                    i7 = i0;
                    block = 27; continue;
                case 26:
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mTouchSlop;
                    i0 = i0 + i1;
                    block = 25; continue;
                case 27:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mIsBeingDragged;
                    if (i0 == 0) { block = 65; continue; }
                case 28:
                    o3 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollConsumed;
                    o4 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollOffset;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = self;
                    i2 = i7;
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollConsumed;
                    i0 = ((int[]) o0)[i12];
                    i7 = i7 - i0;
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mNestedYOffset;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollOffset;
                    i1 = ((int[]) o1)[i12];
                    i0 = i0 + i1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mNestedYOffset = i0;
                case 30:
                    i15 = i7;
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollOffset;
                    i0 = ((int[]) o0)[i12];
                    i6 = i6 - i0;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mLastMotionY = i6;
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
                    o7 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollConsumed;
                    ((int[]) o7)[i12] = i11;
                    o5 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollOffset;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mLastMotionY;
                    o1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollOffset;
                    i1 = ((int[]) o1)[i12];
                    i0 = i0 - i1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mLastMotionY = i0;
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mNestedYOffset;
                    i0 = i0 + i1;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mNestedYOffset = i0;
                    if (i17 == 0) { block = 50; continue; }
                case 41:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScrollConsumed;
                    i0 = ((int[]) o0)[i12];
                    i15 = i15 - i0;
                    i0 = i16 + i15;
                    if (i0 >= 0) { block = 44; continue; }
                case 42:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mEdgeGlowTop;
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
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mEdgeGlowBottom;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 47; continue; }
                case 43:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mEdgeGlowBottom;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                    block = 47; continue;
                case 44:
                    i1 = i21;
                    if (i0 <= i1) { block = 47; continue; }
                case 45:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mEdgeGlowBottom;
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
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mEdgeGlowTop;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 47; continue; }
                case 46:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                case 47:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mEdgeGlowTop;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 49; continue; }
                case 48:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mEdgeGlowBottom;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    block = 65; continue;
                case 50:
                    if (i8 == 0) { block = 65; continue; }
                case 51:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).clear();
                    block = 65; continue;
                case 52:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mVelocityTracker;
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mMaximumVelocity;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i4 = 1000;
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i4, Float.intBitsToFloat(i1));
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mActivePointerId;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getYVelocity(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    l4 = Double.doubleToRawLongBits((double) i0);
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l4)));
                    i1 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mMinimumVelocity;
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
                    o14 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScroller;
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
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mActivePointerId = i3;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).j();
                    block = 65; continue;
                case 59:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mIsBeingDragged;
                    if (i0 == 0) { block = 62; continue; }
                case 60:
                    o0 = ((api.android.view.View) self).getParent();
                    if (o0 == null) { block = 62; continue; }
                case 61:
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(i12);
                case 62:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).isFinished();
                    if (i0 != 0) { block = 64; continue; }
                case 63:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).c();
                case 64:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY());
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mLastMotionY = i0;
                    i0 = ((api.android.view.MotionEvent) o10).getPointerId(i11);
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).mActivePointerId = i0;
                    ((api.com.adguard.android.ui.view.BrowserWebView) o9).startNestedScroll(i1, i11);
                case 65:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) o9).mVelocityTracker;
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
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).coordinatorLayoutChildHelper;
        ((api.v2.CoordinatorLayoutChildHelper) o0).b(self);
        return;
    }

    /** onOverScrolled(IIZZ)V */
    public static void onOverScrolled(Object self, int scrollX, int scrollY, int clampedX, int clampedY) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).internalScrollDetector;
        ((api.v2.InternalScrollDetector) o0).b();
        ((api.android.webkit.WebView) self).$parent$onOverScrolled(scrollX, scrollY, clampedX, clampedY);
        oA1 = ((api.com.adguard.android.ui.view.BrowserWebView) self).coordinatorLayoutChildHelper;
        oA2 = api.F2.b.$allocate();
        ((api.F2.b) oA2).$init(oA1);
        ((api.android.view.View) self).post(oA2);
        return;
    }

    /** onScrollChanged(IIII)V */
    public static void onScrollChanged(Object self, int arg1, int arg2, int oldl, int oldt) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).internalScrollDetector;
                    ((api.v2.InternalScrollDetector) o0).b();
                    ((api.android.webkit.WebView) self).$parent$onScrollChanged(arg1, arg2, oldl, oldt);
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).scrollChangedListeners;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.ui.view.BrowserWebView$b.class);
                    ((api.com.adguard.android.ui.view.BrowserWebView$b) o1).a(arg1, arg2, oldl, oldt);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).getScrollRange();
                    i1 = ((api.android.view.View) self).getHeight();
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.webkit.WebView) self).$parent$onTouchEvent(event);
                    return iA1;
                case 2:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.android.view.MotionEvent) event).getPointerCount();
                    i1 = 1;
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).internalScrollDetector;
                    i0 = ((api.v2.InternalScrollDetector) o0).c(event);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).o(event);
                case 6:
                    iA1 = ((api.android.webkit.WebView) self).$parent$onTouchEvent(event);
                    return iA1;
            }
        }
    }

    /** overScrollBy(IIIIIIIIZ)Z */
    public static int overScrollBy(Object self, int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, int isTouchEvent) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).n();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    deltaX = ((api.android.view.View) self).$parent$overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
                    return deltaX;
                case 2:
                    isTouchEvent = ((api.com.adguard.android.ui.view.BrowserWebView) self).mIsBeingDragged;
                    if (isTouchEvent != 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).q(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY);
                case 4:
                    deltaX = 1;
                    return deltaX;
            }
        }
    }

    /** p(Landroid/view/MotionEvent;)V */
    public static void p(Object self, Object ev) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) ev).getActionIndex();
                    i1 = ((api.android.view.MotionEvent) ev).getPointerId(i0);
                    i2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mActivePointerId;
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
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).mLastMotionY = i1;
                    iA1 = ((api.android.view.MotionEvent) ev).getPointerId(i0);
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).mActivePointerId = iA1;
                    ev = ((api.com.adguard.android.ui.view.BrowserWebView) self).mVelocityTracker;
                    if (ev == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.VelocityTracker) ev).clear();
                case 6:
                    return;
            }
        }
    }

    /** q(IIIIIIII)Z */
    public static int q(Object self, int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollXValue, int maxOverScrollYValue) throws Throwable {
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
                    i3 = scrollX + deltaX;
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    i2 = i4;
                    block = 21; continue;
                case 20:
                    i2 = maxOverScrollXValue;
                case 21:
                    i6 = scrollY + deltaY;
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    i1 = i4;
                    block = 24; continue;
                case 23:
                    i1 = maxOverScrollYValue;
                case 24:
                    i7 = -i2;
                    i2 = i2 + scrollRangeX;
                    i8 = -i1;
                    i1 = i1 + scrollRangeY;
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
                    o7 = ((api.com.adguard.android.ui.view.BrowserWebView) o0).mScroller;
                    i8 = 0;
                    o8 = null;
                    i9 = ((api.com.adguard.android.ui.view.BrowserWebView) self).getScrollRange();
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    oA1 = o7;
                    deltaY = i3;
                    scrollX = i6;
                    scrollY = i10;
                    scrollRangeX = i11;
                    scrollRangeY = i8;
                    maxOverScrollXValue = i9;
                    ((api.android.widget.OverScroller) oA1).springBack(deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollXValue);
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
    public static Object r(Object self, Object userAgent) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N8.Regex$k.$allocate();
                    o1 = "Chrome/(\\d+)";
                    ((api.N8.Regex$k) o0).$init(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    userAgent = api.N8.Regex$k.c(o0, userAgent, i1, i2, o3);
                    if (userAgent == null) { block = 4; continue; }
                case 1:
                    userAgent = ((api.N8.MatchResult$i) userAgent).c();
                    if (userAgent == null) { block = 4; continue; }
                case 2:
                    i0 = 1;
                    userAgent = ((api.N8.MatchResult$h) userAgent).get(i0);
                    if (userAgent == null) { block = 4; continue; }
                case 3:
                    o3 = ((api.N8.Regex$g) userAgent).a();
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = "100";
                case 6:
                    userAgent = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) userAgent).$init();
                    o0 = "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/";
                    ((api.java.lang.StringBuilder) userAgent).append(o0);
                    ((api.java.lang.StringBuilder) userAgent).append(o3);
                    o0 = ".0.0.0 Mobile Safari/537.36";
                    ((api.java.lang.StringBuilder) userAgent).append(o0);
                    userAgent = ((api.java.lang.StringBuilder) userAgent).$toString();
                    return userAgent;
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
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mVelocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).mVelocityTracker = o0;
                    return;
            }
        }
    }

    /** setNestedScrollingEnabled(Z)V */
    public static void setNestedScrollingEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).setNestedScrollingEnabled(enabled);
        return;
    }

    /** startNestedScroll(I)Z */
    public static int startNestedScroll(Object self, int axes) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        axes = ((api.com.adguard.android.ui.view.BrowserWebView) self).startNestedScroll(axes, i0);
        return axes;
    }

    /** startNestedScroll(II)Z */
    public static int startNestedScroll2(Object self, int axes, int type) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        axes = ((api.androidx.core.view.NestedScrollingChildHelper) o0).startNestedScroll(axes, type);
        return axes;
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
    public static void stopNestedScroll2(Object self, int type) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mChildHelper;
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).stopNestedScroll(type);
        return;
    }

    /** t(IF)I */
    public static int t(Object self, int deltaY, float arg2) throws Throwable {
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
                    deltaY = Float.floatToRawIntBits((float) deltaY);
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    deltaY = Float.floatToRawIntBits(Float.intBitsToFloat(deltaY) / Float.intBitsToFloat(i0));
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
                    i2 = 1;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(bits2));
                    deltaY = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(deltaY), Float.intBitsToFloat(i2)));
                    oA2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
                    bits2 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(oA2));
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits2 != 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowBottom;
                    ((api.android.widget.EdgeEffect) oA2).onRelease();
                case 5:
                    i1 = deltaY;
                    block = 8; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
                    deltaY = Float.floatToRawIntBits(-Float.intBitsToFloat(deltaY));
                    deltaY = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(deltaY), Float.intBitsToFloat(bits2)));
                    deltaY = Float.floatToRawIntBits(-Float.intBitsToFloat(deltaY));
                    oA2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
                    bits2 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(oA2));
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits2 != 0) { block = 5; continue; }
                case 7:
                    oA2 = ((api.com.adguard.android.ui.view.BrowserWebView) self).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) oA2).onRelease();
                    block = 5; continue;
                case 8:
                    deltaY = ((api.android.view.View) self).getHeight();
                    deltaY = Float.floatToRawIntBits((float) deltaY);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(deltaY));
                    deltaY = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    if (deltaY == 0) { block = 10; continue; }
                case 9:
                    ((api.android.view.View) self).invalidate();
                case 10:
                    return deltaY;
            }
        }
    }

    /** u(Z)V */
    public static void u(Object self, int participateInNestedScrolling) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (participateInNestedScrolling == 0) { block = 2; continue; }
                case 1:
                    participateInNestedScrolling = 2;
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).startNestedScroll(participateInNestedScrolling, i0);
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).stopNestedScroll(i0);
                case 3:
                    participateInNestedScrolling = ((api.android.view.View) self).getScrollY();
                    ((api.com.adguard.android.ui.view.BrowserWebView) self).mLastScrollerY = participateInNestedScrolling;
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    return;
            }
        }
    }
}
