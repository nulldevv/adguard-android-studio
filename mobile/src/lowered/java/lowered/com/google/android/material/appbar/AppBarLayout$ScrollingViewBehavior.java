package lowered.com.google.android.material.appbar;

/** com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior */
public final class AppBarLayout$ScrollingViewBehavior {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).$init();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).$init(arg1, arg2);
        o0 = api.com.google.android.material.R$styleable.ScrollingViewBehavior_Layout;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        iA2 = api.com.google.android.material.R$styleable.ScrollingViewBehavior_Layout_behavior_overlapTop;
        i0 = 0;
        o0 = null;
        iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA2, i0);
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).setOverlayTop(iA2);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** getAppBarLayoutOffset(Lcom/google/android/material/appbar/AppBarLayout;)I */
    public static int getAppBarLayoutOffset(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).getBehavior();
                    i0 = (arg1 instanceof api.com.google.android.material.appbar.AppBarLayout$BaseBehavior ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.class);
                    iA0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) arg1).getTopBottomOffsetForScrollingSibling();
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** offsetChildAsNeeded(Landroid/view/View;Landroid/view/View;)V */
    public static void offsetChildAsNeeded(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg2).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).getBehavior();
                    i1 = (o0 instanceof api.com.google.android.material.appbar.AppBarLayout$BaseBehavior ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.class);
                    i1 = ((api.android.view.View) arg2).getBottom();
                    i2 = ((api.android.view.View) arg1).getTop();
                    i1 = i1 - i2;
                    i0 = api.com.google.android.material.appbar.AppBarLayout$BaseBehavior.access$100(o0);
                    i1 = i1 + i0;
                    i0 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).getVerticalLayoutGap();
                    i1 = i1 + i0;
                    iA2 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).getOverlapPixelsForOffset(arg2);
                    i1 = i1 - iA2;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg1, i1);
                case 2:
                    return;
            }
        }
    }

    /** updateLiftedStateIfNeeded(Landroid/view/View;Landroid/view/View;)V */
    public static void updateLiftedStateIfNeeded(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.AppBarLayout.class);
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).isLiftOnScroll();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).shouldLift(arg1);
                    ((api.com.google.android.material.appbar.AppBarLayout) arg2).setLiftedState(iA1);
                case 3:
                    return;
            }
        }
    }

    /** findFirstDependency(Ljava/util/List;)Landroid/view/View; */
    public static Object findFirstDependency(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior) self).findFirstDependency(arg1);
        return arg1;
    }

    /** findFirstDependency(Ljava/util/List;)Lcom/google/android/material/appbar/AppBarLayout; */
    public static Object findFirstDependency$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    i3 = (o2 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.appbar.AppBarLayout.class);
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

    /** getLeftAndRightOffset()I */
    public static int getLeftAndRightOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$getLeftAndRightOffset();
        return i0;
    }

    /** getOverlapRatioForOffset(Landroid/view/View;)F */
    public static float getOverlapRatioForOffset(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.appbar.AppBarLayout.class);
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) arg1).getTotalScrollRange();
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout) arg1).getDownNestedPreScrollRange();
                    iA1 = api.com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior.getAppBarLayoutOffset(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    i3 = i0 + iA1;
                    if (i3 > i2) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(i1);
                case 4:
                    i0 = i0 - i2;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    i0 = 0x3f800000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(iA1);
                case 6:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** getScrollRange(Landroid/view/View;)I */
    public static int getScrollRange(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.appbar.AppBarLayout.class);
                    iA1 = ((api.com.google.android.material.appbar.AppBarLayout) arg1).getTotalScrollRange();
                    return iA1;
                case 2:
                    iA1 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).$parent$getScrollRange(arg1);
                    return iA1;
            }
        }
    }

    /** getTopAndBottomOffset()I */
    public static int getTopAndBottomOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$getTopAndBottomOffset();
        return i0;
    }

    /** isHorizontalOffsetEnabled()Z */
    public static int isHorizontalOffsetEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$isHorizontalOffsetEnabled();
        return i0;
    }

    /** isVerticalOffsetEnabled()Z */
    public static int isVerticalOffsetEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$isVerticalOffsetEnabled();
        return i0;
    }

    /** layoutDependsOn(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int layoutDependsOn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = (arg3 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
        return iA1;
    }

    /** onDependentViewChanged(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int onDependentViewChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior) self).offsetChildAsNeeded(arg2, arg3);
        ((api.com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior) self).updateLiftedStateIfNeeded(arg2, arg3);
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onDependentViewRemoved(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)V */
    public static void onDependentViewRemoved(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = (arg3 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_FORWARD;
                    iA2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) arg2).getId();
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, iA2);
                    arg2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_BACKWARD;
                    iA2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) arg2).getId();
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, iA2);
                    iA2 = 0;
                    arg2 = null;
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$onLayoutChild(arg1, arg2, arg3);
        return iA1;
    }

    /** onMeasureChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;IIII)Z */
    public static int onMeasureChild(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).$parent$onMeasureChild(arg1, arg2, arg3, arg4, arg5, arg6);
        return iA1;
    }

    /** onRequestChildRectangleOnScreen(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/graphics/Rect;Z)Z */
    public static int onRequestChildRectangleOnScreen(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).getDependencies(arg2);
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior) self).findFirstDependency(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init(arg3);
                    iA3 = ((api.android.view.View) arg2).getLeft();
                    iA2 = ((api.android.view.View) arg2).getTop();
                    ((api.android.graphics.Rect) o2).offset(iA3, iA2);
                    arg2 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).tempRect1;
                    iA3 = ((api.android.view.View) arg1).getWidth();
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    ((api.android.graphics.Rect) arg2).set(i1, i1, iA3, iA1);
                    iA1 = ((api.android.graphics.Rect) arg2).contains(o2);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    iA2 = arg4 ^ 1;
                    ((api.com.google.android.material.appbar.AppBarLayout) o0).setExpanded(i1, iA2);
                    return iA1;
                case 3:
                    return i1;
            }
        }
    }

    /** setHorizontalOffsetEnabled(Z)V */
    public static void setHorizontalOffsetEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$setHorizontalOffsetEnabled(arg1);
        return;
    }

    /** setLeftAndRightOffset(I)Z */
    public static int setLeftAndRightOffset(Object self, int arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$setLeftAndRightOffset(arg1);
        return arg1;
    }

    /** setTopAndBottomOffset(I)Z */
    public static int setTopAndBottomOffset(Object self, int arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$setTopAndBottomOffset(arg1);
        return arg1;
    }

    /** setVerticalOffsetEnabled(Z)V */
    public static void setVerticalOffsetEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$setVerticalOffsetEnabled(arg1);
        return;
    }
}
