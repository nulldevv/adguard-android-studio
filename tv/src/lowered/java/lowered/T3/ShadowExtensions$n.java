package lowered.T3;

/** ShadowExtensions.kt (T3.n) */
public final class ShadowExtensions$n {

    /** a(Landroid/view/View;Landroid/graphics/Rect;LT3/l;LT3/l;)Z */
    public static int a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.T3.ShadowExtensions$n.d(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** b(Landroid/view/View;Landroid/view/View;Z)LT3/l; */
    public static Object b(Object scrollSource, Object host, int fromAbove) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) host).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = api.l2.b.j0;
                    i1 = Float.floatToRawIntBits(api.B2.DimensionExtensions.b(o0, i1));
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    scrollSource = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    host = "Can\'t get a dimension id from the kit_view_shadow_height attribute";
                    ((api.F2.AsyncLoggerDecorator) scrollSource).warn(host);
                    return o3;
                case 2:
                    i2 = api.l2.b.i0;
                    i7 = api.B2.ColorExtensions.a(o0, i2);
                    if (i7 != 0) { block = 4; continue; }
                case 3:
                    scrollSource = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    host = "Can\'t get a color id from the kit_view_shadow_color attribute";
                    ((api.F2.AsyncLoggerDecorator) scrollSource).warn(host);
                    return o3;
                case 4:
                    o0 = api.T3.ShadowExtensions$l.$allocate();
                    i8 = (int) Float.intBitsToFloat(i1);
                    o4 = o0;
                    o5 = scrollSource;
                    o6 = host;
                    i9 = fromAbove;
                    ((api.T3.ShadowExtensions$l) o4).$init(o5, o6, i7, i8, i9);
                    scrollSource = ((api.android.view.View) host).getOverlay();
                    ((api.android.view.ViewOverlay) scrollSource).add(o0);
                    return o0;
            }
        }
    }

    /** c(LT3/l;LT3/l;Landroid/view/View;)V */
    public static void c(Object above, Object below, Object host) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o1 = api.T3.m.$allocate();
                    ((api.T3.m) o1).$init(host, o0, above, below);
                    iA0 = ((api.android.view.View) host).isAttachedToWindow();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    above = ((api.android.view.View) host).getViewTreeObserver();
                    ((api.android.view.ViewTreeObserver) above).addOnPreDrawListener(o1);
                case 2:
                    above = api.T3.ShadowExtensions$a.$allocate();
                    ((api.T3.ShadowExtensions$a) above).$init(o1);
                    ((api.android.view.View) host).addOnAttachStateChangeListener(above);
                    return;
            }
        }
    }

    /** d(Landroid/view/View;Landroid/graphics/Rect;LT3/l;LT3/l;)Z */
    public static int d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$host";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$seenPartOfHost";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.android.view.View) arg1).getLocalVisibleRect(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getScrollX();
                    i0 = -i0;
                    i1 = ((api.android.view.View) arg1).getScrollY();
                    i1 = -i1;
                    ((api.android.graphics.Rect) arg2).offset(i0, i1);
                    block = 3; continue;
                case 2:
                    ((api.android.graphics.Rect) arg2).setEmpty();
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    iA2 = ((api.T3.ShadowExtensions$l) arg3).d(arg2);
                    block = 6; continue;
                case 5:
                    iA2 = i0;
                case 6:
                    if (arg4 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.T3.ShadowExtensions$l) arg4).d(arg2);
                case 8:
                    iA1 = iA2 | i0;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.android.view.View) arg1).invalidate();
                case 10:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** e(Landroid/view/View;[Landroid/view/View;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "viewsToObserve";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "host";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i0 = 0;
        o0 = null;
        i1 = 1;
        api.T3.ShadowExtensions$n.k(arg1, i0, i1, arg3, arg2);
        return;
    }

    /** f(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V */
    public static void f(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    api.T3.ShadowExtensions$n.e(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** g(Landroid/view/View;[Landroid/view/View;Landroid/view/View;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "viewsToObserve";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "host";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i0 = 1;
        i1 = 0;
        o1 = null;
        api.T3.ShadowExtensions$n.k(arg1, i0, i1, arg3, arg2);
        return;
    }

    /** h(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V */
    public static void h(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    api.T3.ShadowExtensions$n.g(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** i(Landroid/view/View;[Landroid/view/View;Landroid/view/View;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "viewsToObserve";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "host";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i0 = 1;
        api.T3.ShadowExtensions$n.k(arg1, i0, i0, arg3, arg2);
        return;
    }

    /** j(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V */
    public static void j(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    api.T3.ShadowExtensions$n.i(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** k(Landroid/view/View;ZZLandroid/view/View;[Landroid/view/View;)V */
    public static void k(Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    oA1 = api.T3.ShadowExtensions$n.b(arg1, arg4, arg2);
                    block = 3; continue;
                case 2:
                    oA1 = o0;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.T3.ShadowExtensions$n.b(arg1, arg4, i1);
                case 5:
                    if (oA1 != null) { block = 8; continue; }
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    iA0 = java.lang.reflect.Array.getLength(arg5);
                case 9:
                    if (i1 >= iA0) { block = 11; continue; }
                case 10:
                    oA2 = ((Object[]) arg5)[i1];
                    o2 = api.T3.ShadowExtensions$b.$allocate();
                    ((api.T3.ShadowExtensions$b) o2).$init(arg4);
                    ((api.android.view.View) oA2).addOnLayoutChangeListener(o2);
                    i1 = i1 + 1;
                    block = 9; continue;
                case 11:
                    api.T3.ShadowExtensions$n.c(oA1, o0, arg4);
                    return;
            }
        }
    }

    /** l(ZZIII)Z */
    public static int l(int fromAbove, int canScroll, int contentEdge, int seenTop, int seenBottom) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (canScroll != 0) { block = 7; continue; }
                case 1:
                    if (fromAbove == 0) { block = 4; continue; }
                case 2:
                    if (contentEdge >= seenTop) { block = 6; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    if (contentEdge <= seenBottom) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    fromAbove = 0;
                    oA0 = null;
                    block = 8; continue;
                case 7:
                    fromAbove = 1;
                case 8:
                    return fromAbove;
            }
        }
    }

    /** m(ZIIII)I */
    public static int m(int fromAbove, int seenTop, int seenBottom, int shadowHeight, int scrollOffset) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (fromAbove == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    seenTop = seenBottom - shadowHeight;
                case 3:
                    seenTop = seenTop + scrollOffset;
                    return seenTop;
            }
        }
    }
}
