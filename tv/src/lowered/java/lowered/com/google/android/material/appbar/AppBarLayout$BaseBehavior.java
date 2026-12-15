package lowered.com.google.android.material.appbar;

/** AppBarLayout.java (com.google.android.material.appbar.AppBarLayout$BaseBehavior) */
public final class AppBarLayout$BaseBehavior {
    public static final double EXPAND_BY_KEY_EVENT_THRESHOLD_PERCENTAGE = 0x1.999999999999ap-4d;
    public static final int MAX_OFFSET_ANIMATION_DURATION = 600;
    public boolean coordinatorLayoutA11yScrollable;
    /** Ljava/lang/ref/WeakReference; */
    public Object lastNestedScrollingChildRef;
    public int lastStartedType;
    /** Landroid/animation/ValueAnimator; */
    public Object offsetAnimator;
    public int offsetDelta;
    /** Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$BaseDragCallback; */
    public Object onDragCallback;
    /** Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$SavedState; */
    public Object savedState;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.android.material.appbar.HeaderBehavior) self).$init();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.appbar.HeaderBehavior) self).$init(arg1, arg2);
        return;
    }

    /** a(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;Landroid/view/KeyEvent;)Z */
    public static int a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) arg1).lambda$onLayoutChild$0(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** access$000(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;)Z */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) arg1).coordinatorLayoutA11yScrollable;
        return iA0;
    }

    /** access$100(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) arg1).offsetDelta;
        return iA0;
    }

    /** addAccessibilityScrollActions(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;)Z */
    public static int addAccessibilityScrollActions(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getTopBottomOffsetForScrollingSibling();
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTotalScrollRange();
                    i1 = -i1;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_FORWARD;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).addActionToExpand(arg1, arg2, o0, i3);
                    i3 = i2;
                case 2:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getTopBottomOffsetForScrollingSibling();
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    i0 = -1;
                    i0 = ((api.android.view.View) arg3).canScrollVertically(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getDownNestedPreScrollRange();
                    i9 = -i0;
                    if (i9 == 0) { block = 7; continue; }
                case 5:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_BACKWARD;
                    o1 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$3.$allocate();
                    o4 = o1;
                    o5 = self;
                    o6 = arg1;
                    o7 = arg2;
                    o8 = arg3;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$3) o4).$init(o5, o6, o7, o8, i9);
                    iA2 = 0;
                    arg2 = null;
                    api.androidx.core.view.ViewCompat.replaceAccessibilityAction(arg1, o0, arg2, o1);
                    block = 8; continue;
                case 6:
                    arg3 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_BACKWARD;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).addActionToExpand(arg1, arg2, arg3, i2);
                    block = 8; continue;
                case 7:
                    i2 = i3;
                case 8:
                    return i2;
            }
        }
    }

    /** addActionToExpand(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$AccessibilityActionCompat;Z)V */
    public static void addActionToExpand(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$4.$allocate();
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$4) o0).$init(self, arg2, arg4);
        iA2 = 0;
        arg2 = null;
        api.androidx.core.view.ViewCompat.replaceAccessibilityAction(arg1, arg3, arg2, o0);
        return;
    }

    /** animateOffsetTo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;IF)V */
    public static void animateOffsetTo(Object self, Object arg1, Object arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getTopBottomOffsetForScrollingSibling();
                    i0 = i0 - arg3;
                    i0 = api.java.lang.Math.abs(i0);
                    bits4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits4)));
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(bits4));
                    bits4 = 0x447a0000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits4));
                    bits4 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    bits4 = bits4 * 3;
                    block = 3; continue;
                case 2:
                    bits4 = Float.floatToRawIntBits((float) i0);
                    i0 = ((api.android.view.View) arg2).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(i0));
                    i0 = 0x3f800000;
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) + Float.intBitsToFloat(i0));
                    i0 = 0x43160000;
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(i0));
                    bits4 = (int) Float.intBitsToFloat(bits4);
                case 3:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).animateOffsetWithDuration(arg1, arg2, arg3, bits4);
                    return;
            }
        }
    }

    /** animateOffsetWithDuration(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;II)V */
    public static void animateOffsetWithDuration(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getTopBottomOffsetForScrollingSibling();
                    if (i0 != arg3) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    iA1 = ((api.android.animation.ValueAnimator) arg1).isRunning();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    ((api.android.animation.ValueAnimator) arg1).cancel();
                case 4:
                    return;
                case 5:
                    o1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.android.animation.ValueAnimator.$allocate();
                    ((api.android.animation.ValueAnimator) o1).$init();
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator = o1;
                    o2 = api.com.google.android.material.animation.AnimationUtils.DECELERATE_INTERPOLATOR;
                    ((api.android.animation.ValueAnimator) o1).setInterpolator(o2);
                    o1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    o2 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$1.$allocate();
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$1) o2).$init(self, arg1, arg2);
                    ((api.android.animation.ValueAnimator) o1).addUpdateListener(o2);
                    block = 8; continue;
                case 7:
                    ((api.android.animation.ValueAnimator) o1).cancel();
                case 8:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    iA2 = 600;
                    iA2 = api.java.lang.Math.min(arg4, iA2);
                    l1 = (long) iA2;
                    ((api.android.animation.ValueAnimator) arg1).setDuration(l1);
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    arg2 = new int[] {i0, arg3};
                    ((api.android.animation.ValueAnimator) arg1).setIntValues(arg2);
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    ((api.android.animation.ValueAnimator) arg1).start();
                    return;
            }
        }
    }

    /** calculateSnapOffset(III)I */
    public static int calculateSnapOffset(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + arg3;
                    i0 = i0 / 2;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = arg3;
                case 3:
                    return arg2;
            }
        }
    }

    /** canScrollChildren(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;)Z */
    public static int canScrollChildren(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).hasScrollableChildren();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    iA3 = ((api.android.view.View) arg3).getHeight();
                    iA1 = iA1 - iA3;
                    iA2 = ((api.android.view.View) arg2).getHeight();
                    if (iA1 > iA2) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** checkFlag(II)Z */
    public static int checkFlag(int arg1, int arg2) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & arg2;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** childrenHaveScrollFlags(Lcom/google/android/material/appbar/AppBarLayout;)Z */
    public static int childrenHaveScrollFlags(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    o3 = ((api.android.view.View) o3).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i3 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o3).scrollFlags;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** controlExpansionOnKeyPress(Landroid/view/KeyEvent;Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;)V */
    public static void controlExpansionOnKeyPress(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.KeyEvent) arg1).getAction();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.KeyEvent) arg1).getAction();
                    if (i0 != i1) { block = 13; continue; }
                case 2:
                    iA1 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    i0 = 19;
                    if (iA1 == i0) { block = 11; continue; }
                case 3:
                    i0 = 280;
                    if (iA1 == i0) { block = 11; continue; }
                case 4:
                    i0 = 92;
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    i0 = 20;
                    if (iA1 == i0) { block = 9; continue; }
                case 7:
                    i0 = 281;
                    if (iA1 == i0) { block = 9; continue; }
                case 8:
                    i0 = 93;
                    if (iA1 != i0) { block = 13; continue; }
                case 9:
                    iA1 = ((api.android.view.View) arg2).getScrollY();
                    if (iA1 <= 0) { block = 13; continue; }
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout) arg3).setExpanded(iA1);
                    block = 13; continue;
                case 11:
                    iA1 = ((api.android.view.View) arg2).getScrollY();
                    l2 = Double.doubleToRawLongBits((double) iA1);
                    iA1 = ((api.android.view.View) arg2).getMeasuredHeight();
                    lA1 = Double.doubleToRawLongBits((double) iA1);
                    l4 = 4591870180066957722L;
                    lA1 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA1) * Double.longBitsToDouble(l4));
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(lA1));
                    if (iA1 >= 0) { block = 13; continue; }
                case 12:
                    ((api.com.google.android.material.appbar.AppBarLayout) arg3).setExpanded(i1);
                case 13:
                    return;
            }
        }
    }

    /** findFirstScrollingChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Landroid/view/View; */
    public static Object findFirstScrollingChild(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    i3 = (o2 instanceof api.androidx.core.view.NestedScrollingChild ? 1 : 0);
                    if (i3 != 0) { block = 7; continue; }
                case 3:
                    i3 = (o2 instanceof api.android.widget.AbsListView ? 1 : 0);
                    if (i3 != 0) { block = 7; continue; }
                case 4:
                    i3 = (o2 instanceof api.android.widget.ScrollView ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return o2;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getAppBarChildOnOffset(Lcom/google/android/material/appbar/AppBarLayout;I)Landroid/view/View; */
    public static Object getAppBarChildOnOffset(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.java.lang.Math.abs(arg2);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    i3 = ((api.android.view.View) o2).getTop();
                    if (arg2 < i3) { block = 5; continue; }
                case 3:
                    i3 = ((api.android.view.View) o2).getBottom();
                    if (arg2 > i3) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getChildIndexOnOffset(Lcom/google/android/material/appbar/AppBarLayout;I)I */
    public static int getChildIndexOnOffset(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    i3 = ((api.android.view.View) o2).getTop();
                    i4 = ((api.android.view.View) o2).getBottom();
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i5 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o2).getScrollFlags();
                    i6 = 32;
                    i5 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.checkFlag(i5, i6);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i5 = ((api.android.widget.LinearLayout$LayoutParams) o2).topMargin;
                    i3 = i3 - i5;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o2).bottomMargin;
                    i4 = i4 + i2;
                case 4:
                    i2 = -arg2;
                    if (i3 > i2) { block = 7; continue; }
                case 5:
                    if (i4 < i2) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** getChildWithScrollingBehavior(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Landroid/view/View; */
    public static Object getChildWithScrollingBehavior(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).getBehavior();
                    i3 = (o3 instanceof api.com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** interpolateOffset(Lcom/google/android/material/appbar/AppBarLayout;I)I */
    public static int interpolateOffset(Object self, Object arg1, int arg2) throws Throwable {
        Object o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Math.abs(arg2);
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 13; continue; }
                case 2:
                    o4 = ((api.android.view.ViewGroup) arg1).getChildAt(i3);
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    o6 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o5).getScrollInterpolator();
                    i7 = ((api.android.view.View) o4).getTop();
                    if (i0 < i7) { block = 12; continue; }
                case 3:
                    i7 = ((api.android.view.View) o4).getBottom();
                    if (i0 > i7) { block = 12; continue; }
                case 4:
                    if (o6 == null) { block = 13; continue; }
                case 5:
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o5).getScrollFlags();
                    i3 = i1 & 1;
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    i2 = ((api.android.view.View) o4).getHeight();
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o5).topMargin;
                    i2 = i2 + i3;
                    i3 = ((api.android.widget.LinearLayout$LayoutParams) o5).bottomMargin;
                    i2 = i2 + i3;
                    i1 = i1 & 2;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = api.androidx.core.view.ViewCompat.getMinimumHeight(o4);
                    i2 = i2 - i1;
                case 8:
                    i1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o4);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg1).getTopInset();
                    i2 = i2 - iA1;
                case 10:
                    if (i2 <= 0) { block = 13; continue; }
                case 11:
                    iA1 = ((api.android.view.View) o4).getTop();
                    i0 = i0 - iA1;
                    iA1 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(iA1));
                    i0 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o6).getInterpolation(Float.intBitsToFloat(i0)));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    iA1 = api.java.lang.Math.round(Float.intBitsToFloat(iA1));
                    arg2 = api.java.lang.Integer.signum(arg2);
                    i0 = ((api.android.view.View) o4).getTop();
                    i0 = i0 + iA1;
                    arg2 = arg2 * i0;
                    return arg2;
                case 12:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 13:
                    return arg2;
            }
        }
    }

    /** lambda$onLayoutChild$0(Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;Landroid/view/KeyEvent;)Z */
    public static int lambda$onLayoutChild$0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).controlExpansionOnKeyPress(arg4, arg1, arg2);
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** lambda$onLayoutChild$1(Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;ILandroid/view/KeyEvent;)Z */
    public static int lambda$onLayoutChild$1(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).controlExpansionOnKeyPress(arg5, arg1, arg2);
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** shouldJumpElevationState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;)Z */
    public static int shouldJumpElevationState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).getDependents(arg2);
                    iA2 = ((api.java.util.List) arg1).size();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= iA2) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o2).getBehavior();
                    i3 = (o2 instanceof api.com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior.class);
                    iA1 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) o2).getOverlayTop();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** snapToChildIfNeeded(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;)V */
    public static void snapToChildIfNeeded(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTopInset();
                    i1 = ((api.android.view.View) arg2).getPaddingTop();
                    i0 = i0 + i1;
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getTopBottomOffsetForScrollingSibling();
                    i1 = i1 - i0;
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getChildIndexOnOffset(arg2, i1);
                    if (i2 < 0) { block = 15; continue; }
                case 1:
                    o3 = ((api.android.view.ViewGroup) arg2).getChildAt(i2);
                    o4 = ((api.android.view.View) o3).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i5 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o4).getScrollFlags();
                    i6 = i5 & 17;
                    i7 = 17;
                    if (i6 != i7) { block = 15; continue; }
                case 2:
                    i6 = ((api.android.view.View) o3).getTop();
                    i6 = -i6;
                    i7 = ((api.android.view.View) o3).getBottom();
                    i7 = -i7;
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    i2 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(arg2);
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    i2 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o3);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTopInset();
                    i6 = i6 - i2;
                case 6:
                    i2 = 2;
                    i2 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.checkFlag(i5, i2);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i2 = api.androidx.core.view.ViewCompat.getMinimumHeight(o3);
                    i7 = i7 + i2;
                    block = 12; continue;
                case 8:
                    i2 = 5;
                    i2 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.checkFlag(i5, i2);
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    i2 = api.androidx.core.view.ViewCompat.getMinimumHeight(o3);
                    i2 = i2 + i7;
                    if (i1 >= i2) { block = 11; continue; }
                case 10:
                    i6 = i2;
                    block = 12; continue;
                case 11:
                    i7 = i2;
                case 12:
                    i2 = 32;
                    i2 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.checkFlag(i5, i2);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o4).topMargin;
                    i6 = i6 + i2;
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o4).bottomMargin;
                    i7 = i7 - i2;
                case 14:
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).calculateSnapOffset(i1, i7, i6);
                    i1 = i1 + i0;
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTotalScrollRange();
                    i0 = -i0;
                    i2 = 0;
                    o2 = null;
                    i0 = api.androidx.core.math.MathUtils.clamp(i1, i0, i2);
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).animateOffsetTo(arg1, arg2, i0, Float.intBitsToFloat(i1));
                case 15:
                    return;
            }
        }
    }

    /** updateAccessibilityActions(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;)V */
    public static void updateAccessibilityActions(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_FORWARD;
                    i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o0).getId();
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, i0);
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_BACKWARD;
                    i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o0).getId();
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, i0);
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTotalScrollRange();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getChildWithScrollingBehavior(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).childrenHaveScrollFlags(arg2);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i1 = api.androidx.core.view.ViewCompat.hasAccessibilityDelegate(arg1);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o1 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$2.$allocate();
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$2) o1).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, o1);
                case 8:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).addAccessibilityScrollActions(arg1, arg2, o0);
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).coordinatorLayoutA11yScrollable = iA1;
                    return;
            }
        }
    }

    /** updateAppBarLayoutDrawableState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;IIZ)V */
    public static void updateAppBarLayoutDrawableState(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.getAppBarChildOnOffset(arg2, arg3);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o2 = ((api.android.view.View) o0).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o2).getScrollFlags();
                    i3 = i2 & 1;
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    i3 = api.androidx.core.view.ViewCompat.getMinimumHeight(o0);
                    i4 = 1;
                    if (arg4 <= 0) { block = 6; continue; }
                case 3:
                    arg4 = i2 & 12;
                    if (arg4 == 0) { block = 6; continue; }
                case 4:
                    arg3 = -arg3;
                    arg4 = ((api.android.view.View) o0).getBottom();
                    arg4 = arg4 - i3;
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTopInset();
                    arg4 = arg4 - i0;
                    if (arg3 < arg4) { block = 9; continue; }
                case 5:
                    i1 = i4;
                    block = 9; continue;
                case 6:
                    arg4 = i2 & 2;
                    if (arg4 == 0) { block = 9; continue; }
                case 7:
                    arg3 = -arg3;
                    arg4 = ((api.android.view.View) o0).getBottom();
                    arg4 = arg4 - i3;
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTopInset();
                    arg4 = arg4 - i0;
                    if (arg3 < arg4) { block = 9; continue; }
                case 8:
                    block = 5; continue;
                case 9:
                    arg3 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).isLiftOnScroll();
                    if (arg3 == 0) { block = 11; continue; }
                case 10:
                    oA3 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).findFirstScrollingChild(arg1);
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).shouldLift(oA3);
                case 11:
                    arg3 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).setLiftedState(i1);
                    if (arg5 != 0) { block = 14; continue; }
                case 12:
                    if (arg3 == 0) { block = 15; continue; }
                case 13:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).shouldJumpElevationState(arg1, arg2);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    ((api.android.view.View) arg2).jumpDrawablesToCurrentState();
                case 15:
                    return;
            }
        }
    }

    /** canDragView(Landroid/view/View;)Z */
    public static int canDragView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.appbar.AppBarLayout.class);
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).canDragView(arg1);
        return iA1;
    }

    /** canDragView(Lcom/google/android/material/appbar/AppBarLayout;)Z */
    public static int canDragView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onDragCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$BaseDragCallback) o0).canDrag(arg1);
                    return iA1;
                case 2:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).lastNestedScrollingChildRef;
                    i0 = 1;
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    i1 = ((api.android.view.View) arg1).isShown();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    i1 = -1;
                    iA1 = ((api.android.view.View) arg1).canScrollVertically(i1);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    return i0;
            }
        }
    }

    /** getMaxDragOffset(Landroid/view/View;)I */
    public static int getMaxDragOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.appbar.AppBarLayout.class);
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getMaxDragOffset(arg1);
        return iA1;
    }

    /** getMaxDragOffset(Lcom/google/android/material/appbar/AppBarLayout;)I */
    public static int getMaxDragOffset$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg1).getDownNestedScrollRange();
        iA1 = -iA1;
        return iA1;
    }

    /** getScrollRangeForDragFling(Landroid/view/View;)I */
    public static int getScrollRangeForDragFling(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.appbar.AppBarLayout.class);
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getScrollRangeForDragFling(arg1);
        return iA1;
    }

    /** getScrollRangeForDragFling(Lcom/google/android/material/appbar/AppBarLayout;)I */
    public static int getScrollRangeForDragFling$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg1).getTotalScrollRange();
        return iA1;
    }

    /** getTopBottomOffsetForScrollingSibling()I */
    public static int getTopBottomOffsetForScrollingSibling(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
        i1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetDelta;
        i0 = i0 + i1;
        return i0;
    }

    /** isOffsetAnimatorRunning()Z */
    public static int isOffsetAnimatorRunning(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** onFlingFinished(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)V */
    public static void onFlingFinished(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onFlingFinished(arg1, arg2);
        return;
    }

    /** onFlingFinished(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;)V */
    public static void onFlingFinished$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).snapToChildIfNeeded(arg1, arg2);
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).isLiftOnScroll();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).findFirstScrollingChild(arg1);
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).shouldLift(arg1);
                    ((api.com.google.android.material.appbar.AppBarLayout) arg2).setLiftedState(iA1);
                case 2:
                    return;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onLayoutChild(arg1, arg2, arg3);
        return iA1;
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;I)Z */
    public static int onLayoutChild$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$onLayoutChild(arg1, arg2, arg3);
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getPendingAction();
                    o1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).savedState;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 11; continue; }
                case 1:
                    i3 = i0 & 8;
                    if (i3 != 0) { block = 11; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).fullyScrolled;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTotalScrollRange();
                    i0 = -i0;
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).setHeaderTopBottomOffset(arg1, arg2, i0);
                    block = 23; continue;
                case 4:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).fullyExpanded;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).setHeaderTopBottomOffset(arg1, arg2, i2);
                    block = 23; continue;
                case 6:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).firstVisibleChildIndex;
                    o0 = ((api.android.view.ViewGroup) arg2).getChildAt(i0);
                    i1 = ((api.android.view.View) o0).getBottom();
                    i1 = -i1;
                    o3 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).savedState;
                    i3 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o3).firstVisibleChildAtMinimumHeight;
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    i0 = api.androidx.core.view.ViewCompat.getMinimumHeight(o0);
                    i3 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTopInset();
                    i0 = i0 + i3;
                case 8:
                    i1 = i1 + i0;
                    block = 10; continue;
                case 9:
                    i0 = ((api.android.view.View) o0).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o3 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).savedState;
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o3).firstVisibleChildPercentageShown);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    block = 8; continue;
                case 10:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).setHeaderTopBottomOffset(arg1, arg2, i1);
                    block = 23; continue;
                case 11:
                    if (i0 == 0) { block = 23; continue; }
                case 12:
                    i1 = i0 & 4;
                    i3 = 1;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i1 = i3;
                    block = 15; continue;
                case 14:
                    i1 = i2;
                case 15:
                    i4 = i0 & 2;
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 19; continue; }
                case 16:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getUpNestedPreScrollRange();
                    i0 = -i0;
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).animateOffsetTo(arg1, arg2, i0, Float.intBitsToFloat(i5));
                    block = 23; continue;
                case 18:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).setHeaderTopBottomOffset(arg1, arg2, i0);
                    block = 23; continue;
                case 19:
                    i0 = i0 & i3;
                    if (i0 == 0) { block = 23; continue; }
                case 20:
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).animateOffsetTo(arg1, arg2, i2, Float.intBitsToFloat(i5));
                    block = 23; continue;
                case 22:
                    ((api.com.google.android.material.appbar.HeaderBehavior) self).setHeaderTopBottomOffset(arg1, arg2, i2);
                case 23:
                    ((api.com.google.android.material.appbar.AppBarLayout) arg2).resetPendingAction();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).savedState = o0;
                    i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTotalScrollRange();
                    i1 = -i1;
                    i0 = api.androidx.core.math.MathUtils.clamp(i0, i1, i2);
                    ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).setTopAndBottomOffset(i0);
                    i4 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) o1).updateAppBarLayoutDrawableState(o2, o3, i4, i5, i6);
                    i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
                    ((api.com.google.android.material.appbar.AppBarLayout) arg2).onOffsetChanged(i0);
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).updateAccessibilityActions(arg1, arg2);
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).findFirstScrollingChild(arg1);
                    if (arg1 == null) { block = 25; continue; }
                case 24:
                    o0 = api.com.google.android.material.appbar.c.$allocate();
                    ((api.com.google.android.material.appbar.c) o0).$init(self, arg1, arg2);
                    ((api.android.view.View) arg1).addOnUnhandledKeyEventListener(o0);
                case 25:
                    return arg3;
            }
        }
    }

    /** onMeasureChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;IIII)Z */
    public static int onMeasureChild(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onMeasureChild(arg1, arg2, arg3, arg4, arg5, arg6);
        return iA1;
    }

    /** onMeasureChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;IIII)Z */
    public static int onMeasureChild$2(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg2).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
                    i1 = -2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg5 = 0;
                    oA5 = null;
                    i4 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg5, arg5);
                    o0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    i3 = arg4;
                    i5 = arg6;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).onMeasureChild(o1, i2, i3, i4, i5);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onMeasureChild(arg1, arg2, arg3, arg4, arg5, arg6);
                    return iA1;
            }
        }
    }

    /** onNestedPreScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[II)V */
    public static void onNestedPreScroll(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, int arg7) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onNestedPreScroll(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** onNestedPreScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;II[II)V */
    public static void onNestedPreScroll$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA7 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == 0) { block = 7; continue; }
                case 1:
                    if (arg5 >= 0) { block = 4; continue; }
                case 2:
                    arg4 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTotalScrollRange();
                    arg4 = -arg4;
                    arg7 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getDownNestedPreScrollRange();
                    arg7 = arg7 + arg4;
                case 3:
                    i4 = arg4;
                    i5 = arg7;
                    block = 5; continue;
                case 4:
                    arg4 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getUpNestedPreScrollRange();
                    arg4 = -arg4;
                    arg7 = 0;
                    oA7 = null;
                    block = 3; continue;
                case 5:
                    if (i4 == i5) { block = 7; continue; }
                case 6:
                    arg4 = 1;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg5;
                    iA1 = ((api.com.google.android.material.appbar.HeaderBehavior) o0).scroll(o1, o2, i3, i4, i5);
                    ((int[]) arg6)[arg4] = iA1;
                case 7:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).isLiftOnScroll();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).shouldLift(arg3);
                    ((api.com.google.android.material.appbar.AppBarLayout) arg2).setLiftedState(iA1);
                case 9:
                    return;
            }
        }
    }

    /** onNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onNestedScroll(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** onNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg7 >= 0) { block = 2; continue; }
                case 1:
                    iA3 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getDownNestedScrollRange();
                    i4 = -iA3;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg7;
                    iA3 = ((api.com.google.android.material.appbar.HeaderBehavior) o0).scroll(o1, o2, i3, i4, i5);
                    arg4 = 1;
                    ((int[]) arg9)[arg4] = iA3;
                case 2:
                    if (arg7 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).updateAccessibilityActions(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onRestoreInstanceState(arg1, arg2, arg3);
        return;
    }

    /** onRestoreInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState.class);
                    i0 = 1;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).restoreScrollState(arg3, i0);
                    arg3 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).savedState;
                    arg3 = ((api.androidx.customview.view.AbsSavedState) arg3).getSuperState();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onRestoreInstanceState(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onRestoreInstanceState(arg1, arg2, arg3);
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).savedState = arg1;
                case 3:
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onSaveInstanceState(arg1, arg2);
        return arg1;
    }

    /** onSaveInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;)Landroid/os/Parcelable; */
    public static Object onSaveInstanceState$2(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onSaveInstanceState(arg1, arg2);
                    arg2 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).saveScrollState(arg1, arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** onStartNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onStartNestedScroll(arg1, arg2, arg3, arg4, arg5, arg6);
        return iA1;
    }

    /** onStartNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg5 & 2;
                    if (iA4 == 0) { block = 4; continue; }
                case 1:
                    iA4 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).isLiftOnScroll();
                    if (iA4 != 0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).canScrollChildren(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    arg2 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetAnimator;
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    ((api.android.animation.ValueAnimator) arg2).cancel();
                case 8:
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).lastNestedScrollingChildRef = arg2;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).lastStartedType = arg6;
                    return iA1;
            }
        }
    }

    /** onStopNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;I)V */
    public static void onStopNestedScroll(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onStopNestedScroll(arg1, arg2, arg3, arg4);
        return;
    }

    /** onStopNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;I)V */
    public static void onStopNestedScroll$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).lastStartedType;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    if (arg4 != i0) { block = 4; continue; }
                case 2:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).snapToChildIfNeeded(arg1, arg2);
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).isLiftOnScroll();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).shouldLift(arg3);
                    ((api.com.google.android.material.appbar.AppBarLayout) arg2).setLiftedState(iA1);
                case 4:
                    arg1 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) arg1).$init(arg3);
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).lastNestedScrollingChildRef = arg1;
                    return;
            }
        }
    }

    /** restoreScrollState(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$SavedState;Z)V */
    public static void restoreScrollState(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).savedState;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).savedState = arg1;
                case 3:
                    return;
            }
        }
    }

    /** saveScrollState(Landroid/os/Parcelable;Lcom/google/android/material/appbar/AppBarLayout;)Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$SavedState; */
    public static Object saveScrollState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
                    i1 = ((api.android.view.ViewGroup) arg2).getChildCount();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 17; continue; }
                case 2:
                    o4 = ((api.android.view.ViewGroup) arg2).getChildAt(i3);
                    i5 = ((api.android.view.View) o4).getBottom();
                    i5 = i5 + i0;
                    i6 = ((api.android.view.View) o4).getTop();
                    i6 = i6 + i0;
                    if (i6 > 0) { block = 16; continue; }
                case 3:
                    if (i5 < 0) { block = 16; continue; }
                case 4:
                    o1 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState.$allocate();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.customview.view.AbsSavedState.EMPTY_STATE;
                case 6:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).$init(arg1);
                    iA1 = 1;
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i6 = iA1;
                    block = 9; continue;
                case 8:
                    i6 = i2;
                case 9:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).fullyExpanded = i6;
                    if (i6 != 0) { block = 12; continue; }
                case 10:
                    i0 = -i0;
                    i6 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTotalScrollRange();
                    if (i0 < i6) { block = 12; continue; }
                case 11:
                    i0 = iA1;
                    block = 13; continue;
                case 12:
                    i0 = i2;
                case 13:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).fullyScrolled = i0;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).firstVisibleChildIndex = i3;
                    i0 = api.androidx.core.view.ViewCompat.getMinimumHeight(o4);
                    iA2 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getTopInset();
                    i0 = i0 + iA2;
                    if (i5 != i0) { block = 15; continue; }
                case 14:
                    i2 = iA1;
                case 15:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).firstVisibleChildAtMinimumHeight = i2;
                    iA1 = Float.floatToRawIntBits((float) i5);
                    iA2 = ((api.android.view.View) o4).getHeight();
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(iA2));
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState) o1).firstVisibleChildPercentageShown = Float.intBitsToFloat(iA1);
                    return o1;
                case 16:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 17:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** setDragCallback(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$BaseDragCallback;)V */
    public static void setDragCallback(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).onDragCallback = arg1;
        return;
    }

    /** setHeaderTopBottomOffset(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;III)I */
    public static int setHeaderTopBottomOffset(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
        iA1 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).setHeaderTopBottomOffset(arg1, arg2, arg3, arg4, arg5);
        return iA1;
    }

    /** setHeaderTopBottomOffset(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;III)I */
    public static int setHeaderTopBottomOffset$2(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).getTopBottomOffsetForScrollingSibling();
                    i1 = 0;
                    o1 = null;
                    if (arg4 == 0) { block = 19; continue; }
                case 1:
                    if (i0 < arg4) { block = 19; continue; }
                case 2:
                    if (i0 > arg5) { block = 19; continue; }
                case 3:
                    i5 = api.androidx.core.math.MathUtils.clamp(arg3, arg4, arg5);
                    if (i0 == i5) { block = 20; continue; }
                case 4:
                    arg3 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).hasChildWithInterpolator();
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg3 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).interpolateOffset(arg2, i5);
                    block = 7; continue;
                case 6:
                    arg3 = i5;
                case 7:
                    arg4 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).setTopAndBottomOffset(arg3);
                    arg5 = i0 - i5;
                    arg3 = i5 - arg3;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetDelta = arg3;
                    arg3 = 1;
                    if (arg4 == 0) { block = 13; continue; }
                case 8:
                    i2 = ((api.android.view.ViewGroup) arg2).getChildCount();
                    if (i1 >= i2) { block = 13; continue; }
                case 9:
                    o2 = ((api.android.view.ViewGroup) arg2).getChildAt(i1);
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    o3 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o2).getScrollEffect();
                    if (o3 == null) { block = 12; continue; }
                case 10:
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o2).getScrollFlags();
                    i2 = i2 & arg3;
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.android.view.ViewGroup) arg2).getChildAt(i1);
                    i4 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.com.google.android.material.appbar.AppBarLayout$ChildScrollEffect) o3).onOffsetChanged(arg2, o2, Float.intBitsToFloat(i4));
                case 12:
                    i1 = i1 + 1;
                    block = 8; continue;
                case 13:
                    if (arg4 != 0) { block = 16; continue; }
                case 14:
                    arg4 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).hasChildWithInterpolator();
                    if (arg4 == 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).dispatchDependentViewsChanged(arg2);
                case 16:
                    arg4 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).getTopAndBottomOffset();
                    ((api.com.google.android.material.appbar.AppBarLayout) arg2).onOffsetChanged(arg4);
                    if (i5 >= i0) { block = 18; continue; }
                case 17:
                    arg3 = -1;
                case 18:
                    i6 = arg3;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) o2).updateAppBarLayoutDrawableState(o3, o4, i5, i6, i7);
                    i1 = arg5;
                    block = 20; continue;
                case 19:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).offsetDelta = i1;
                case 20:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) self).updateAccessibilityActions(arg1, arg2);
                    return i1;
            }
        }
    }
}
