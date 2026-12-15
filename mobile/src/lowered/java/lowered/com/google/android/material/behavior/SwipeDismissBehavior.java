package lowered.com.google.android.material.behavior;

/** SwipeDismissBehavior.java (com.google.android.material.behavior.SwipeDismissBehavior) */
public final class SwipeDismissBehavior {
    public static final float DEFAULT_ALPHA_END_DISTANCE = 0x1.0000000000000p-1f;
    public static final float DEFAULT_ALPHA_START_DISTANCE = 0x0.0p+0f;
    public static final float DEFAULT_DRAG_DISMISS_THRESHOLD = 0x1.0000000000000p-1f;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    public static final int SWIPE_DIRECTION_ANY = 2;
    public static final int SWIPE_DIRECTION_END_TO_START = 1;
    public static int SWIPE_DIRECTION_START_TO_END;
    public float alphaEndSwipeDistance;
    public float alphaStartSwipeDistance;
    /** Landroidx/customview/widget/ViewDragHelper$Callback; */
    public Object dragCallback;
    public float dragDismissThreshold;
    public boolean interceptingEvents;
    /** Lcom/google/android/material/behavior/SwipeDismissBehavior$OnDismissListener; */
    public Object listener;
    public boolean requestingDisallowInterceptTouchEvent;
    public float sensitivity;
    public boolean sensitivitySet;
    public int swipeDirection;
    /** Landroidx/customview/widget/ViewDragHelper; */
    public Object viewDragHelper;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).sensitivity = Float.intBitsToFloat(i0);
        i1 = 2;
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).swipeDirection = i1;
        i1 = 0x3f000000;
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).dragDismissThreshold = Float.intBitsToFloat(i1);
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).alphaStartSwipeDistance = Float.intBitsToFloat(i0);
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).alphaEndSwipeDistance = Float.intBitsToFloat(i1);
        o0 = api.com.google.android.material.behavior.SwipeDismissBehavior$1.$allocate();
        ((api.com.google.android.material.behavior.SwipeDismissBehavior$1) o0).$init(self);
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).dragCallback = o0;
        return;
    }

    /** access$002(Lcom/google/android/material/behavior/SwipeDismissBehavior;Z)Z */
    public static int access$002(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) arg1).requestingDisallowInterceptTouchEvent = arg2;
        return arg2;
    }

    /** clamp(FFF)F */
    public static float clamp(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1)));
        bits0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits2)));
        return Float.intBitsToFloat(bits0);
    }

    /** clamp(III)I */
    public static int clamp$2(int arg1, int arg2, int arg3) throws Throwable {
        arg1 = api.java.lang.Math.max(arg1, arg2);
        arg1 = api.java.lang.Math.min(arg1, arg3);
        return arg1;
    }

    /** ensureViewDragHelper(Landroid/view/ViewGroup;)V */
    public static void ensureViewDragHelper(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).viewDragHelper;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).sensitivitySet;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.behavior.SwipeDismissBehavior) self).sensitivity);
                    o1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).dragCallback;
                    arg1 = api.androidx.customview.widget.ViewDragHelper.create(arg1, Float.intBitsToFloat(i0), o1);
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).dragCallback;
                    arg1 = api.androidx.customview.widget.ViewDragHelper.create(arg1, o0);
                case 4:
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).viewDragHelper = arg1;
                case 5:
                    return;
            }
        }
    }

    /** fraction(FFF)F */
    public static float fraction(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits0));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits0));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(bits1));
        return Float.intBitsToFloat(bits2);
    }

    /** updateAccessibilityActions(Landroid/view/View;)V */
    public static void updateAccessibilityActions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x100000;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, i0);
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).canSwipeDismissView(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_DISMISS;
                    o1 = api.com.google.android.material.behavior.SwipeDismissBehavior$2.$allocate();
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior$2) o1).$init(self);
                    i2 = 0;
                    o2 = null;
                    api.androidx.core.view.ViewCompat.replaceAccessibilityAction(arg1, o0, o2, o1);
                case 2:
                    return;
            }
        }
    }

    /** canSwipeDismissView(Landroid/view/View;)Z */
    public static int canSwipeDismissView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** getDragState()I */
    public static int getDragState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).viewDragHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) o0).getViewDragState();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getListener()Lcom/google/android/material/behavior/SwipeDismissBehavior$OnDismissListener; */
    public static Object getListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).listener;
        return o0;
    }

    /** onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).interceptingEvents;
                    i1 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    if (i1 == i2) { block = 4; continue; }
                case 2:
                    iA2 = 3;
                    if (i1 == iA2) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).interceptingEvents = i3;
                    block = 6; continue;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getX());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).isPointInChildBounds(arg2, i0, i1);
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).interceptingEvents = i0;
                case 6:
                    if (i0 == 0) { block = 12; continue; }
                case 7:
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).ensureViewDragHelper(arg1);
                    iA1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).requestingDisallowInterceptTouchEvent;
                    if (iA1 != 0) { block = 10; continue; }
                case 8:
                    arg1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).viewDragHelper;
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) arg1).shouldInterceptTouchEvent(arg3);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i2 = i3;
                case 11:
                    return i2;
                case 12:
                    return i3;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onLayoutChild(arg1, arg2, arg3);
                    arg3 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(arg2);
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg2, arg3);
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).updateAccessibilityActions(arg2);
                case 2:
                    return iA1;
            }
        }
    }

    /** onTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).viewDragHelper;
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).requestingDisallowInterceptTouchEvent;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    iA2 = 3;
                    if (iA1 == iA2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).viewDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) arg1).processTouchEvent(arg3);
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setDragDismissDistance(F)V */
    public static void setDragDismissDistance(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0x3f800000;
        bits1 = Float.floatToRawIntBits(api.com.google.android.material.behavior.SwipeDismissBehavior.clamp(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1)));
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).dragDismissThreshold = Float.intBitsToFloat(bits1);
        return;
    }

    /** setEndAlphaSwipeDistance(F)V */
    public static void setEndAlphaSwipeDistance(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0x3f800000;
        bits1 = Float.floatToRawIntBits(api.com.google.android.material.behavior.SwipeDismissBehavior.clamp(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1)));
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).alphaEndSwipeDistance = Float.intBitsToFloat(bits1);
        return;
    }

    /** setListener(Lcom/google/android/material/behavior/SwipeDismissBehavior$OnDismissListener;)V */
    public static void setListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).listener = arg1;
        return;
    }

    /** setSensitivity(F)V */
    public static void setSensitivity(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).sensitivity = Float.intBitsToFloat(bits1);
        bits1 = 1;
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).sensitivitySet = bits1;
        return;
    }

    /** setStartAlphaSwipeDistance(F)V */
    public static void setStartAlphaSwipeDistance(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0x3f800000;
        bits1 = Float.floatToRawIntBits(api.com.google.android.material.behavior.SwipeDismissBehavior.clamp(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1)));
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).alphaStartSwipeDistance = Float.intBitsToFloat(bits1);
        return;
    }

    /** setSwipeDirection(I)V */
    public static void setSwipeDirection(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.behavior.SwipeDismissBehavior) self).swipeDirection = arg1;
        return;
    }
}
