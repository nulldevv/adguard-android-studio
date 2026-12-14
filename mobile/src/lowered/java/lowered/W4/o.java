package lowered.W4;

/** W4.o */
public final class o {

    /** a(Landroid/view/View;Landroid/graphics/Rect;LW4/m;LW4/m;)Z */
    public static int a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.W4.o.d(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** b(Landroid/view/View;Landroid/view/View;Z)LW4/m; */
    public static Object b(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg2).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i1 = api.i3.b.o0;
                    i1 = Float.floatToRawIntBits(api.y3.f.b(o0, i1));
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.b.a();
                    arg2 = "Can\'t get a dimension id from the kit_view_shadow_height attribute";
                    ((api.C3.a) arg1).warn(arg2);
                    return o3;
                case 2:
                    i2 = api.i3.b.n0;
                    i7 = api.y3.c.a(o0, i2);
                    if (i7 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.b.a();
                    arg2 = "Can\'t get a color id from the kit_view_shadow_color attribute";
                    ((api.C3.a) arg1).warn(arg2);
                    return o3;
                case 4:
                    o0 = api.W4.m.$allocate();
                    i8 = (int) Float.intBitsToFloat(i1);
                    o4 = o0;
                    o5 = arg1;
                    o6 = arg2;
                    i9 = arg3;
                    ((api.W4.m) o4).$init(o5, o6, i7, i8, i9);
                    arg1 = ((api.android.view.View) arg2).getOverlay();
                    ((api.android.view.ViewOverlay) arg1).add(o0);
                    return o0;
            }
        }
    }

    /** c(LW4/m;LW4/m;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o1 = api.W4.n.$allocate();
                    ((api.W4.n) o1).$init(arg3, o0, arg1, arg2);
                    iA0 = ((api.android.view.View) arg3).isAttachedToWindow();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg3).getViewTreeObserver();
                    ((api.android.view.ViewTreeObserver) arg1).addOnPreDrawListener(o1);
                case 2:
                    arg1 = api.W4.o$a.$allocate();
                    ((api.W4.o$a) arg1).$init(o1);
                    ((api.android.view.View) arg3).addOnAttachStateChangeListener(arg1);
                    return;
            }
        }
    }

    /** d(Landroid/view/View;Landroid/graphics/Rect;LW4/m;LW4/m;)Z */
    public static int d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$seenPartOfHost";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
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
                    iA2 = ((api.W4.m) arg3).d(arg2);
                    block = 6; continue;
                case 5:
                    iA2 = i0;
                case 6:
                    if (arg4 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.W4.m) arg4).d(arg2);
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
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "viewsToObserve";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "host";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i0 = 0;
        o0 = null;
        i1 = 1;
        api.W4.o.k(arg1, i0, i1, arg3, arg2);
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
                    api.W4.o.e(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** g(Landroid/view/View;[Landroid/view/View;Landroid/view/View;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "viewsToObserve";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "host";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i0 = 1;
        i1 = 0;
        o1 = null;
        api.W4.o.k(arg1, i0, i1, arg3, arg2);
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
                    api.W4.o.g(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** i(Landroid/view/View;[Landroid/view/View;Landroid/view/View;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "viewsToObserve";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "host";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i0 = 1;
        api.W4.o.k(arg1, i0, i0, arg3, arg2);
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
                    api.W4.o.i(arg1, arg2, arg3);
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
                    oA1 = api.W4.o.b(arg1, arg4, arg2);
                    block = 3; continue;
                case 2:
                    oA1 = o0;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.W4.o.b(arg1, arg4, i1);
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
                    o2 = api.W4.o$b.$allocate();
                    ((api.W4.o$b) o2).$init(arg4);
                    ((api.android.view.View) oA2).addOnLayoutChangeListener(o2);
                    i1 = i1 + 1;
                    block = 9; continue;
                case 11:
                    api.W4.o.c(oA1, o0, arg4);
                    return;
            }
        }
    }

    /** l(ZZIII)Z */
    public static int l(int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 7; continue; }
                case 1:
                    if (arg1 == 0) { block = 4; continue; }
                case 2:
                    if (arg3 >= arg4) { block = 6; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    if (arg3 <= arg5) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    block = 8; continue;
                case 7:
                    arg1 = 1;
                case 8:
                    return arg1;
            }
        }
    }

    /** m(ZIIII)I */
    public static int m(int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = arg3 - arg4;
                case 3:
                    arg2 = arg2 + arg5;
                    return arg2;
            }
        }
    }
}
