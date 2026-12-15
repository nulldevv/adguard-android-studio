package lowered.com.google.android.material.navigationrail;

/** NavigationRailView.java (com.google.android.material.navigationrail.NavigationRailView) */
public final class NavigationRailView {
    public static final int DEFAULT_HEADER_GRAVITY = 49;
    public static final int DEFAULT_MENU_GRAVITY = 49;
    public static final int MAX_ITEM_COUNT = 7;
    public static final int NO_ITEM_MINIMUM_HEIGHT = -1;
    /** Landroid/view/View; */
    public Object headerView;
    /** Ljava/lang/Boolean; */
    public Object paddingBottomSystemWindowInsets;
    /** Ljava/lang/Boolean; */
    public Object paddingTopSystemWindowInsets;
    public int topMargin;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.navigationrail.NavigationRailView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.navigationRailStyle;
        ((api.com.google.android.material.navigationrail.NavigationRailView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_NavigationRailView;
        ((api.com.google.android.material.navigationrail.NavigationRailView) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA3 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarView) self).$init(arg1, arg2, arg3, arg4);
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).paddingTopSystemWindowInsets = arg1;
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).paddingBottomSystemWindowInsets = arg1;
                    arg1 = ((api.android.view.View) self).getResources();
                    i0 = api.com.google.android.material.R$dimen.mtrl_navigation_rail_margin;
                    iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).topMargin = iA1;
                    o0 = ((api.android.view.View) self).getContext();
                    o2 = api.com.google.android.material.R$styleable.NavigationRailView;
                    iA1 = 0;
                    arg1 = null;
                    o5 = new int[iA1];
                    o1 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.NavigationRailView_headerLayout;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getResourceId(arg3, iA1);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).addHeaderView(arg3);
                case 2:
                    arg3 = api.com.google.android.material.R$styleable.NavigationRailView_menuGravity;
                    arg4 = 49;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInt(arg3, arg4);
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).setMenuGravity(arg3);
                    arg3 = api.com.google.android.material.R$styleable.NavigationRailView_itemMinHeight;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.com.google.android.material.R$styleable.NavigationRailView_itemMinHeight;
                    arg4 = -1;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDimensionPixelSize(arg3, arg4);
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).setItemMinimumHeight(arg3);
                case 4:
                    arg3 = api.com.google.android.material.R$styleable.NavigationRailView_paddingTopSystemWindowInsets;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg3 = api.com.google.android.material.R$styleable.NavigationRailView_paddingTopSystemWindowInsets;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getBoolean(arg3, iA1);
                    oA3 = api.java.lang.Boolean.valueOf(arg3);
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).paddingTopSystemWindowInsets = oA3;
                case 6:
                    arg3 = api.com.google.android.material.R$styleable.NavigationRailView_paddingBottomSystemWindowInsets;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    arg3 = api.com.google.android.material.R$styleable.NavigationRailView_paddingBottomSystemWindowInsets;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getBoolean(arg3, iA1);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).paddingBottomSystemWindowInsets = arg1;
                case 8:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg2).recycle();
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).applyWindowInsets();
                    return;
            }
        }
    }

    /** access$000(Lcom/google/android/material/navigationrail/NavigationRailView;)Ljava/lang/Boolean; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigationrail.NavigationRailView) arg1).paddingTopSystemWindowInsets;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/navigationrail/NavigationRailView;Ljava/lang/Boolean;)Z */
    public static int access$100(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.navigationrail.NavigationRailView) arg1).shouldApplyWindowInsetPadding(arg2);
        return iA0;
    }

    /** access$200(Lcom/google/android/material/navigationrail/NavigationRailView;)Ljava/lang/Boolean; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigationrail.NavigationRailView) arg1).paddingBottomSystemWindowInsets;
        return arg1;
    }

    /** applyWindowInsets()V */
    public static void applyWindowInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.navigationrail.NavigationRailView$1.$allocate();
        ((api.com.google.android.material.navigationrail.NavigationRailView$1) o0).$init(self);
        api.com.google.android.material.internal.ViewUtils.doOnApplyWindowInsets(self, o0);
        return;
    }

    /** getNavigationRailMenuView()Lcom/google/android/material/navigationrail/NavigationRailMenuView; */
    public static Object getNavigationRailMenuView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).getMenuView();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.navigationrail.NavigationRailMenuView.class);
        return o0;
    }

    /** isHeaderViewVisible()Z */
    public static int isHeaderViewVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).headerView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i1 = 8;
                    if (i0 == i1) { block = 3; continue; }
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

    /** makeMinWidthSpec(I)I */
    public static int makeMinWidthSpec(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getSuggestedMinimumWidth();
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i2 = 0x40000000;
                    if (i1 == i2) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i1 = i1 + i3;
                    i0 = i0 + i1;
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg1 = api.java.lang.Math.min(arg1, i0);
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i2);
                case 3:
                    return arg1;
            }
        }
    }

    /** shouldApplyWindowInsetPadding(Ljava/lang/Boolean;)Z */
    public static int shouldApplyWindowInsetPadding(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 3; continue;
                case 2:
                    iA1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                case 3:
                    return iA1;
            }
        }
    }

    /** addHeaderView(I)V */
    public static void addHeaderView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o0 = api.android.view.LayoutInflater.from(o0);
        i1 = 0;
        o1 = null;
        oA1 = ((api.android.view.LayoutInflater) o0).inflate(arg1, self, i1);
        ((api.com.google.android.material.navigationrail.NavigationRailView) self).addHeaderView(oA1);
        return;
    }

    /** addHeaderView(Landroid/view/View;)V */
    public static void addHeaderView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.com.google.android.material.navigationrail.NavigationRailView) self).removeHeaderView();
        ((api.com.google.android.material.navigationrail.NavigationRailView) self).headerView = arg1;
        o0 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i1 = -2;
        ((api.android.widget.FrameLayout$LayoutParams) o0).$init(i1, i1);
        i1 = 49;
        ((api.android.widget.FrameLayout$LayoutParams) o0).gravity = i1;
        i1 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).topMargin;
        ((api.android.widget.FrameLayout$LayoutParams) o0).topMargin = i1;
        i1 = 0;
        o1 = null;
        ((api.android.view.ViewGroup) self).addView(arg1, i1, o0);
        return;
    }

    /** createNavigationBarMenuView(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarMenuView; */
    public static Object createNavigationBarMenuView(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).createNavigationBarMenuView(arg1);
        return arg1;
    }

    /** createNavigationBarMenuView(Landroid/content/Context;)Lcom/google/android/material/navigationrail/NavigationRailMenuView; */
    public static Object createNavigationBarMenuView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.navigationrail.NavigationRailMenuView.$allocate();
        ((api.com.google.android.material.navigationrail.NavigationRailMenuView) o0).$init(arg1);
        return o0;
    }

    /** getHeaderView()Landroid/view/View; */
    public static Object getHeaderView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).headerView;
        return o0;
    }

    /** getItemMinimumHeight()I */
    public static int getItemMinimumHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).getMenuView();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.navigationrail.NavigationRailMenuView.class);
        i0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) o0).getItemMinimumHeight();
        return i0;
    }

    /** getMaxItemCount()I */
    public static int getMaxItemCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = 7;
        return i0;
    }

    /** getMenuGravity()I */
    public static int getMenuGravity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).getNavigationRailMenuView();
        i0 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) o0).getMenuGravity();
        return i0;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).getNavigationRailMenuView();
                    arg2 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).isHeaderViewVisible();
                    arg3 = 0;
                    oA3 = null;
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).headerView;
                    arg2 = ((api.android.view.View) oA2).getBottom();
                    arg4 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).topMargin;
                    arg2 = arg2 + arg4;
                    arg4 = ((api.android.view.View) oA1).getTop();
                    if (arg4 >= arg2) { block = 5; continue; }
                case 2:
                    arg3 = arg2 - arg4;
                    block = 5; continue;
                case 3:
                    arg2 = ((api.com.google.android.material.navigationrail.NavigationRailMenuView) oA1).isTopGravity();
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    arg3 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).topMargin;
                case 5:
                    if (arg3 <= 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.android.view.View) oA1).getLeft();
                    arg4 = ((api.android.view.View) oA1).getTop();
                    arg4 = arg4 + arg3;
                    arg5 = ((api.android.view.View) oA1).getRight();
                    i0 = ((api.android.view.View) oA1).getBottom();
                    i0 = i0 + arg3;
                    ((api.android.view.View) oA1).layout(arg2, arg4, arg5, i0);
                case 7:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).makeMinWidthSpec(arg1);
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    arg2 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).isHeaderViewVisible();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    o0 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).headerView;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    arg2 = arg2 - i0;
                    i0 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).topMargin;
                    arg2 = arg2 - i0;
                    i0 = -2147483648;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i0);
                    o0 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).getNavigationRailMenuView();
                    ((api.android.view.ViewGroup) self).measureChild(o0, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** removeHeaderView()V */
    public static void removeHeaderView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).headerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.navigationrail.NavigationRailView) self).headerView = o0;
                case 2:
                    return;
            }
        }
    }

    /** setItemMinimumHeight(I)V */
    public static void setItemMinimumHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).getMenuView();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.navigationrail.NavigationRailMenuView.class);
        ((api.com.google.android.material.navigationrail.NavigationRailMenuView) o0).setItemMinimumHeight(arg1);
        return;
    }

    /** setMenuGravity(I)V */
    public static void setMenuGravity(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigationrail.NavigationRailView) self).getNavigationRailMenuView();
        ((api.com.google.android.material.navigationrail.NavigationRailMenuView) o0).setMenuGravity(arg1);
        return;
    }
}
