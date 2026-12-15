package lowered.com.google.android.material.bottomnavigation;

/** BottomNavigationMenuView.java (com.google.android.material.bottomnavigation.BottomNavigationMenuView) */
public final class BottomNavigationMenuView {
    public int activeItemMaxWidth;
    public int activeItemMinWidth;
    public int inactiveItemMaxWidth;
    public int inactiveItemMinWidth;
    public boolean itemHorizontalTranslationEnabled;
    /** Ljava/util/List; */
    public Object tempChildWidths;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) self).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).tempChildWidths = arg1;
        arg1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i0 = -2;
        ((api.android.widget.FrameLayout$LayoutParams) arg1).$init(i0, i0);
        i0 = 17;
        ((api.android.widget.FrameLayout$LayoutParams) arg1).gravity = i0;
        ((api.android.view.View) self).setLayoutParams(arg1);
        arg1 = ((api.android.view.View) self).getResources();
        i0 = api.com.google.android.material.R$dimen.design_bottom_navigation_item_max_width;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).inactiveItemMaxWidth = i0;
        i0 = api.com.google.android.material.R$dimen.design_bottom_navigation_item_min_width;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).inactiveItemMinWidth = i0;
        i0 = api.com.google.android.material.R$dimen.design_bottom_navigation_active_item_max_width;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).activeItemMaxWidth = i0;
        i0 = api.com.google.android.material.R$dimen.design_bottom_navigation_active_item_min_width;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).activeItemMinWidth = iA1;
        return;
    }

    /** createNavigationBarItemView(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarItemView; */
    public static Object createNavigationBarItemView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.bottomnavigation.BottomNavigationItemView.$allocate();
        ((api.com.google.android.material.bottomnavigation.BottomNavigationItemView) o0).$init(arg1);
        return o0;
    }

    /** isItemHorizontalTranslationEnabled()Z */
    public static int isItemHorizontalTranslationEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).itemHorizontalTranslationEnabled;
        return i0;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg4 = arg4 - arg2;
                    arg5 = arg5 - arg3;
                    arg2 = 0;
                    oA2 = null;
                    arg3 = arg2;
                    i0 = arg3;
                case 1:
                    if (arg3 >= arg1) { block = 9; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(arg3);
                    i2 = ((api.android.view.View) o1).getVisibility();
                    i3 = 8;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    i2 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i3 = 1;
                    if (i2 != i3) { block = 6; continue; }
                case 5:
                    i2 = arg4 - i0;
                    i3 = ((api.android.view.View) o1).getMeasuredWidth();
                    i3 = i2 - i3;
                    ((api.android.view.View) o1).layout(i3, arg2, i2, arg5);
                    block = 7; continue;
                case 6:
                    i2 = ((api.android.view.View) o1).getMeasuredWidth();
                    i2 = i2 + i0;
                    ((api.android.view.View) o1).layout(i0, arg2, i2, arg5);
                case 7:
                    i1 = ((api.android.view.View) o1).getMeasuredWidth();
                    i0 = i0 + i1;
                case 8:
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).getMenu();
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    o0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).getVisibleItems();
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    o2 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).tempChildWidths;
                    ((api.java.util.List) o2).clear();
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i2 = 0x40000000;
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i2);
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).getLabelVisibilityMode();
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).isShifting(i4, i0);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    if (i4 == 0) { block = 20; continue; }
                case 1:
                    i4 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).isItemHorizontalTranslationEnabled();
                    if (i4 == 0) { block = 20; continue; }
                case 2:
                    i4 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).getSelectedItemPosition();
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i4);
                    i8 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).activeItemMinWidth;
                    i9 = ((api.android.view.View) o4).getVisibility();
                    if (i9 == i5) { block = 4; continue; }
                case 3:
                    i9 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).activeItemMaxWidth;
                    i10 = -2147483648;
                    i9 = api.android.view.View$MeasureSpec.makeMeasureSpec(i9, i10);
                    ((api.android.view.View) o4).measure(i9, i3);
                    i9 = ((api.android.view.View) o4).getMeasuredWidth();
                    i8 = api.java.lang.Math.max(i8, i9);
                case 4:
                    i4 = ((api.android.view.View) o4).getVisibility();
                    if (i4 == i5) { block = 6; continue; }
                case 5:
                    i4 = i7;
                    block = 7; continue;
                case 6:
                    i4 = i6;
                case 7:
                    i0 = i0 - i4;
                    i4 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).inactiveItemMinWidth;
                    i4 = i4 * i0;
                    i4 = arg1 - i4;
                    i9 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).activeItemMaxWidth;
                    i8 = api.java.lang.Math.min(i8, i9);
                    i4 = api.java.lang.Math.min(i4, i8);
                    arg1 = arg1 - i4;
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i7 = i0;
                case 10:
                    i7 = arg1 / i7;
                    i8 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).inactiveItemMaxWidth;
                    i7 = api.java.lang.Math.min(i7, i8);
                    i0 = i0 * i7;
                    arg1 = arg1 - i0;
                    i0 = i6;
                case 11:
                    if (i0 >= i1) { block = 31; continue; }
                case 12:
                    o8 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i8 = ((api.android.view.View) o8).getVisibility();
                    if (i8 == i5) { block = 18; continue; }
                case 13:
                    i8 = ((api.com.google.android.material.navigation.NavigationBarMenuView) self).getSelectedItemPosition();
                    if (i0 != i8) { block = 15; continue; }
                case 14:
                    i8 = i4;
                    block = 16; continue;
                case 15:
                    i8 = i7;
                case 16:
                    if (arg1 <= 0) { block = 19; continue; }
                case 17:
                    i8 = i8 + 1;
                    arg1 = arg1 + -1;
                    block = 19; continue;
                case 18:
                    i8 = i6;
                case 19:
                    o9 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).tempChildWidths;
                    o8 = api.java.lang.Integer.valueOf(i8);
                    ((api.java.util.List) o9).add(o8);
                    i0 = i0 + 1;
                    block = 11; continue;
                case 20:
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i7 = i0;
                case 23:
                    i4 = arg1 / i7;
                    i7 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).activeItemMaxWidth;
                    i4 = api.java.lang.Math.min(i4, i7);
                    i0 = i0 * i4;
                    arg1 = arg1 - i0;
                    i0 = i6;
                case 24:
                    if (i0 >= i1) { block = 31; continue; }
                case 25:
                    o7 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i7 = ((api.android.view.View) o7).getVisibility();
                    if (i7 == i5) { block = 29; continue; }
                case 26:
                    if (arg1 <= 0) { block = 28; continue; }
                case 27:
                    i7 = i4 + 1;
                    arg1 = arg1 + -1;
                    block = 30; continue;
                case 28:
                    i7 = i4;
                    block = 30; continue;
                case 29:
                    i7 = i6;
                case 30:
                    o8 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).tempChildWidths;
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.List) o8).add(o7);
                    i0 = i0 + 1;
                    block = 24; continue;
                case 31:
                    arg1 = i6;
                case 32:
                    if (i6 >= i1) { block = 37; continue; }
                case 33:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i6);
                    i4 = ((api.android.view.View) o0).getVisibility();
                    if (i4 != i5) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    o4 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).tempChildWidths;
                    o4 = ((api.java.util.List) o4).get(i6);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    i4 = api.android.view.View$MeasureSpec.makeMeasureSpec(i4, i2);
                    ((api.android.view.View) o0).measure(i4, i3);
                    o4 = ((api.android.view.View) o0).getLayoutParams();
                    i7 = ((api.android.view.View) o0).getMeasuredWidth();
                    ((api.android.view.ViewGroup$LayoutParams) o4).width = i7;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    arg1 = arg1 + i0;
                case 36:
                    i6 = i6 + 1;
                    block = 32; continue;
                case 37:
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    return;
            }
        }
    }

    /** setItemHorizontalTranslationEnabled(Z)V */
    public static void setItemHorizontalTranslationEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) self).itemHorizontalTranslationEnabled = arg1;
        return;
    }
}
