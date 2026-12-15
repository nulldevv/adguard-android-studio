package lowered.com.google.android.material.appbar;

/** HeaderBehavior.java (com.google.android.material.appbar.HeaderBehavior) */
public final class HeaderBehavior {
    public static final int INVALID_POINTER = -1;
    public int activePointerId;
    /** Ljava/lang/Runnable; */
    public Object flingRunnable;
    public boolean isBeingDragged;
    public int lastMotionY;
    /** Landroid/widget/OverScroller; */
    public Object scroller;
    public int touchSlop;
    /** Landroid/view/VelocityTracker; */
    public Object velocityTracker;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$init();
        i0 = -1;
        ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId = i0;
        ((api.com.google.android.material.appbar.HeaderBehavior) self).touchSlop = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$init(arg1, arg2);
        iA1 = -1;
        ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId = iA1;
        ((api.com.google.android.material.appbar.HeaderBehavior) self).touchSlop = iA1;
        return;
    }

    /** ensureVelocityTracker()V */
    public static void ensureVelocityTracker(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker = o0;
                case 2:
                    return;
            }
        }
    }

    /** canDragView(Landroid/view/View;)Z */
    public static int canDragView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** fling(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;IIF)Z */
    public static int fling(Object self, Object arg1, Object arg2, int arg3, int arg4, float arg5) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = ((api.com.google.android.material.appbar.HeaderBehavior) o0).flingRunnable;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg2).removeCallbacks(o2);
                    i2 = 0;
                    o2 = null;
                    ((api.com.google.android.material.appbar.HeaderBehavior) o0).flingRunnable = o2;
                case 2:
                    o2 = ((api.com.google.android.material.appbar.HeaderBehavior) o0).scroller;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = api.android.widget.OverScroller.$allocate();
                    o3 = ((api.android.view.View) arg2).getContext();
                    ((api.android.widget.OverScroller) o2).$init(o3);
                    ((api.com.google.android.material.appbar.HeaderBehavior) o0).scroller = o2;
                case 4:
                    o4 = ((api.com.google.android.material.appbar.HeaderBehavior) o0).scroller;
                    i6 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
                    i8 = api.java.lang.Math.round(Float.intBitsToFloat(bits5));
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    i11 = arg3;
                    i12 = arg4;
                    ((api.android.widget.OverScroller) o4).fling(i5, i6, i7, i8, i9, i10, i11, i12);
                    o2 = ((api.com.google.android.material.appbar.HeaderBehavior) o0).scroller;
                    i2 = ((api.android.widget.OverScroller) o2).computeScrollOffset();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.com.google.android.material.appbar.HeaderBehavior$FlingRunnable.$allocate();
                    o3 = arg1;
                    ((api.com.google.android.material.appbar.HeaderBehavior$FlingRunnable) o2).$init(self, arg1, arg2);
                    ((api.com.google.android.material.appbar.HeaderBehavior) o0).flingRunnable = o2;
                    api.androidx.core.view.ViewCompat.postOnAnimation(arg2, o2);
                    i1 = 1;
                    return i1;
                case 6:
                    o3 = arg1;
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).onFlingFinished(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    return i1;
            }
        }
    }

    /** getMaxDragOffset(Landroid/view/View;)I */
    public static int getMaxDragOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getHeight();
        iA1 = -iA1;
        return iA1;
    }

    /** getScrollRangeForDragFling(Landroid/view/View;)I */
    public static int getScrollRangeForDragFling(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getHeight();
        return iA1;
    }

    /** getTopBottomOffsetForScrollingSibling()I */
    public static int getTopBottomOffsetForScrollingSibling(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
        return i0;
    }

    /** onFlingFinished(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)V */
    public static void onFlingFinished(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).touchSlop;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getContext();
                    o0 = api.android.view.ViewConfiguration.get(o0);
                    i0 = ((api.android.view.ViewConfiguration) o0).getScaledTouchSlop();
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).touchSlop = i0;
                case 2:
                    i0 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    i1 = 2;
                    i2 = 1;
                    i3 = -1;
                    i4 = 0;
                    o4 = null;
                    if (i0 != i1) { block = 10; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).isBeingDragged;
                    if (i0 == 0) { block = 10; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId;
                    if (i0 != i3) { block = 6; continue; }
                case 5:
                    return i4;
                case 6:
                    i0 = ((api.android.view.MotionEvent) arg3).findPointerIndex(i0);
                    if (i0 != i3) { block = 8; continue; }
                case 7:
                    return i4;
                case 8:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY(i0));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = ((api.com.google.android.material.appbar.HeaderBehavior) self).lastMotionY;
                    i1 = i0 - i1;
                    i1 = api.java.lang.Math.abs(i1);
                    i5 = ((api.com.google.android.material.appbar.HeaderBehavior) self).touchSlop;
                    if (i1 <= i5) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).lastMotionY = i0;
                    return i2;
                case 10:
                    i0 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    if (i0 != 0) { block = 19; continue; }
                case 11:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId = i3;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getX());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i3 = ((api.com.google.android.material.appbar.HeaderBehavior) self).canDragView(arg2);
                    if (i3 == 0) { block = 14; continue; }
                case 12:
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).isPointInChildBounds(arg2, i0, i1);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    iA1 = i2;
                    block = 15; continue;
                case 14:
                    iA1 = i4;
                case 15:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).isBeingDragged = iA1;
                    if (iA1 == 0) { block = 19; continue; }
                case 16:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).lastMotionY = i1;
                    iA1 = ((api.android.view.MotionEvent) arg3).getPointerId(i4);
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId = iA1;
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).ensureVelocityTracker();
                    arg1 = ((api.com.google.android.material.appbar.HeaderBehavior) self).scroller;
                    if (arg1 == null) { block = 19; continue; }
                case 17:
                    iA1 = ((api.android.widget.OverScroller) arg1).isFinished();
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.google.android.material.appbar.HeaderBehavior) self).scroller;
                    ((api.android.widget.OverScroller) arg1).abortAnimation();
                    return i2;
                case 19:
                    arg1 = ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker;
                    if (arg1 == null) { block = 21; continue; }
                case 20:
                    ((api.android.view.VelocityTracker) arg1).addMovement(arg3);
                case 21:
                    return i4;
            }
        }
    }

    /** onTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    i1 = -1;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i2) { block = 13; continue; }
                case 1:
                    i4 = 2;
                    if (i0 == i4) { block = 9; continue; }
                case 2:
                    iA1 = 3;
                    if (i0 == iA1) { block = 15; continue; }
                case 3:
                    iA1 = 6;
                    if (i0 == iA1) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    iA1 = ((api.android.view.MotionEvent) arg3).getActionIndex();
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    iA1 = i2;
                    block = 8; continue;
                case 7:
                    iA1 = i3;
                case 8:
                    iA2 = ((api.android.view.MotionEvent) arg3).getPointerId(iA1);
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId = iA2;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY(iA1));
                    iA2 = 0x3f000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).lastMotionY = iA1;
                    block = 12; continue;
                case 9:
                    i0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId;
                    i0 = ((api.android.view.MotionEvent) arg3).findPointerIndex(i0);
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    return i3;
                case 11:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY(i0));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = ((api.com.google.android.material.appbar.HeaderBehavior) self).lastMotionY;
                    i7 = i1 - i0;
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).lastMotionY = i0;
                    i8 = ((api.com.google.android.material.appbar.HeaderBehavior) self).getMaxDragOffset(arg2);
                    i9 = 0;
                    o9 = null;
                    o4 = self;
                    o5 = arg1;
                    o6 = arg2;
                    ((api.com.google.android.material.appbar.HeaderBehavior) o4).scroll(o5, o6, i7, i8, i9);
                case 12:
                    iA1 = i3;
                    block = 18; continue;
                case 13:
                    o0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.android.view.VelocityTracker) o0).addMovement(arg3);
                    o0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker;
                    i4 = 1000;
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i4);
                    o0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker;
                    i4 = ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId;
                    i10 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getYVelocity(i4));
                    i0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).getScrollRangeForDragFling(arg2);
                    i8 = -i0;
                    i9 = 0;
                    o9 = null;
                    o5 = self;
                    o6 = arg1;
                    o7 = arg2;
                    ((api.com.google.android.material.appbar.HeaderBehavior) o5).fling(o6, o7, i8, i9, Float.intBitsToFloat(i10));
                    iA1 = i2;
                    block = 16; continue;
                case 15:
                    iA1 = i3;
                case 16:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).isBeingDragged = i3;
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).activePointerId = i1;
                    arg2 = ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker;
                    if (arg2 == null) { block = 18; continue; }
                case 17:
                    ((api.android.view.VelocityTracker) arg2).recycle();
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker = arg2;
                case 18:
                    arg2 = ((api.com.google.android.material.appbar.HeaderBehavior) self).velocityTracker;
                    if (arg2 == null) { block = 20; continue; }
                case 19:
                    ((api.android.view.VelocityTracker) arg2).addMovement(arg3);
                case 20:
                    iA2 = ((api.com.google.android.material.appbar.HeaderBehavior) self).isBeingDragged;
                    if (iA2 != 0) { block = 24; continue; }
                case 21:
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i2 = i3;
                case 24:
                    return i2;
            }
        }
    }

    /** scroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;III)I */
    public static int scroll(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        i0 = ((api.com.google.android.material.appbar.HeaderBehavior) self).getTopBottomOffsetForScrollingSibling();
        i4 = i0 - arg3;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        i5 = arg4;
        i6 = arg5;
        iA1 = ((api.com.google.android.material.appbar.HeaderBehavior) o1).setHeaderTopBottomOffset(o2, o3, i4, i5, i6);
        return iA1;
    }

    /** setHeaderTopBottomOffset(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)I */
    public static int setHeaderTopBottomOffset(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        i4 = -2147483648;
        i5 = 0x7fffffff;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        iA1 = ((api.com.google.android.material.appbar.HeaderBehavior) o0).setHeaderTopBottomOffset(o1, o2, i3, i4, i5);
        return iA1;
    }

    /** setHeaderTopBottomOffset(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;III)I */
    public static int setHeaderTopBottomOffset$2(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
                    if (arg4 == 0) { block = 5; continue; }
                case 1:
                    if (iA1 < arg4) { block = 5; continue; }
                case 2:
                    if (iA1 > arg5) { block = 5; continue; }
                case 3:
                    iA2 = api.androidx.core.math.MathUtils.clamp(arg3, arg4, arg5);
                    if (iA1 == iA2) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).setTopAndBottomOffset(iA2);
                    iA1 = iA1 - iA2;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }
}
