package lowered.com.google.android.material.bottomnavigation;

/** BottomNavigationView.java (com.google.android.material.bottomnavigation.BottomNavigationView) */
public final class BottomNavigationView {
    public static final int MAX_ITEM_COUNT = 5;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomnavigation.BottomNavigationView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.bottomNavigationStyle;
        ((api.com.google.android.material.bottomnavigation.BottomNavigationView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Design_BottomNavigationView;
        ((api.com.google.android.material.bottomnavigation.BottomNavigationView) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.navigation.NavigationBarView) self).$init(arg1, arg2, arg3, arg4);
                    arg1 = ((api.android.view.View) self).getContext();
                    o2 = api.com.google.android.material.R$styleable.BottomNavigationView;
                    i6 = 0;
                    o6 = null;
                    o5 = new int[i6];
                    o0 = arg1;
                    o1 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.BottomNavigationView_itemHorizontalTranslationEnabled;
                    arg4 = 1;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getBoolean(arg3, arg4);
                    ((api.com.google.android.material.bottomnavigation.BottomNavigationView) self).setItemHorizontalTranslationEnabled(arg3);
                    arg3 = api.com.google.android.material.R$styleable.BottomNavigationView_android_minHeight;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.com.google.android.material.R$styleable.BottomNavigationView_android_minHeight;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDimensionPixelSize(arg3, i6);
                    ((api.android.view.View) self).setMinimumHeight(arg3);
                case 2:
                    arg3 = api.com.google.android.material.R$styleable.BottomNavigationView_compatShadowEnabled;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getBoolean(arg3, arg4);
                    if (arg3 == 0) { block = 5; continue; }
                case 3:
                    arg3 = ((api.com.google.android.material.bottomnavigation.BottomNavigationView) self).shouldDrawCompatibilityTopDivider();
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.bottomnavigation.BottomNavigationView) self).addCompatibilityTopDivider(arg1);
                case 5:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg2).recycle();
                    ((api.com.google.android.material.bottomnavigation.BottomNavigationView) self).applyWindowInsets();
                    return;
            }
        }
    }

    /** addCompatibilityTopDivider(Landroid/content/Context;)V */
    public static void addCompatibilityTopDivider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = api.android.view.View.$allocate();
        ((api.android.view.View) o0).$init(arg1);
        i1 = api.com.google.android.material.R$color.design_bottom_navigation_shadow_color;
        iA1 = api.androidx.core.content.ContextCompat.getColor(arg1, i1);
        ((api.android.view.View) o0).setBackgroundColor(iA1);
        arg1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getResources();
        i2 = api.com.google.android.material.R$dimen.design_bottom_navigation_shadow_height;
        i1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(i2);
        i2 = -1;
        ((api.android.widget.FrameLayout$LayoutParams) arg1).$init(i2, i1);
        ((api.android.view.View) o0).setLayoutParams(arg1);
        ((api.android.view.ViewGroup) self).addView(o0);
        return;
    }

    /** applyWindowInsets()V */
    public static void applyWindowInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.bottomnavigation.BottomNavigationView$1.$allocate();
        ((api.com.google.android.material.bottomnavigation.BottomNavigationView$1) o0).$init(self);
        api.com.google.android.material.internal.ViewUtils.doOnApplyWindowInsets(self, o0);
        return;
    }

    /** makeMinHeightSpec(I)I */
    public static int makeMinHeightSpec(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getSuggestedMinimumHeight();
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i2 = 0x40000000;
                    if (i1 == i2) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i3 = ((api.android.view.View) self).getPaddingBottom();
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

    /** shouldDrawCompatibilityTopDivider()Z */
    public static int shouldDrawCompatibilityTopDivider(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** createNavigationBarMenuView(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarMenuView; */
    public static Object createNavigationBarMenuView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.bottomnavigation.BottomNavigationMenuView.$allocate();
        ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) o0).$init(arg1);
        return o0;
    }

    /** getMaxItemCount()I */
    public static int getMaxItemCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = 5;
        return i0;
    }

    /** isItemHorizontalTranslationEnabled()Z */
    public static int isItemHorizontalTranslationEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).getMenuView();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.bottomnavigation.BottomNavigationMenuView.class);
        i0 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) o0).isItemHorizontalTranslationEnabled();
        return i0;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        arg2 = ((api.com.google.android.material.bottomnavigation.BottomNavigationView) self).makeMinHeightSpec(arg2);
        ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
        return;
    }

    /** setItemHorizontalTranslationEnabled(Z)V */
    public static void setItemHorizontalTranslationEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).getMenuView();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.bottomnavigation.BottomNavigationMenuView.class);
                    i1 = ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) o0).isItemHorizontalTranslationEnabled();
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.bottomnavigation.BottomNavigationMenuView) o0).setItemHorizontalTranslationEnabled(arg1);
                    oA1 = ((api.com.google.android.material.navigation.NavigationBarView) self).getPresenter();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) oA1).updateMenuView(i0);
                case 2:
                    return;
            }
        }
    }

    /** setOnNavigationItemReselectedListener(Lcom/google/android/material/bottomnavigation/BottomNavigationView$OnNavigationItemReselectedListener;)V */
    public static void setOnNavigationItemReselectedListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarView) self).setOnItemReselectedListener(arg1);
        return;
    }

    /** setOnNavigationItemSelectedListener(Lcom/google/android/material/bottomnavigation/BottomNavigationView$OnNavigationItemSelectedListener;)V */
    public static void setOnNavigationItemSelectedListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarView) self).setOnItemSelectedListener(arg1);
        return;
    }
}
