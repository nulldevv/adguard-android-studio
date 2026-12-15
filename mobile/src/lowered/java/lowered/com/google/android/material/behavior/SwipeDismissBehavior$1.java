package lowered.com.google.android.material.behavior;

/** SwipeDismissBehavior.java (com.google.android.material.behavior.SwipeDismissBehavior$1) */
public final class SwipeDismissBehavior$1 {
    public static final int INVALID_POINTER_ID = -1;
    public int activePointerId;
    public int originalCapturedViewLeft;
    /** Lcom/google/android/material/behavior/SwipeDismissBehavior; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/behavior/SwipeDismissBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0 = arg1;
        ((api.androidx.customview.widget.ViewDragHelper$Callback) self).$init();
        iA1 = -1;
        ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).activePointerId = iA1;
        return;
    }

    /** shouldDismiss(Landroid/view/View;F)Z */
    public static int shouldDismiss(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 20; continue; }
                case 1:
                    iA1 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    if (iA1 != i3) { block = 3; continue; }
                case 2:
                    iA1 = i3;
                    block = 4; continue;
                case 3:
                    iA1 = i2;
                case 4:
                    o4 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    i4 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) o4).swipeDirection;
                    i5 = 2;
                    if (i4 != i5) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    if (i4 != 0) { block = 13; continue; }
                case 7:
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (iA1 >= 0) { block = 12; continue; }
                case 9:
                    i2 = i3;
                    block = 12; continue;
                case 10:
                    if (i1 <= 0) { block = 12; continue; }
                case 11:
                    block = 9; continue;
                case 12:
                    return i2;
                case 13:
                    if (i4 != i3) { block = 19; continue; }
                case 14:
                    if (iA1 == 0) { block = 17; continue; }
                case 15:
                    if (i1 <= 0) { block = 19; continue; }
                case 16:
                    i2 = i3;
                    block = 19; continue;
                case 17:
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (iA1 >= 0) { block = 19; continue; }
                case 18:
                    block = 16; continue;
                case 19:
                    return i2;
                case 20:
                    bits2 = ((api.android.view.View) arg1).getLeft();
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    bits2 = bits2 - i0;
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.behavior.SwipeDismissBehavior) o0).dragDismissThreshold);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    iA1 = api.java.lang.Math.round(Float.intBitsToFloat(iA1));
                    bits2 = api.java.lang.Math.abs(bits2);
                    if (bits2 < iA1) { block = 22; continue; }
                case 21:
                    i2 = i3;
                case 22:
                    return i2;
            }
        }
    }

    /** clampViewPositionHorizontal(Landroid/view/View;II)I */
    public static int clampViewPositionHorizontal(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    i0 = 1;
                    if (arg3 != i0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                    block = 3; continue;
                case 2:
                    arg3 = 0;
                    oA3 = null;
                case 3:
                    o1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    i1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) o1).swipeDirection;
                    if (i1 != 0) { block = 8; continue; }
                case 4:
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg3 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    arg3 = arg3 - iA1;
                    iA1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    block = 13; continue;
                case 6:
                    arg3 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    iA1 = ((api.android.view.View) arg1).getWidth();
                case 7:
                    iA1 = iA1 + arg3;
                    block = 13; continue;
                case 8:
                    if (i1 != i0) { block = 12; continue; }
                case 9:
                    if (arg3 == 0) { block = 11; continue; }
                case 10:
                    arg3 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    block = 7; continue;
                case 11:
                    arg3 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    arg3 = arg3 - iA1;
                    iA1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    block = 13; continue;
                case 12:
                    arg3 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    i0 = ((api.android.view.View) arg1).getWidth();
                    arg3 = arg3 - i0;
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    iA1 = iA1 + i0;
                case 13:
                    iA1 = api.com.google.android.material.behavior.SwipeDismissBehavior.clamp(arg3, arg2, iA1);
                    return iA1;
            }
        }
    }

    /** clampViewPositionVertical(Landroid/view/View;II)I */
    public static int clampViewPositionVertical(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getTop();
        return iA1;
    }

    /** getViewHorizontalDragRange(Landroid/view/View;)I */
    public static int getViewHorizontalDragRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getWidth();
        return iA1;
    }

    /** onViewCaptured(Landroid/view/View;I)V */
    public static void onViewCaptured(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).activePointerId = arg2;
                    arg2 = ((api.android.view.View) arg1).getLeft();
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft = arg2;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    i0 = 1;
                    api.com.google.android.material.behavior.SwipeDismissBehavior.access$002(oA2, i0);
                    ((api.android.view.ViewParent) arg1).requestDisallowInterceptTouchEvent(i0);
                    arg1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    arg2 = 0;
                    oA2 = null;
                    api.com.google.android.material.behavior.SwipeDismissBehavior.access$002(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** onViewDragStateChanged(I)V */
    public static void onViewDragStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    o0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) o0).listener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener) o0).onDragStateChanged(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onViewPositionChanged(Landroid/view/View;IIII)V */
    public static void onViewPositionChanged(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.android.view.View) arg1).getWidth();
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    oA4 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    arg4 = Float.floatToRawIntBits(((api.com.google.android.material.behavior.SwipeDismissBehavior) oA4).alphaStartSwipeDistance);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(arg4));
                    arg4 = ((api.android.view.View) arg1).getWidth();
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    oA5 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    arg5 = Float.floatToRawIntBits(((api.com.google.android.material.behavior.SwipeDismissBehavior) oA5).alphaEndSwipeDistance);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) * Float.intBitsToFloat(arg5));
                    arg5 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    arg2 = arg2 - arg5;
                    arg2 = api.java.lang.Math.abs(arg2);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg5 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3));
                    i0 = 0x3f800000;
                    if (arg5 > 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    block = 5; continue;
                case 2:
                    arg5 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg4));
                    i1 = 0;
                    o1 = null;
                    if (arg5 < 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i1));
                    block = 5; continue;
                case 4:
                    arg2 = Float.floatToRawIntBits(api.com.google.android.material.behavior.SwipeDismissBehavior.fraction(Float.intBitsToFloat(arg3), Float.intBitsToFloat(arg4), Float.intBitsToFloat(arg2)));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(arg2));
                    arg2 = Float.floatToRawIntBits(api.com.google.android.material.behavior.SwipeDismissBehavior.clamp(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg2), Float.intBitsToFloat(i0)));
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(arg2));
                case 5:
                    return;
            }
        }
    }

    /** onViewReleased(Landroid/view/View;FF)V */
    public static void onViewReleased(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits3 = -1;
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).activePointerId = bits3;
                    bits3 = ((api.android.view.View) arg1).getWidth();
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).shouldDismiss(arg1, Float.intBitsToFloat(bits2));
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 < 0) { block = 5; continue; }
                case 2:
                    bits2 = ((api.android.view.View) arg1).getLeft();
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    if (bits2 >= i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = i0 + bits3;
                    block = 6; continue;
                case 5:
                    bits2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    i0 = bits2 - bits3;
                case 6:
                    bits2 = 1;
                    block = 8; continue;
                case 7:
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).originalCapturedViewLeft;
                    bits2 = 0;
                    oA2 = null;
                case 8:
                    oA3 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    oA3 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) oA3).viewDragHelper;
                    i1 = ((api.android.view.View) arg1).getTop();
                    bits3 = ((api.androidx.customview.widget.ViewDragHelper) oA3).settleCapturedViewAt(i0, i1);
                    if (bits3 == 0) { block = 10; continue; }
                case 9:
                    oA3 = api.com.google.android.material.behavior.SwipeDismissBehavior$SettleRunnable.$allocate();
                    o0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior$SettleRunnable) oA3).$init(o0, arg1, bits2);
                    api.androidx.core.view.ViewCompat.postOnAnimation(arg1, oA3);
                    block = 13; continue;
                case 10:
                    if (bits2 == 0) { block = 13; continue; }
                case 11:
                    oA2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    oA2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) oA2).listener;
                    if (oA2 == null) { block = 13; continue; }
                case 12:
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener) oA2).onDismiss(arg1);
                case 13:
                    return;
            }
        }
    }

    /** tryCaptureView(Landroid/view/View;I)Z */
    public static int tryCaptureView(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).activePointerId;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    if (i0 != arg2) { block = 4; continue; }
                case 2:
                    oA2 = ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) self).this$0;
                    iA1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) oA2).canSwipeDismissView(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }
}
