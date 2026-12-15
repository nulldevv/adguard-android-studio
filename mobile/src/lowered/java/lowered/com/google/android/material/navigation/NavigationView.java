package lowered.com.google.android.material.navigation;

/** NavigationView.java (com.google.android.material.navigation.NavigationView) */
public final class NavigationView {
    /** [I */
    public static int[] CHECKED_STATE_SET;
    public static final int DEF_STYLE_RES = 0;
    /** [I */
    public static int[] DISABLED_STATE_SET;
    public static final int PRESENTER_NAVIGATION_VIEW_ID = 1;
    public boolean bottomInsetScrimEnabled;
    public int drawerLayoutCornerSize;
    public int layoutGravity;
    /** Lcom/google/android/material/navigation/NavigationView$OnNavigationItemSelectedListener; */
    public Object listener;
    public int maxWidth;
    /** Lcom/google/android/material/internal/NavigationMenu; */
    public Object menu;
    /** Landroid/view/MenuInflater; */
    public Object menuInflater;
    /** Landroid/view/ViewTreeObserver$OnGlobalLayoutListener; */
    public Object onGlobalLayoutListener;
    /** Lcom/google/android/material/internal/NavigationMenuPresenter; */
    public Object presenter;
    /** Landroid/graphics/RectF; */
    public Object shapeClipBounds;
    /** Landroid/graphics/Path; */
    public Object shapeClipPath;
    /** [I */
    public int[] tmpLocation;
    public boolean topInsetScrimEnabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.com.google.android.material.navigation.NavigationView.CHECKED_STATE_SET = o0;
        i0 = -16842910;
        o0 = new int[] {i0};
        api.com.google.android.material.navigation.NavigationView.DISABLED_STATE_SET = o0;
        i0 = api.com.google.android.material.R$style.Widget_Design_NavigationView;
        api.com.google.android.material.navigation.NavigationView.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.navigation.NavigationView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.navigationViewStyle;
        ((api.com.google.android.material.navigation.NavigationView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o7 = arg2;
                    i8 = arg3;
                    i9 = api.com.google.android.material.navigation.NavigationView.DEF_STYLE_RES;
                    o1 = arg1;
                    o1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(o1, o7, i8, i9);
                    ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) o0).$init(o1, o7, i8);
                    o10 = api.com.google.android.material.internal.NavigationMenuPresenter.$allocate();
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).$init();
                    ((api.com.google.android.material.navigation.NavigationView) o0).presenter = o10;
                    i1 = 2;
                    o1 = new int[i1];
                    ((api.com.google.android.material.navigation.NavigationView) o0).tmpLocation = o1;
                    i11 = 1;
                    ((api.com.google.android.material.navigation.NavigationView) o0).topInsetScrimEnabled = i11;
                    ((api.com.google.android.material.navigation.NavigationView) o0).bottomInsetScrimEnabled = i11;
                    i12 = 0;
                    o12 = null;
                    ((api.com.google.android.material.navigation.NavigationView) o0).layoutGravity = i12;
                    ((api.com.google.android.material.navigation.NavigationView) o0).drawerLayoutCornerSize = i12;
                    o1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o1).$init();
                    ((api.com.google.android.material.navigation.NavigationView) o0).shapeClipBounds = o1;
                    o13 = ((api.android.view.View) self).getContext();
                    o14 = api.com.google.android.material.internal.NavigationMenu.$allocate();
                    ((api.com.google.android.material.internal.NavigationMenu) o14).$init(o13);
                    ((api.com.google.android.material.navigation.NavigationView) o0).menu = o14;
                    o3 = api.com.google.android.material.R$styleable.NavigationView;
                    o6 = new int[i12];
                    o1 = o13;
                    o2 = arg2;
                    i4 = arg3;
                    i5 = i9;
                    o1 = api.com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(o1, o2, o3, i4, i5, o6);
                    i2 = api.com.google.android.material.R$styleable.NavigationView_android_background;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_android_background;
                    o2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDrawable(i2);
                    api.androidx.core.view.ViewCompat.setBackground(o0, o2);
                case 2:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_drawerLayoutCornerSize;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i2, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).drawerLayoutCornerSize = i2;
                    i2 = api.com.google.android.material.R$styleable.NavigationView_android_layout_gravity;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getInt(i2, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).layoutGravity = i2;
                    o2 = ((api.android.view.View) self).getBackground();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.android.view.View) self).getBackground();
                    i2 = (o2 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o13, o7, i8, i9);
                    o2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o2).build();
                    o3 = ((api.android.view.View) self).getBackground();
                    o4 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o4).$init(o2);
                    i2 = (o3 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.android.graphics.drawable.ColorDrawable.class);
                    i2 = ((api.android.graphics.drawable.ColorDrawable) o3).getColor();
                    o2 = api.android.content.res.ColorStateList.valueOf(i2);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o4).setFillColor(o2);
                case 6:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o4).initializeElevationOverlay(o13);
                    api.androidx.core.view.ViewCompat.setBackground(o0, o4);
                case 7:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_elevation;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_elevation;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i2, i12);
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setElevation(Float.intBitsToFloat(i2));
                case 9:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_android_fitsSystemWindows;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i2, i12);
                    ((api.android.view.View) o0).setFitsSystemWindows(i2);
                    i2 = api.com.google.android.material.R$styleable.NavigationView_android_maxWidth;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i2, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).maxWidth = i2;
                    i2 = api.com.google.android.material.R$styleable.NavigationView_subheaderColor;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i2);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_subheaderColor;
                    o2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i2);
                    block = 12; continue;
                case 11:
                    o2 = o3;
                case 12:
                    i4 = api.com.google.android.material.R$styleable.NavigationView_subheaderTextAppearance;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i4);
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    i4 = api.com.google.android.material.R$styleable.NavigationView_subheaderTextAppearance;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i4, i12);
                    block = 15; continue;
                case 14:
                    i4 = i12;
                case 15:
                    i5 = 0x1010038;
                    if (i4 != 0) { block = 18; continue; }
                case 16:
                    if (o2 != null) { block = 18; continue; }
                case 17:
                    o2 = ((api.com.google.android.material.navigation.NavigationView) o0).createDefaultColorStateList(i5);
                case 18:
                    i6 = api.com.google.android.material.R$styleable.NavigationView_itemIconTint;
                    i6 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i6);
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    i5 = api.com.google.android.material.R$styleable.NavigationView_itemIconTint;
                    o5 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i5);
                    block = 21; continue;
                case 20:
                    o5 = ((api.com.google.android.material.navigation.NavigationView) o0).createDefaultColorStateList(i5);
                case 21:
                    i6 = api.com.google.android.material.R$styleable.NavigationView_itemTextAppearance;
                    i6 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i6);
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    i6 = api.com.google.android.material.R$styleable.NavigationView_itemTextAppearance;
                    i6 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i6, i12);
                    block = 24; continue;
                case 23:
                    i6 = i12;
                case 24:
                    i7 = api.com.google.android.material.R$styleable.NavigationView_itemIconSize;
                    i7 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i7);
                    if (i7 == 0) { block = 26; continue; }
                case 25:
                    i7 = api.com.google.android.material.R$styleable.NavigationView_itemIconSize;
                    i7 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i7, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setItemIconSize(i7);
                case 26:
                    i7 = api.com.google.android.material.R$styleable.NavigationView_itemTextColor;
                    i7 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i7);
                    if (i7 == 0) { block = 28; continue; }
                case 27:
                    i7 = api.com.google.android.material.R$styleable.NavigationView_itemTextColor;
                    o7 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i7);
                    block = 29; continue;
                case 28:
                    o7 = o3;
                case 29:
                    if (i6 != 0) { block = 32; continue; }
                case 30:
                    if (o7 != null) { block = 32; continue; }
                case 31:
                    i7 = 0x1010036;
                    o7 = ((api.com.google.android.material.navigation.NavigationView) o0).createDefaultColorStateList(i7);
                case 32:
                    i8 = api.com.google.android.material.R$styleable.NavigationView_itemBackground;
                    o8 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDrawable(i8);
                    if (o8 != null) { block = 36; continue; }
                case 33:
                    i9 = ((api.com.google.android.material.navigation.NavigationView) o0).hasShapeAppearance(o1);
                    if (i9 == 0) { block = 36; continue; }
                case 34:
                    o8 = ((api.com.google.android.material.navigation.NavigationView) o0).createDefaultItemBackground(o1);
                    i9 = api.com.google.android.material.R$styleable.NavigationView_itemRippleColor;
                    o9 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o13, o1, i9);
                    if (o9 == null) { block = 36; continue; }
                case 35:
                    o15 = ((api.com.google.android.material.navigation.NavigationView) o0).createDefaultItemDrawable(o1, o3);
                    o11 = api.android.graphics.drawable.RippleDrawable.$allocate();
                    o9 = api.com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(o9);
                    ((api.android.graphics.drawable.RippleDrawable) o11).$init(o9, o3, o15);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setItemForeground(o11);
                case 36:
                    i3 = api.com.google.android.material.R$styleable.NavigationView_itemHorizontalPadding;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 38; continue; }
                case 37:
                    i3 = api.com.google.android.material.R$styleable.NavigationView_itemHorizontalPadding;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setItemHorizontalPadding(i3);
                case 38:
                    i3 = api.com.google.android.material.R$styleable.NavigationView_itemVerticalPadding;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 40; continue; }
                case 39:
                    i3 = api.com.google.android.material.R$styleable.NavigationView_itemVerticalPadding;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setItemVerticalPadding(i3);
                case 40:
                    i3 = api.com.google.android.material.R$styleable.NavigationView_dividerInsetStart;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setDividerInsetStart(i3);
                    i3 = api.com.google.android.material.R$styleable.NavigationView_dividerInsetEnd;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setDividerInsetEnd(i3);
                    i3 = api.com.google.android.material.R$styleable.NavigationView_subheaderInsetStart;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setSubheaderInsetStart(i3);
                    i3 = api.com.google.android.material.R$styleable.NavigationView_subheaderInsetEnd;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setSubheaderInsetEnd(i3);
                    i3 = api.com.google.android.material.R$styleable.NavigationView_topInsetScrimEnabled;
                    i9 = ((api.com.google.android.material.navigation.NavigationView) o0).topInsetScrimEnabled;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i3, i9);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setTopInsetScrimEnabled(i3);
                    i3 = api.com.google.android.material.R$styleable.NavigationView_bottomInsetScrimEnabled;
                    i9 = ((api.com.google.android.material.navigation.NavigationView) o0).bottomInsetScrimEnabled;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i3, i9);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setBottomInsetScrimEnabled(i3);
                    i3 = api.com.google.android.material.R$styleable.NavigationView_itemIconPadding;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i12);
                    i9 = api.com.google.android.material.R$styleable.NavigationView_itemMaxLines;
                    i11 = 1;
                    i9 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getInt(i9, i11);
                    ((api.com.google.android.material.navigation.NavigationView) o0).setItemMaxLines(i9);
                    o9 = api.com.google.android.material.navigation.NavigationView$1.$allocate();
                    ((api.com.google.android.material.navigation.NavigationView$1) o9).$init(o0);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o14).setCallback(o9);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setId(i11);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).initForMenu(o13, o14);
                    if (i4 == 0) { block = 42; continue; }
                case 41:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setSubheaderTextAppearance(i4);
                case 42:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setSubheaderColor(o2);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setItemIconTintList(o5);
                    i2 = ((api.android.view.View) self).getOverScrollMode();
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setOverScrollMode(i2);
                    if (i6 == 0) { block = 44; continue; }
                case 43:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setItemTextAppearance(i6);
                case 44:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setItemTextColor(o7);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setItemBackground(o8);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).setItemIconPadding(i3);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o14).addMenuPresenter(o10);
                    o2 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o10).getMenuView(o0);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    ((api.android.view.ViewGroup) o0).addView(o2);
                    i2 = api.com.google.android.material.R$styleable.NavigationView_menu;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 46; continue; }
                case 45:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_menu;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i2, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).inflateMenu(i2);
                case 46:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_headerLayout;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 48; continue; }
                case 47:
                    i2 = api.com.google.android.material.R$styleable.NavigationView_headerLayout;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i2, i12);
                    ((api.com.google.android.material.navigation.NavigationView) o0).inflateHeaderView(i2);
                case 48:
                    ((api.androidx.appcompat.widget.TintTypedArray) o1).recycle();
                    ((api.com.google.android.material.navigation.NavigationView) self).setupInsetScrimsListener();
                    return;
            }
        }
    }

    /** access$000(Lcom/google/android/material/navigation/NavigationView;)[I */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigation.NavigationView) arg1).tmpLocation;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/navigation/NavigationView;)Lcom/google/android/material/internal/NavigationMenuPresenter; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.navigation.NavigationView) arg1).presenter;
        return arg1;
    }

    /** createDefaultColorStateList(I)Landroid/content/res/ColorStateList; */
    public static Object createDefaultColorStateList(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.view.View) self).getContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = 1;
                    arg1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(arg1, o0, i2);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    oA1 = ((api.android.view.View) self).getContext();
                    i3 = ((api.android.util.TypedValue) o0).resourceId;
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(oA1, i3);
                    o3 = ((api.android.view.View) self).getContext();
                    o3 = ((api.android.content.Context) o3).getTheme();
                    i4 = api.androidx.appcompat.R$attr.colorPrimary;
                    i2 = ((api.android.content.res.Resources$Theme) o3).resolveAttribute(i4, o0, i2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = ((api.android.util.TypedValue) o0).data;
                    i1 = ((api.android.content.res.ColorStateList) oA1).getDefaultColor();
                    o2 = api.android.content.res.ColorStateList.$allocate();
                    o3 = api.com.google.android.material.navigation.NavigationView.DISABLED_STATE_SET;
                    o4 = api.com.google.android.material.navigation.NavigationView.CHECKED_STATE_SET;
                    o5 = api.android.widget.FrameLayout.EMPTY_STATE_SET;
                    o4 = new int[][] {(int[]) o3, (int[]) o4, (int[]) o5};
                    arg1 = ((api.android.content.res.ColorStateList) oA1).getColorForState(o3, i1);
                    oA1 = new int[] {arg1, i0, i1};
                    ((api.android.content.res.ColorStateList) o2).$init(o4, oA1);
                    return o2;
            }
        }
    }

    /** createDefaultItemBackground(Landroidx/appcompat/widget/TintTypedArray;)Landroid/graphics/drawable/Drawable; */
    public static Object createDefaultItemBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.android.view.View) self).getContext();
        i1 = api.com.google.android.material.R$styleable.NavigationView_itemShapeFillColor;
        o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o0, arg1, i1);
        arg1 = ((api.com.google.android.material.navigation.NavigationView) self).createDefaultItemDrawable(arg1, o0);
        return arg1;
    }

    /** createDefaultItemDrawable(Landroidx/appcompat/widget/TintTypedArray;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable; */
    public static Object createDefaultItemDrawable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        i0 = api.com.google.android.material.R$styleable.NavigationView_itemShapeAppearance;
        i1 = 0;
        o1 = null;
        i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i0, i1);
        i2 = api.com.google.android.material.R$styleable.NavigationView_itemShapeAppearanceOverlay;
        i2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i2, i1);
        o4 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        o3 = ((api.android.view.View) self).getContext();
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o3, i0, i2);
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).build();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o4).$init(o0);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o4).setFillColor(arg2);
        iA2 = api.com.google.android.material.R$styleable.NavigationView_itemShapeInsetStart;
        i5 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelSize(iA2, i1);
        iA2 = api.com.google.android.material.R$styleable.NavigationView_itemShapeInsetTop;
        i6 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelSize(iA2, i1);
        iA2 = api.com.google.android.material.R$styleable.NavigationView_itemShapeInsetEnd;
        i7 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelSize(iA2, i1);
        iA2 = api.com.google.android.material.R$styleable.NavigationView_itemShapeInsetBottom;
        i8 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelSize(iA2, i1);
        arg1 = api.android.graphics.drawable.InsetDrawable.$allocate();
        o3 = arg1;
        ((api.android.graphics.drawable.InsetDrawable) o3).$init(o4, i5, i6, i7, i8);
        return arg1;
    }

    /** getMenuInflater()Landroid/view/MenuInflater; */
    public static Object getMenuInflater(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).menuInflater;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.view.SupportMenuInflater.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.view.SupportMenuInflater) o0).$init(o1);
                    ((api.com.google.android.material.navigation.NavigationView) self).menuInflater = o0;
                case 2:
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).menuInflater;
                    return o0;
            }
        }
    }

    /** hasShapeAppearance(Landroidx/appcompat/widget/TintTypedArray;)Z */
    public static int hasShapeAppearance(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$styleable.NavigationView_itemShapeAppearance;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$styleable.NavigationView_itemShapeAppearanceOverlay;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** maybeUpdateCornerSizeForDrawerLayout(II)V */
    public static void maybeUpdateCornerSizeForDrawerLayout(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.androidx.drawerlayout.widget.DrawerLayout ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.navigation.NavigationView) self).drawerLayoutCornerSize;
                    if (i0 <= 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getBackground();
                    i0 = (o0 instanceof api.com.google.android.material.shape.MaterialShapeDrawable ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.android.view.View) self).getBackground();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.shape.MaterialShapeDrawable.class);
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getShapeAppearanceModel();
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).toBuilder();
                    i2 = ((api.com.google.android.material.navigation.NavigationView) self).layoutGravity;
                    i3 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i2 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i2, i3);
                    i3 = 3;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    i2 = ((api.com.google.android.material.navigation.NavigationView) self).drawerLayoutCornerSize;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o1).setTopRightCornerSize(Float.intBitsToFloat(i2));
                    i2 = ((api.com.google.android.material.navigation.NavigationView) self).drawerLayoutCornerSize;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o1).setBottomRightCornerSize(Float.intBitsToFloat(i2));
                    block = 6; continue;
                case 5:
                    i2 = ((api.com.google.android.material.navigation.NavigationView) self).drawerLayoutCornerSize;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o1).setTopLeftCornerSize(Float.intBitsToFloat(i2));
                    i2 = ((api.com.google.android.material.navigation.NavigationView) self).drawerLayoutCornerSize;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o1).setBottomLeftCornerSize(Float.intBitsToFloat(i2));
                case 6:
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o1).build();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(o1);
                    o1 = ((api.com.google.android.material.navigation.NavigationView) self).shapeClipPath;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o1).$init();
                    ((api.com.google.android.material.navigation.NavigationView) self).shapeClipPath = o1;
                case 8:
                    o1 = ((api.com.google.android.material.navigation.NavigationView) self).shapeClipPath;
                    ((api.android.graphics.Path) o1).reset();
                    o1 = ((api.com.google.android.material.navigation.NavigationView) self).shapeClipBounds;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.RectF) o1).set(Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    oA1 = api.com.google.android.material.shape.ShapeAppearancePathProvider.getInstance();
                    oA2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getShapeAppearanceModel();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getInterpolation());
                    o1 = ((api.com.google.android.material.navigation.NavigationView) self).shapeClipBounds;
                    o2 = ((api.com.google.android.material.navigation.NavigationView) self).shapeClipPath;
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) oA1).calculatePath(oA2, Float.intBitsToFloat(i0), o1, o2);
                    ((api.android.view.View) self).invalidate();
                    block = 10; continue;
                case 9:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.navigation.NavigationView) self).shapeClipPath = oA1;
                    oA1 = ((api.com.google.android.material.navigation.NavigationView) self).shapeClipBounds;
                    ((api.android.graphics.RectF) oA1).setEmpty();
                case 10:
                    return;
            }
        }
    }

    /** setupInsetScrimsListener()V */
    public static void setupInsetScrimsListener(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.navigation.NavigationView$2.$allocate();
        ((api.com.google.android.material.navigation.NavigationView$2) o0).$init(self);
        ((api.com.google.android.material.navigation.NavigationView) self).onGlobalLayoutListener = o0;
        o0 = ((api.android.view.View) self).getViewTreeObserver();
        o1 = ((api.com.google.android.material.navigation.NavigationView) self).onGlobalLayoutListener;
        ((api.android.view.ViewTreeObserver) o0).addOnGlobalLayoutListener(o1);
        return;
    }

    /** addHeaderView(Landroid/view/View;)V */
    public static void addHeaderView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).addHeaderView(arg1);
        return;
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).shapeClipPath;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$dispatchDraw(arg1);
                    return;
                case 2:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    o1 = ((api.com.google.android.material.navigation.NavigationView) self).shapeClipPath;
                    ((api.android.graphics.Canvas) arg1).clipPath(o1);
                    ((api.android.view.View) self).$parent$dispatchDraw(arg1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    return;
            }
        }
    }

    /** getCheckedItem()Landroid/view/MenuItem; */
    public static Object getCheckedItem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getCheckedItem();
        return o0;
    }

    /** getDividerInsetEnd()I */
    public static int getDividerInsetEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getDividerInsetEnd();
        return i0;
    }

    /** getDividerInsetStart()I */
    public static int getDividerInsetStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getDividerInsetStart();
        return i0;
    }

    /** getHeaderCount()I */
    public static int getHeaderCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getHeaderCount();
        return i0;
    }

    /** getHeaderView(I)Landroid/view/View; */
    public static Object getHeaderView(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        oA1 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getHeaderView(arg1);
        return oA1;
    }

    /** getItemBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getItemBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getItemBackground();
        return o0;
    }

    /** getItemHorizontalPadding()I */
    public static int getItemHorizontalPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getItemHorizontalPadding();
        return i0;
    }

    /** getItemIconPadding()I */
    public static int getItemIconPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getItemIconPadding();
        return i0;
    }

    /** getItemIconTintList()Landroid/content/res/ColorStateList; */
    public static Object getItemIconTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getItemTintList();
        return o0;
    }

    /** getItemMaxLines()I */
    public static int getItemMaxLines(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getItemMaxLines();
        return i0;
    }

    /** getItemTextColor()Landroid/content/res/ColorStateList; */
    public static Object getItemTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        o0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getItemTextColor();
        return o0;
    }

    /** getItemVerticalPadding()I */
    public static int getItemVerticalPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getItemVerticalPadding();
        return i0;
    }

    /** getMenu()Landroid/view/Menu; */
    public static Object getMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).menu;
        return o0;
    }

    /** getSubheaderInsetEnd()I */
    public static int getSubheaderInsetEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getSubheaderInsetEnd();
        return i0;
    }

    /** getSubheaderInsetStart()I */
    public static int getSubheaderInsetStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).getSubheaderInsetStart();
        return i0;
    }

    /** inflateHeaderView(I)Landroid/view/View; */
    public static Object inflateHeaderView(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        oA1 = ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).inflateHeaderView(arg1);
        return oA1;
    }

    /** inflateMenu(I)V */
    public static void inflateMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i1 = 1;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setUpdateSuspended(i1);
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).getMenuInflater();
        o1 = ((api.com.google.android.material.navigation.NavigationView) self).menu;
        ((api.android.view.MenuInflater) o0).inflate(arg1, o1);
        oA1 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) oA1).setUpdateSuspended(i0);
        oA1 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) oA1).updateMenuView(i0);
        return;
    }

    /** isBottomInsetScrimEnabled()Z */
    public static int isBottomInsetScrimEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationView) self).bottomInsetScrimEnabled;
        return i0;
    }

    /** isTopInsetScrimEnabled()Z */
    public static int isTopInsetScrimEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.navigation.NavigationView) self).topInsetScrimEnabled;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).$parent$onAttachedToWindow();
        api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self);
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) self).$parent$onDetachedFromWindow();
        o0 = ((api.android.view.View) self).getViewTreeObserver();
        o1 = ((api.com.google.android.material.navigation.NavigationView) self).onGlobalLayoutListener;
        ((api.android.view.ViewTreeObserver) o0).removeOnGlobalLayoutListener(o1);
        return;
    }

    /** onInsetsChanged(Landroidx/core/view/WindowInsetsCompat;)V */
    public static void onInsetsChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).dispatchApplyWindowInsets(arg1);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i1 = -2147483648;
                    i2 = 0x40000000;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.com.google.android.material.navigation.NavigationView) self).maxWidth;
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i2);
                    block = 5; continue;
                case 4:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i0 = ((api.com.google.android.material.navigation.NavigationView) self).maxWidth;
                    arg1 = api.java.lang.Math.min(arg1, i0);
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i2);
                case 5:
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.navigation.NavigationView$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.navigation.NavigationView$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).menu;
                    arg1 = ((api.com.google.android.material.navigation.NavigationView$SavedState) arg1).menuState;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).restorePresenterStates(arg1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.com.google.android.material.navigation.NavigationView$SavedState.$allocate();
        ((api.com.google.android.material.navigation.NavigationView$SavedState) o1).$init(o0);
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        ((api.com.google.android.material.navigation.NavigationView$SavedState) o1).menuState = o0;
        o2 = ((api.com.google.android.material.navigation.NavigationView) self).menu;
        ((api.androidx.appcompat.view.menu.MenuBuilder) o2).savePresenterStates(o0);
        return o1;
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
        ((api.com.google.android.material.navigation.NavigationView) self).maybeUpdateCornerSizeForDrawerLayout(arg1, arg2);
        return;
    }

    /** removeHeaderView(Landroid/view/View;)V */
    public static void removeHeaderView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).removeHeaderView(arg1);
        return;
    }

    /** setBottomInsetScrimEnabled(Z)V */
    public static void setBottomInsetScrimEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationView) self).bottomInsetScrimEnabled = arg1;
        return;
    }

    /** setCheckedItem(I)V */
    public static void setCheckedItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).menu;
                    oA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).findItem(arg1);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setCheckedItem(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedItem(Landroid/view/MenuItem;)V */
    public static void setCheckedItem$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).menu;
                    iA1 = ((api.android.view.MenuItem) arg1).getItemId();
                    arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).findItem(iA1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setCheckedItem(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Called setCheckedItem(MenuItem) with an item that is not in the current menu.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setDividerInsetEnd(I)V */
    public static void setDividerInsetEnd(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setDividerInsetEnd(arg1);
        return;
    }

    /** setDividerInsetStart(I)V */
    public static void setDividerInsetStart(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setDividerInsetStart(arg1);
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        api.com.google.android.material.shape.MaterialShapeUtils.setElevation(self, Float.intBitsToFloat(bits1));
        return;
    }

    /** setItemBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setItemBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemBackground(arg1);
        return;
    }

    /** setItemBackgroundResource(I)V */
    public static void setItemBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
        ((api.com.google.android.material.navigation.NavigationView) self).setItemBackground(oA1);
        return;
    }

    /** setItemHorizontalPadding(I)V */
    public static void setItemHorizontalPadding(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemHorizontalPadding(arg1);
        return;
    }

    /** setItemHorizontalPaddingResource(I)V */
    public static void setItemHorizontalPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        o1 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemHorizontalPadding(arg1);
        return;
    }

    /** setItemIconPadding(I)V */
    public static void setItemIconPadding(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemIconPadding(arg1);
        return;
    }

    /** setItemIconPaddingResource(I)V */
    public static void setItemIconPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        o1 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemIconPadding(arg1);
        return;
    }

    /** setItemIconSize(I)V */
    public static void setItemIconSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemIconSize(arg1);
        return;
    }

    /** setItemIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setItemIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemIconTintList(arg1);
        return;
    }

    /** setItemMaxLines(I)V */
    public static void setItemMaxLines(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemMaxLines(arg1);
        return;
    }

    /** setItemTextAppearance(I)V */
    public static void setItemTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemTextAppearance(arg1);
        return;
    }

    /** setItemTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setItemTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemTextColor(arg1);
        return;
    }

    /** setItemVerticalPadding(I)V */
    public static void setItemVerticalPadding(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemVerticalPadding(arg1);
        return;
    }

    /** setItemVerticalPaddingResource(I)V */
    public static void setItemVerticalPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        o1 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setItemVerticalPadding(arg1);
        return;
    }

    /** setNavigationItemSelectedListener(Lcom/google/android/material/navigation/NavigationView$OnNavigationItemSelectedListener;)V */
    public static void setNavigationItemSelectedListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationView) self).listener = arg1;
        return;
    }

    /** setOverScrollMode(I)V */
    public static void setOverScrollMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setOverScrollMode(arg1);
                    o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setOverScrollMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSubheaderInsetEnd(I)V */
    public static void setSubheaderInsetEnd(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setSubheaderInsetEnd(arg1);
        return;
    }

    /** setSubheaderInsetStart(I)V */
    public static void setSubheaderInsetStart(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.navigation.NavigationView) self).presenter;
        ((api.com.google.android.material.internal.NavigationMenuPresenter) o0).setSubheaderInsetStart(arg1);
        return;
    }

    /** setTopInsetScrimEnabled(Z)V */
    public static void setTopInsetScrimEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationView) self).topInsetScrimEnabled = arg1;
        return;
    }
}
