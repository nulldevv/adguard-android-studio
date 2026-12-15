package lowered.com.google.android.material.navigation;

/** NavigationBarView.java (com.google.android.material.navigation.NavigationBarView) */
public abstract class NavigationBarView {
    public static final int LABEL_VISIBILITY_AUTO = -1;
    public static final int LABEL_VISIBILITY_LABELED = 1;
    public static final int LABEL_VISIBILITY_SELECTED = 0;
    public static final int LABEL_VISIBILITY_UNLABELED = 2;
    public static final int MENU_PRESENTER_ID = 1;
    /** Lcom/google/android/material/navigation/NavigationBarMenu; */
    public Object menu;
    /** Landroid/view/MenuInflater; */
    public Object menuInflater;
    /** Lcom/google/android/material/navigation/NavigationBarMenuView; */
    public Object menuView;
    /** Lcom/google/android/material/navigation/NavigationBarPresenter; */
    public Object presenter;
    /** Lcom/google/android/material/navigation/NavigationBarView$OnItemReselectedListener; */
    public Object reselectedListener;
    /** Lcom/google/android/material/navigation/NavigationBarView$OnItemSelectedListener; */
    public Object selectedListener;

    /** createNavigationBarMenuView(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarMenuView; */
    public abstract Object createNavigationBarMenuView(Object arg1);

    /** getMaxItemCount()I */
    public abstract int getMaxItemCount();

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, arg4);
                    ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
                    arg1 = api.com.google.android.material.navigation.NavigationBarPresenter.$allocate();
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) arg1).$init();
                    ((api.com.google.android.material.navigation.NavigationBarView) self).presenter = arg1;
                    o6 = ((api.android.view.View) self).getContext();
                    o2 = api.com.google.android.material.R$styleable.NavigationBarView;
                    i0 = api.com.google.android.material.R$styleable.NavigationBarView_itemTextAppearanceInactive;
                    i1 = api.com.google.android.material.R$styleable.NavigationBarView_itemTextAppearanceActive;
                    o5 = new int[] {i0, i1};
                    o0 = o6;
                    o1 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(o0, o1, o2, i3, i4, o5);
                    oA3 = api.com.google.android.material.navigation.NavigationBarMenu.$allocate();
                    oA4 = ((api.java.lang.Object) self).$getClass();
                    i0 = ((api.com.google.android.material.navigation.NavigationBarView) self).getMaxItemCount();
                    ((api.com.google.android.material.navigation.NavigationBarMenu) oA3).$init(o6, oA4, i0);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).menu = oA3;
                    oA4 = ((api.com.google.android.material.navigation.NavigationBarView) self).createNavigationBarMenuView(o6);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).menuView = oA4;
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) arg1).setMenuView(oA4);
                    i0 = 1;
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) arg1).setId(i0);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) oA4).setPresenter(arg1);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA3).addMenuPresenter(arg1);
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) arg1).initForMenu(o1, oA3);
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemIconTint;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemIconTint;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getColorStateList(iA1);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) oA4).setIconTintList(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0x1010038;
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) oA4).createDefaultColorStateList(iA1);
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) oA4).setIconTintList(arg1);
                case 3:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemIconSize;
                    o1 = ((api.android.view.View) self).getResources();
                    i2 = api.com.google.android.material.R$dimen.mtrl_navigation_bar_item_default_icon_size;
                    i1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(i2);
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDimensionPixelSize(iA1, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemIconSize(iA1);
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemTextAppearanceInactive;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    i1 = 0;
                    o1 = null;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemTextAppearanceInactive;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getResourceId(iA1, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemTextAppearanceInactive(iA1);
                case 5:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemTextAppearanceActive;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemTextAppearanceActive;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getResourceId(iA1, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemTextAppearanceActive(iA1);
                case 7:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemTextColor;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemTextColor;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getColorStateList(iA1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemTextColor(arg1);
                case 9:
                    arg1 = ((api.android.view.View) self).getBackground();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.android.view.View) self).getBackground();
                    iA1 = (arg1 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarView) self).createMaterialShapeDrawableBackground(o6);
                    api.androidx.core.view.ViewCompat.setBackground(self, arg1);
                case 12:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemPaddingTop;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemPaddingTop;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDimensionPixelSize(iA1, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemPaddingTop(iA1);
                case 14:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemPaddingBottom;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemPaddingBottom;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDimensionPixelSize(iA1, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemPaddingBottom(iA1);
                case 16:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_elevation;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_elevation;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDimensionPixelSize(iA1, i1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setElevation(Float.intBitsToFloat(iA1));
                case 18:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_backgroundTint;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o6, arg2, iA1);
                    o2 = ((api.android.view.View) self).getBackground();
                    o2 = ((api.android.graphics.drawable.Drawable) o2).mutate();
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o2, arg1);
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_labelVisibilityMode;
                    i2 = -1;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInteger(iA1, i2);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setLabelVisibilityMode(iA1);
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemBackground;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getResourceId(iA1, i1);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) oA4).setItemBackgroundRes(iA1);
                    block = 21; continue;
                case 20:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemRippleColor;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o6, arg2, iA1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemRippleColor(arg1);
                case 21:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_itemActiveIndicatorStyle;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getResourceId(iA1, i1);
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemActiveIndicatorEnabled(i0);
                    o0 = api.com.google.android.material.R$styleable.NavigationBarActiveIndicator;
                    arg1 = ((api.android.content.Context) o6).obtainStyledAttributes(iA1, o0);
                    i0 = api.com.google.android.material.R$styleable.NavigationBarActiveIndicator_android_width;
                    i0 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i0, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemActiveIndicatorWidth(i0);
                    i0 = api.com.google.android.material.R$styleable.NavigationBarActiveIndicator_android_height;
                    i0 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i0, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemActiveIndicatorHeight(i0);
                    i0 = api.com.google.android.material.R$styleable.NavigationBarActiveIndicator_marginHorizontal;
                    i0 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i0, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemActiveIndicatorMarginHorizontal(i0);
                    i0 = api.com.google.android.material.R$styleable.NavigationBarActiveIndicator_android_color;
                    o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o6, arg1, i0);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemActiveIndicatorColor(o0);
                    i0 = api.com.google.android.material.R$styleable.NavigationBarActiveIndicator_shapeAppearance;
                    i0 = ((api.android.content.res.TypedArray) arg1).getResourceId(i0, i1);
                    o0 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o6, i0, i1);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).build();
                    ((api.com.google.android.material.navigation.NavigationBarView) self).setItemActiveIndicatorShapeAppearance(o0);
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 23:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_menu;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 25; continue; }
                case 24:
                    iA1 = api.com.google.android.material.R$styleable.NavigationBarView_menu;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getResourceId(iA1, i1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).inflateMenu(iA1);
                case 25:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg2).recycle();
                    ((api.android.view.ViewGroup) self).addView(oA4);
                    arg1 = api.com.google.android.material.navigation.NavigationBarView$1.$allocate();
                    ((api.com.google.android.material.navigation.NavigationBarView$1) arg1).$init(self);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) oA3).setCallback(arg1);
                    return;
            }
        }
    }

    /** access$000(Lcom/google/android/material/navigation/NavigationBarView;)Lcom/google/android/material/navigation/NavigationBarView$OnItemReselectedListener; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigation.NavigationBarView) arg1).reselectedListener;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/navigation/NavigationBarView;)Lcom/google/android/material/navigation/NavigationBarView$OnItemSelectedListener; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigation.NavigationBarView) arg1).selectedListener;
        return arg1;
    }

    /** createMaterialShapeDrawableBackground(Landroid/content/Context;)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object createMaterialShapeDrawableBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init();
                    o1 = ((api.android.view.View) self).getBackground();
                    i2 = (o1 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.drawable.ColorDrawable.class);
                    i1 = ((api.android.graphics.drawable.ColorDrawable) o1).getColor();
                    o1 = api.android.content.res.ColorStateList.valueOf(i1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(o1);
                case 2:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).initializeElevationOverlay(arg1);
                    return o0;
            }
        }
    }

    /** getMenuInflater()Landroid/view/MenuInflater; */
    public static Object getMenuInflater(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuInflater;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.view.SupportMenuInflater.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.view.SupportMenuInflater) o0).$init(o1);
                    ((api.com.google.android.material.navigation.NavigationBarView) self).menuInflater = o0;
                case 2:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuInflater;
                    return o0;
            }
        }
    }

    /** getBadge(I)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object getBadge(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        oA1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getBadge(arg1);
        return oA1;
    }

    /** getItemActiveIndicatorColor()Landroid/content/res/ColorStateList; */
    public static Object getItemActiveIndicatorColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemActiveIndicatorColor();
        return o0;
    }

    /** getItemActiveIndicatorHeight()I */
    public static int getItemActiveIndicatorHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemActiveIndicatorHeight();
        return i0;
    }

    /** getItemActiveIndicatorMarginHorizontal()I */
    public static int getItemActiveIndicatorMarginHorizontal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemActiveIndicatorMarginHorizontal();
        return i0;
    }

    /** getItemActiveIndicatorShapeAppearance()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getItemActiveIndicatorShapeAppearance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemActiveIndicatorShapeAppearance();
        return o0;
    }

    /** getItemActiveIndicatorWidth()I */
    public static int getItemActiveIndicatorWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemActiveIndicatorWidth();
        return i0;
    }

    /** getItemBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getItemBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemBackground();
        return o0;
    }

    /** getItemBackgroundResource()I */
    public static int getItemBackgroundResource(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemBackgroundRes();
        return i0;
    }

    /** getItemIconSize()I */
    public static int getItemIconSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemIconSize();
        return i0;
    }

    /** getItemIconTintList()Landroid/content/res/ColorStateList; */
    public static Object getItemIconTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getIconTintList();
        return o0;
    }

    /** getItemPaddingBottom()I */
    public static int getItemPaddingBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemPaddingBottom();
        return i0;
    }

    /** getItemPaddingTop()I */
    public static int getItemPaddingTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemPaddingTop();
        return i0;
    }

    /** getItemRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getItemRippleColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemRippleColor();
        return o0;
    }

    /** getItemTextAppearanceActive()I */
    public static int getItemTextAppearanceActive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemTextAppearanceActive();
        return i0;
    }

    /** getItemTextAppearanceInactive()I */
    public static int getItemTextAppearanceInactive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemTextAppearanceInactive();
        return i0;
    }

    /** getItemTextColor()Landroid/content/res/ColorStateList; */
    public static Object getItemTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        o0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemTextColor();
        return o0;
    }

    /** getLabelVisibilityMode()I */
    public static int getLabelVisibilityMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getLabelVisibilityMode();
        return i0;
    }

    /** getMenu()Landroid/view/Menu; */
    public static Object getMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menu;
        return o0;
    }

    /** getMenuView()Landroidx/appcompat/view/menu/MenuView; */
    public static Object getMenuView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        return o0;
    }

    /** getOrCreateBadge(I)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object getOrCreateBadge(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        oA1 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getOrCreateBadge(arg1);
        return oA1;
    }

    /** getPresenter()Lcom/google/android/material/navigation/NavigationBarPresenter; */
    public static Object getPresenter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).presenter;
        return o0;
    }

    /** getSelectedItemId()I */
    public static int getSelectedItemId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getSelectedItemId();
        return i0;
    }

    /** inflateMenu(I)V */
    public static void inflateMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).presenter;
        i1 = 1;
        ((api.com.google.android.material.navigation.NavigationBarPresenter) o0).setUpdateSuspended(i1);
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).getMenuInflater();
        o2 = ((api.com.google.android.material.navigation.NavigationBarView) self).menu;
        ((api.android.view.MenuInflater) o0).inflate(arg1, o2);
        oA1 = ((api.com.google.android.material.navigation.NavigationBarView) self).presenter;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.navigation.NavigationBarPresenter) oA1).setUpdateSuspended(i0);
        oA1 = ((api.com.google.android.material.navigation.NavigationBarView) self).presenter;
        ((api.com.google.android.material.navigation.NavigationBarPresenter) oA1).updateMenuView(i1);
        return;
    }

    /** isItemActiveIndicatorEnabled()Z */
    public static int isItemActiveIndicatorEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getItemActiveIndicatorEnabled();
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self);
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.navigation.NavigationBarView$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.navigation.NavigationBarView$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menu;
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarView$SavedState) arg1).menuPresenterState;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).restorePresenterStates(arg1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.com.google.android.material.navigation.NavigationBarView$SavedState.$allocate();
        ((api.com.google.android.material.navigation.NavigationBarView$SavedState) o1).$init(o0);
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        ((api.com.google.android.material.navigation.NavigationBarView$SavedState) o1).menuPresenterState = o0;
        o2 = ((api.com.google.android.material.navigation.NavigationBarView) self).menu;
        ((api.androidx.appcompat.view.menu.MenuBuilder) o2).savePresenterStates(o0);
        return o1;
    }

    /** removeBadge(I)V */
    public static void removeBadge(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).removeBadge(arg1);
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        api.com.google.android.material.shape.MaterialShapeUtils.setElevation(self, Float.intBitsToFloat(bits1));
        return;
    }

    /** setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V */
    public static void setItemActiveIndicatorColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemActiveIndicatorColor(arg1);
        return;
    }

    /** setItemActiveIndicatorEnabled(Z)V */
    public static void setItemActiveIndicatorEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemActiveIndicatorEnabled(arg1);
        return;
    }

    /** setItemActiveIndicatorHeight(I)V */
    public static void setItemActiveIndicatorHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemActiveIndicatorHeight(arg1);
        return;
    }

    /** setItemActiveIndicatorMarginHorizontal(I)V */
    public static void setItemActiveIndicatorMarginHorizontal(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemActiveIndicatorMarginHorizontal(arg1);
        return;
    }

    /** setItemActiveIndicatorShapeAppearance(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setItemActiveIndicatorShapeAppearance(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemActiveIndicatorShapeAppearance(arg1);
        return;
    }

    /** setItemActiveIndicatorWidth(I)V */
    public static void setItemActiveIndicatorWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemActiveIndicatorWidth(arg1);
        return;
    }

    /** setItemBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setItemBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemBackground(arg1);
        return;
    }

    /** setItemBackgroundResource(I)V */
    public static void setItemBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemBackgroundRes(arg1);
        return;
    }

    /** setItemIconSize(I)V */
    public static void setItemIconSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemIconSize(arg1);
        return;
    }

    /** setItemIconSizeRes(I)V */
    public static void setItemIconSizeRes(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.navigation.NavigationBarView) self).setItemIconSize(arg1);
        return;
    }

    /** setItemIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setItemIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setIconTintList(arg1);
        return;
    }

    /** setItemOnTouchListener(ILandroid/view/View$OnTouchListener;)V */
    public static void setItemOnTouchListener(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemOnTouchListener(arg1, arg2);
        return;
    }

    /** setItemPaddingBottom(I)V */
    public static void setItemPaddingBottom(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemPaddingBottom(arg1);
        return;
    }

    /** setItemPaddingTop(I)V */
    public static void setItemPaddingTop(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemPaddingTop(arg1);
        return;
    }

    /** setItemRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setItemRippleColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemRippleColor(arg1);
        return;
    }

    /** setItemTextAppearanceActive(I)V */
    public static void setItemTextAppearanceActive(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemTextAppearanceActive(arg1);
        return;
    }

    /** setItemTextAppearanceInactive(I)V */
    public static void setItemTextAppearanceInactive(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemTextAppearanceInactive(arg1);
        return;
    }

    /** setItemTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setItemTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
        ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setItemTextColor(arg1);
        return;
    }

    /** setLabelVisibilityMode(I)V */
    public static void setLabelVisibilityMode(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
                    i0 = ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).getLabelVisibilityMode();
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menuView;
                    ((api.com.google.android.material.navigation.NavigationBarMenuView) o0).setLabelVisibilityMode(arg1);
                    oA1 = ((api.com.google.android.material.navigation.NavigationBarView) self).presenter;
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.navigation.NavigationBarPresenter) oA1).updateMenuView(i0);
                case 2:
                    return;
            }
        }
    }

    /** setOnItemReselectedListener(Lcom/google/android/material/navigation/NavigationBarView$OnItemReselectedListener;)V */
    public static void setOnItemReselectedListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarView) self).reselectedListener = arg1;
        return;
    }

    /** setOnItemSelectedListener(Lcom/google/android/material/navigation/NavigationBarView$OnItemSelectedListener;)V */
    public static void setOnItemSelectedListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationBarView) self).selectedListener = arg1;
        return;
    }

    /** setSelectedItemId(I)V */
    public static void setSelectedItemId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menu;
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).findItem(arg1);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) self).menu;
                    o1 = ((api.com.google.android.material.navigation.NavigationBarView) self).presenter;
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).performItemAction(oA1, o1, i2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.android.view.MenuItem) oA1).setChecked(i0);
                case 3:
                    return;
            }
        }
    }
}
