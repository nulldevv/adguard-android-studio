package lowered.com.google.android.material.navigationrail;

/** NavigationRailMenuView.java (com.google.android.material.navigationrail.NavigationRailMenuView) */
public final class NavigationRailMenuView {
    public int itemMinimumHeight;
    /** Landroid/widget/FrameLayout$LayoutParams; */
    public Object layoutParams;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) self).$init(arg1);
        iA1 = -1;
        ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).itemMinimumHeight = iA1;
        o0 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i1 = -2;
        ((api.android.widget.FrameLayout$LayoutParams) o0).$init(iA1, i1);
        ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).layoutParams = o0;
        iA1 = 49;
        ((api.android.widget.FrameLayout$LayoutParams) o0).gravity = iA1;
        ((api.android.view.View) self).setLayoutParams(o0);
        iA1 = 1;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) self).setItemActiveIndicatorResizeable(iA1);
        return;
    }

    /** makeSharedHeightSpec(III)I */
    public static int makeSharedHeightSpec(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg3 = api.java.lang.Math.max(i0, arg3);
                    arg2 = arg2 / arg3;
                    arg3 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).itemMinimumHeight;
                    i0 = -1;
                    if (arg3 == i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = api.android.view.View$MeasureSpec.getSize(arg1);
                case 3:
                    arg1 = api.java.lang.Math.min(arg3, arg2);
                    arg2 = 0;
                    oA2 = null;
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** measureChildHeight(Landroid/view/View;II)I */
    public static int measureChildHeight(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    i1 = 8;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).measure(arg2, arg3);
                    iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** measureSharedChildHeights(IIILandroid/view/View;)I */
    public static int measureSharedChildHeights(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).makeSharedHeightSpec(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.android.view.View) arg4).getMeasuredHeight();
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i0);
                case 3:
                    arg3 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = i0;
                case 4:
                    if (i0 >= arg3) { block = 8; continue; }
                case 5:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    if (o2 == arg4) { block = 7; continue; }
                case 6:
                    i2 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).measureChildHeight(o2, arg1, arg2);
                    i1 = i1 + i2;
                case 7:
                    i0 = i0 + 1;
                    block = 4; continue;
                case 8:
                    return i1;
            }
        }
    }

    /** measureShiftingChildHeights(III)I */
    public static int measureShiftingChildHeights(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).getSelectedItemPosition();
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).makeSharedHeightSpec(arg1, arg2, arg3);
                    i1 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).measureChildHeight(o0, arg1, i1);
                    arg2 = arg2 - i1;
                    arg3 = arg3 + -1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    arg1 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).measureSharedChildHeights(arg1, arg2, arg3, o0);
                    i1 = i1 + arg1;
                    return i1;
            }
        }
    }

    /** createNavigationBarItemView(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarItemView; */
    public static Object createNavigationBarItemView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.navigationrail.NavigationRailItemView.$allocate();
        ((api.com.google.android.material.navigationrail.NavigationRailItemView) o0).$init(arg1);
        return o0;
    }

    /** getItemMinimumHeight()I */
    public static int getItemMinimumHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).itemMinimumHeight;
        return i0;
    }

    /** getMenuGravity()I */
    public static int getMenuGravity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).layoutParams;
        i0 = ((api.android.widget.FrameLayout$LayoutParams) o0).gravity;
        return i0;
    }

    /** isTopGravity()Z */
    public static int isTopGravity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).layoutParams;
                    i0 = ((api.android.widget.FrameLayout$LayoutParams) o0).gravity;
                    i0 = i0 & 112;
                    i1 = 48;
                    if (i0 != i1) { block = 2; continue; }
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

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg4 = arg4 - arg2;
                    arg2 = 0;
                    oA2 = null;
                    arg3 = arg2;
                    arg5 = arg3;
                case 1:
                    if (arg3 >= arg1) { block = 5; continue; }
                case 2:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(arg3);
                    i1 = ((api.android.view.View) o0).getVisibility();
                    i2 = 8;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.view.View) o0).getMeasuredHeight();
                    i1 = i1 + arg5;
                    ((api.android.view.View) o0).layout(arg2, arg5, arg4, i1);
                    arg5 = i1;
                case 4:
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getSize(arg2);
                    o1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).getMenu();
                    o1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o1).getVisibleItems();
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 1;
                    if (i1 <= i2) { block = 3; continue; }
                case 1:
                    i2 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).getLabelVisibilityMode();
                    i2 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).isShifting(i2, i1);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).measureShiftingChildHeights(arg1, i0, i1);
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).measureSharedChildHeights(arg1, i0, i1, o2);
                case 4:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i1 = 0;
                    o1 = null;
                    arg2 = api.android.view.View.resolveSizeAndState(i0, arg2, i1);
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    return;
            }
        }
    }

    /** setItemMinimumHeight(I)V */
    public static void setItemMinimumHeight(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).itemMinimumHeight;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).itemMinimumHeight = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setMenuGravity(I)V */
    public static void setMenuGravity(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) self).layoutParams;
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o0).gravity;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.android.widget.FrameLayout$LayoutParams) o0).gravity = arg1;
                    ((api.android.view.View) self).setLayoutParams(o0);
                case 2:
                    return;
            }
        }
    }
}
