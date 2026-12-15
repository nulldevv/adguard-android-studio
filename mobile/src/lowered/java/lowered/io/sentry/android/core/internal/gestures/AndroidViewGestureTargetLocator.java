package lowered.io.sentry.android.core.internal.gestures;

/** AndroidViewGestureTargetLocator.java (io.sentry.android.core.internal.gestures.a) */
public final class AndroidViewGestureTargetLocator {
    public boolean a;
    /** [I */
    public int[] b;

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 2;
        o0 = new int[i0];
        ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) self).b = o0;
        ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) self).a = arg1;
        return;
    }

    /** c(Landroid/view/View;Z)Z */
    public static int c(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    oA1 = api.androidx.core.view.ScrollingView.class;
                    iA0 = ((api.java.lang.Class) oA1).isAssignableFrom(arg1);
                    return iA0;
            }
        }
    }

    /** d(Landroid/view/View;Z)Z */
    public static int d(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator.c(arg1, arg2);
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = api.android.widget.AbsListView.class;
                    arg2 = ((api.java.lang.Class) o0).isAssignableFrom(oA1);
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = api.android.widget.ScrollView.class;
                    arg2 = ((api.java.lang.Class) o0).isAssignableFrom(oA1);
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.android.view.View) arg1).getVisibility();
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** e(Landroid/view/View;)Z */
    public static int e(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isClickable();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.view.View) arg1).getVisibility();
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** a(Ljava/lang/Object;FFLio/sentry/internal/gestures/b$a;)Lio/sentry/internal/gestures/b; */
    public static Object a(Object self, Object arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    bits2 = ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) self).f(arg1, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (bits2 == 0) { block = 9; continue; }
                case 3:
                    oA2 = api.io.sentry.internal.gestures.UiElement$a.CLICKABLE;
                    if (arg4 != oA2) { block = 6; continue; }
                case 4:
                    bits2 = api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator.e(arg1);
                    if (bits2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) self).b(arg1);
                    return arg1;
                case 6:
                    oA2 = api.io.sentry.internal.gestures.UiElement$a.SCROLLABLE;
                    if (arg4 != oA2) { block = 9; continue; }
                case 7:
                    bits2 = ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) self).a;
                    bits2 = api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator.d(arg1, bits2);
                    if (bits2 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) self).b(arg1);
                    return arg1;
                case 9:
                    return o1;
            }
        }
    }

    /** b(Landroid/view/View;)Lio/sentry/internal/gestures/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o3 = api.io.sentry.android.core.internal.gestures.ViewUtils.b(arg1);
                        o2 = api.io.sentry.android.core.internal.util.ClassUtil.a(arg1);
                        o6 = api.io.sentry.internal.gestures.UiElement.$allocate();
                        o5 = "old_view_system";
                        i4 = 0;
                        o4 = null;
                        o0 = o6;
                        o1 = arg1;
                        ((api.io.sentry.internal.gestures.UiElement) o0).$init(o1, o2, o3, o4, o5);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o6;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f(Landroid/view/View;FF)Z */
    public static int f(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) self).b;
                    ((api.android.view.View) arg1).getLocationOnScreen(o0);
                    o0 = ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) self).b;
                    i1 = 0;
                    o1 = null;
                    i2 = ((int[]) o0)[i1];
                    i3 = 1;
                    i0 = ((int[]) o0)[i3];
                    i4 = ((api.android.view.View) arg1).getWidth();
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    i5 = Float.floatToRawIntBits((float) i2);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i5));
                    if (i5 < 0) { block = 5; continue; }
                case 1:
                    i2 = i2 + i4;
                    i2 = Float.floatToRawIntBits((float) i2);
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i2));
                    if (bits2 > 0) { block = 5; continue; }
                case 2:
                    bits2 = Float.floatToRawIntBits((float) i0);
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits2));
                    if (bits2 < 0) { block = 5; continue; }
                case 3:
                    i0 = i0 + iA1;
                    iA1 = Float.floatToRawIntBits((float) i0);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(iA1));
                    if (iA1 > 0) { block = 5; continue; }
                case 4:
                    i1 = i3;
                case 5:
                    return i1;
            }
        }
    }
}
