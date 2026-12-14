package lowered.androidx.core.view;

/** androidx.core.view.ViewParentCompat */
public final class ViewParentCompat {
    public static final String TAG = "ViewParentCompat";
    /** [I */
    public static int[] sTempNestedScrollConsumed;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getTempNestedScrollConsumed()[I */
    public static Object getTempNestedScrollConsumed() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewParentCompat.sTempNestedScrollConsumed;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    o0 = new int[i0];
                    api.androidx.core.view.ViewParentCompat.sTempNestedScrollConsumed = o0;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = i1;
                    i2 = 1;
                    ((int[]) o0)[i2] = i1;
                case 3:
                    o0 = api.androidx.core.view.ViewParentCompat.sTempNestedScrollConsumed;
                    return o0;
            }
        }
    }

    /** notifySubtreeAccessibilityStateChanged(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;I)V */
    public static void notifySubtreeAccessibilityStateChanged(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.android.view.ViewParent) arg1).notifySubtreeAccessibilityStateChanged(arg2, arg3, arg4);
        return;
    }

    /** onNestedFling(Landroid/view/ViewParent;Landroid/view/View;FFZ)Z */
    public static int onNestedFling(Object arg1, Object arg2, float arg3, float arg4, int arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object oA2 = null, oA3 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = api.androidx.core.view.ViewParentCompat$Api21Impl.onNestedFling(arg1, arg2, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), arg5);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    arg2 = caughtError;
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "ViewParent ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg1 = " does not implement interface method onNestedFling";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "ViewParentCompat";
                    api.io.sentry.android.core.w0.e(oA2, arg1, arg2);
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** onNestedPreFling(Landroid/view/ViewParent;Landroid/view/View;FF)Z */
    public static int onNestedPreFling(Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object oA2 = null, oA3 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = api.androidx.core.view.ViewParentCompat$Api21Impl.onNestedPreFling(arg1, arg2, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    arg2 = caughtError;
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "ViewParent ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg1 = " does not implement interface method onNestedPreFling";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "ViewParentCompat";
                    api.io.sentry.android.core.w0.e(oA2, arg1, arg2);
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** onNestedPreScroll(Landroid/view/ViewParent;Landroid/view/View;II[I)V */
    public static void onNestedPreScroll(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = arg1;
        o1 = arg2;
        i2 = arg3;
        i3 = arg4;
        o4 = arg5;
        api.androidx.core.view.ViewParentCompat.onNestedPreScroll(o0, o1, i2, i3, o4, i5);
        return;
    }

    /** onNestedPreScroll(Landroid/view/ViewParent;Landroid/view/View;II[II)V */
    public static void onNestedPreScroll$2(Object arg1, Object arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o1 = null, o2 = null, o5 = null, oA2 = null, oA3 = null;
        int i0 = 0, i3 = 0, i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingParent2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.NestedScrollingParent2.class);
                    o2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    ((api.androidx.core.view.NestedScrollingParent2) o1).onNestedPreScroll(o2, i3, i4, o5, i6);
                    block = 6; continue;
                case 2:
                    if (arg6 != 0) { block = 6; continue; }
                case 3:
                    try {
                        api.androidx.core.view.ViewParentCompat$Api21Impl.onNestedPreScroll(arg1, arg2, arg3, arg4, arg5);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = caughtError;
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "ViewParent ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg1 = " does not implement interface method onNestedPreScroll";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "ViewParentCompat";
                    api.io.sentry.android.core.w0.e(oA2, arg1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** onNestedScroll(Landroid/view/ViewParent;Landroid/view/View;IIII)V */
    public static void onNestedScroll(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i6 = 0;
        o6 = null;
        o7 = api.androidx.core.view.ViewParentCompat.getTempNestedScrollConsumed();
        o0 = arg1;
        o1 = arg2;
        i2 = arg3;
        i3 = arg4;
        i4 = arg5;
        i5 = arg6;
        api.androidx.core.view.ViewParentCompat.onNestedScroll(o0, o1, i2, i3, i4, i5, i6, o7);
        return;
    }

    /** onNestedScroll(Landroid/view/ViewParent;Landroid/view/View;IIIII)V */
    public static void onNestedScroll$2(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o7 = api.androidx.core.view.ViewParentCompat.getTempNestedScrollConsumed();
        o0 = arg1;
        o1 = arg2;
        i2 = arg3;
        i3 = arg4;
        i4 = arg5;
        i5 = arg6;
        i6 = arg7;
        api.androidx.core.view.ViewParentCompat.onNestedScroll(o0, o1, i2, i3, i4, i5, i6, o7);
        return;
    }

    /** onNestedScroll(Landroid/view/ViewParent;Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll$3(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    i0 = (o1 instanceof api.androidx.core.view.NestedScrollingParent3 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.NestedScrollingParent3.class);
                    o2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    i5 = arg5;
                    i6 = arg6;
                    i7 = arg7;
                    o8 = arg8;
                    ((api.androidx.core.view.NestedScrollingParent3) o1).onNestedScroll(o2, i3, i4, i5, i6, i7, o8);
                    block = 8; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i2 = ((int[]) arg8)[i0];
                    i2 = i2 + arg5;
                    ((int[]) arg8)[i0] = i2;
                    i0 = 1;
                    i2 = ((int[]) arg8)[i0];
                    i2 = i2 + arg6;
                    ((int[]) arg8)[i0] = i2;
                    i0 = (o1 instanceof api.androidx.core.view.NestedScrollingParent2 ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.view.NestedScrollingParent2.class);
                    o4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    i7 = arg5;
                    i8 = arg6;
                    i9 = arg7;
                    ((api.androidx.core.view.NestedScrollingParent2) o3).onNestedScroll(o4, i5, i6, i7, i8, i9);
                    block = 8; continue;
                case 4:
                    if (arg7 != 0) { block = 8; continue; }
                case 5:
                    try {
                        api.androidx.core.view.ViewParentCompat$Api21Impl.onNestedScroll(arg1, arg2, arg3, arg4, arg5, arg6);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = caughtError;
                    o2 = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "ViewParent ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = " does not implement interface method onNestedScroll";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "ViewParentCompat";
                    api.io.sentry.android.core.w0.e(o1, o0, o2);
                case 8:
                    return;
            }
        }
    }

    /** onNestedScrollAccepted(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;I)V */
    public static void onNestedScrollAccepted(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.androidx.core.view.ViewParentCompat.onNestedScrollAccepted(arg1, arg2, arg3, arg4, i0);
        return;
    }

    /** onNestedScrollAccepted(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;II)V */
    public static void onNestedScrollAccepted$2(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object oA3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingParent2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.NestedScrollingParent2.class);
                    ((api.androidx.core.view.NestedScrollingParent2) arg1).onNestedScrollAccepted(arg2, arg3, arg4, arg5);
                    block = 6; continue;
                case 2:
                    if (arg5 != 0) { block = 6; continue; }
                case 3:
                    try {
                        api.androidx.core.view.ViewParentCompat$Api21Impl.onNestedScrollAccepted(arg1, arg2, arg3, arg4);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = caughtError;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA3 = "ViewParent ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = " does not implement interface method onNestedScrollAccepted";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg3 = "ViewParentCompat";
                    api.io.sentry.android.core.w0.e(arg3, arg1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** onStartNestedScroll(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;I)Z */
    public static int onStartNestedScroll(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        i0 = 0;
        o0 = null;
        iA0 = api.androidx.core.view.ViewParentCompat.onStartNestedScroll(arg1, arg2, arg3, arg4, i0);
        return iA0;
    }

    /** onStartNestedScroll(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll$2(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object oA3 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingParent2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.NestedScrollingParent2.class);
                    iA0 = ((api.androidx.core.view.NestedScrollingParent2) arg1).onStartNestedScroll(arg2, arg3, arg4, arg5);
                    return iA0;
                case 2:
                    if (arg5 != 0) { block = 6; continue; }
                case 3:
                    try {
                        iA0 = api.androidx.core.view.ViewParentCompat$Api21Impl.onStartNestedScroll(arg1, arg2, arg3, arg4);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return iA0;
                case 5:
                    arg2 = caughtError;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA3 = "ViewParent ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = " does not implement interface method onStartNestedScroll";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg3 = "ViewParentCompat";
                    api.io.sentry.android.core.w0.e(arg3, arg1, arg2);
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** onStopNestedScroll(Landroid/view/ViewParent;Landroid/view/View;)V */
    public static void onStopNestedScroll(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.androidx.core.view.ViewParentCompat.onStopNestedScroll(arg1, arg2, i0);
        return;
    }

    /** onStopNestedScroll(Landroid/view/ViewParent;Landroid/view/View;I)V */
    public static void onStopNestedScroll$2(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.view.NestedScrollingParent2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.NestedScrollingParent2.class);
                    ((api.androidx.core.view.NestedScrollingParent2) arg1).onStopNestedScroll(arg2, arg3);
                    block = 6; continue;
                case 2:
                    if (arg3 != 0) { block = 6; continue; }
                case 3:
                    try {
                        api.androidx.core.view.ViewParentCompat$Api21Impl.onStopNestedScroll(arg1, arg2);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = caughtError;
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "ViewParent ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg1 = " does not implement interface method onStopNestedScroll";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "ViewParentCompat";
                    api.io.sentry.android.core.w0.e(oA2, arg1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** requestSendAccessibilityEvent(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int requestSendAccessibilityEvent(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.ViewParent) arg1).requestSendAccessibilityEvent(arg2, arg3);
        return iA0;
    }
}
