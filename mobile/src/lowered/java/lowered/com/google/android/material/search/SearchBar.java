package lowered.com.google.android.material.search;

/** SearchBar.java (com.google.android.material.search.SearchBar) */
public final class SearchBar {
    public static final int DEFAULT_SCROLL_FLAGS = 53;
    public static final int DEF_STYLE_RES = 0;
    public static final String NAMESPACE_APP = "http://schemas.android.com/apk/res-auto";
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object accessibilityManager;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object backgroundShape;
    /** Landroid/view/View; */
    public Object centerView;
    public boolean defaultMarginsEnabled;
    /** Landroid/graphics/drawable/Drawable; */
    public Object defaultNavigationIcon;
    public boolean defaultScrollFlagsEnabled;
    public boolean forceDefaultNavigationOnClickListener;
    public boolean layoutInflated;
    public int menuResId;
    /** Ljava/lang/Integer; */
    public Object navigationIconTint;
    /** Landroid/graphics/drawable/Drawable; */
    public Object originalNavigationIconBackground;
    /** Lcom/google/android/material/search/SearchBarAnimationHelper; */
    public Object searchBarAnimationHelper;
    /** Landroid/widget/TextView; */
    public Object textView;
    public boolean tintNavigationIcon;
    /** Landroidx/core/view/accessibility/AccessibilityManagerCompat$TouchExplorationStateChangeListener; */
    public Object touchExplorationStateChangeListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Material3_SearchBar;
        api.com.google.android.material.search.SearchBar.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.search.SearchBar) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialSearchBarStyle;
        ((api.com.google.android.material.search.SearchBar) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = api.com.google.android.material.search.SearchBar.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i6);
                    ((api.androidx.appcompat.widget.Toolbar) self).$init(arg1, arg2, arg3);
                    iA1 = -1;
                    ((api.com.google.android.material.search.SearchBar) self).menuResId = iA1;
                    o0 = api.com.google.android.material.search.b.$allocate();
                    ((api.com.google.android.material.search.b) o0).$init(self);
                    ((api.com.google.android.material.search.SearchBar) self).touchExplorationStateChangeListener = o0;
                    o7 = ((api.android.view.View) self).getContext();
                    ((api.com.google.android.material.search.SearchBar) self).validateAttributes(arg2);
                    i0 = api.com.google.android.material.R$drawable.ic_search_black_24;
                    o0 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o7, i0);
                    ((api.com.google.android.material.search.SearchBar) self).defaultNavigationIcon = o0;
                    o0 = api.com.google.android.material.search.SearchBarAnimationHelper.$allocate();
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).$init();
                    ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper = o0;
                    o2 = api.com.google.android.material.R$styleable.SearchBar;
                    i8 = 0;
                    o8 = null;
                    o5 = new int[i8];
                    o0 = o7;
                    o1 = arg2;
                    i3 = arg3;
                    i4 = i6;
                    o0 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg2 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o7, arg2, arg3, i6);
                    arg2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg2).build();
                    arg3 = api.com.google.android.material.R$styleable.SearchBar_elevation;
                    i1 = 0;
                    o1 = null;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o0).getDimension(arg3, Float.intBitsToFloat(i1)));
                    i1 = api.com.google.android.material.R$styleable.SearchBar_defaultMarginsEnabled;
                    i2 = 1;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    ((api.com.google.android.material.search.SearchBar) self).defaultMarginsEnabled = i1;
                    i1 = api.com.google.android.material.R$styleable.SearchBar_defaultScrollFlagsEnabled;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    ((api.com.google.android.material.search.SearchBar) self).defaultScrollFlagsEnabled = i1;
                    i1 = api.com.google.android.material.R$styleable.SearchBar_hideNavigationIcon;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i8);
                    i3 = api.com.google.android.material.R$styleable.SearchBar_forceDefaultNavigationOnClickListener;
                    i3 = ((api.android.content.res.TypedArray) o0).getBoolean(i3, i8);
                    ((api.com.google.android.material.search.SearchBar) self).forceDefaultNavigationOnClickListener = i3;
                    i3 = api.com.google.android.material.R$styleable.SearchBar_tintNavigationIcon;
                    i3 = ((api.android.content.res.TypedArray) o0).getBoolean(i3, i2);
                    ((api.com.google.android.material.search.SearchBar) self).tintNavigationIcon = i3;
                    i3 = api.com.google.android.material.R$styleable.SearchBar_navigationIconTint;
                    i3 = ((api.android.content.res.TypedArray) o0).hasValue(i3);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    i3 = api.com.google.android.material.R$styleable.SearchBar_navigationIconTint;
                    i3 = ((api.android.content.res.TypedArray) o0).getColor(i3, iA1);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.com.google.android.material.search.SearchBar) self).navigationIconTint = o3;
                case 2:
                    i3 = api.com.google.android.material.R$styleable.SearchBar_android_textAppearance;
                    iA1 = ((api.android.content.res.TypedArray) o0).getResourceId(i3, iA1);
                    i3 = api.com.google.android.material.R$styleable.SearchBar_android_text;
                    o3 = ((api.android.content.res.TypedArray) o0).getString(i3);
                    i4 = api.com.google.android.material.R$styleable.SearchBar_android_hint;
                    o4 = ((api.android.content.res.TypedArray) o0).getString(i4);
                    i5 = api.com.google.android.material.R$styleable.SearchBar_strokeWidth;
                    i6 = -1082130432;
                    i5 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o0).getDimension(i5, Float.intBitsToFloat(i6)));
                    i6 = api.com.google.android.material.R$styleable.SearchBar_strokeColor;
                    i6 = ((api.android.content.res.TypedArray) o0).getColor(i6, i8);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.search.SearchBar) self).initNavigationIcon();
                case 4:
                    ((api.android.view.View) self).setClickable(i2);
                    ((api.android.view.View) self).setFocusable(i2);
                    o0 = api.android.view.LayoutInflater.from(o7);
                    i1 = api.com.google.android.material.R$layout.mtrl_search_bar;
                    ((api.android.view.LayoutInflater) o0).inflate(i1, self);
                    ((api.com.google.android.material.search.SearchBar) self).layoutInflated = i2;
                    i0 = api.com.google.android.material.R$id.search_bar_text_view;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.com.google.android.material.search.SearchBar) self).textView = o0;
                    api.androidx.core.view.ViewCompat.setElevation(self, Float.intBitsToFloat(arg3));
                    ((api.com.google.android.material.search.SearchBar) self).initTextView(iA1, o3, o4);
                    ((api.com.google.android.material.search.SearchBar) self).initBackground(arg2, Float.intBitsToFloat(arg3), Float.intBitsToFloat(i5), i6);
                    arg1 = ((api.android.view.View) self).getContext();
                    arg2 = "accessibility";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityManager.class);
                    ((api.com.google.android.material.search.SearchBar) self).accessibilityManager = arg1;
                    ((api.com.google.android.material.search.SearchBar) self).setupTouchExplorationStateChangeListener();
                    return;
            }
        }
    }

    /** a(Lcom/google/android/material/search/SearchBar;Z)V */
    public static void a(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchBar) arg1).lambda$new$0(arg2);
        return;
    }

    /** access$000(Lcom/google/android/material/search/SearchBar;)Landroid/view/accessibility/AccessibilityManager; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchBar) arg1).accessibilityManager;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/search/SearchBar;)Landroidx/core/view/accessibility/AccessibilityManagerCompat$TouchExplorationStateChangeListener; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchBar) arg1).touchExplorationStateChangeListener;
        return arg1;
    }

    /** b(Lcom/google/android/material/search/SearchBar;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchBar) arg1).lambda$startOnLoadAnimation$1();
        return;
    }

    /** defaultIfZero(II)I */
    public static int defaultIfZero(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    return arg1;
            }
        }
    }

    /** getCompatBackgroundColorStateList(II)Landroid/content/res/ColorStateList; */
    public static Object getCompatBackgroundColorStateList(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0x10100a7;
        o0 = new int[] {i0};
        i1 = 0x101009c;
        o1 = new int[] {i1};
        i2 = 0;
        o2 = null;
        o2 = new int[i2];
        o0 = new int[][] {(int[]) o0, (int[]) o1, (int[]) o2};
        arg2 = api.com.google.android.material.color.MaterialColors.layer(arg1, arg2);
        oA1 = new int[] {arg2, arg2, arg1};
        oA2 = api.android.content.res.ColorStateList.$allocate();
        ((api.android.content.res.ColorStateList) oA2).$init(o0, oA1);
        return oA2;
    }

    /** initBackground(Lcom/google/android/material/shape/ShapeAppearanceModel;FFI)V */
    public static void initBackground(Object self, Object arg1, float arg2, float arg3, int arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(arg1);
                    ((api.com.google.android.material.search.SearchBar) self).backgroundShape = o0;
                    arg1 = ((api.android.view.View) self).getContext();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).initializeElevationOverlay(arg1);
                    arg1 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setElevation(Float.intBitsToFloat(bits2));
                    iA1 = 0;
                    arg1 = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(iA1));
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setStroke(Float.intBitsToFloat(bits3), arg4);
                case 2:
                    iA1 = api.com.google.android.material.R$attr.colorSurface;
                    iA1 = api.com.google.android.material.color.MaterialColors.getColor(self, iA1);
                    bits2 = api.com.google.android.material.R$attr.colorControlHighlight;
                    bits2 = api.com.google.android.material.color.MaterialColors.getColor(self, bits2);
                    oA3 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
                    arg1 = api.android.content.res.ColorStateList.valueOf(iA1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA3).setFillColor(arg1);
                    arg1 = api.android.graphics.drawable.RippleDrawable.$allocate();
                    oA2 = api.android.content.res.ColorStateList.valueOf(bits2);
                    oA3 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
                    ((api.android.graphics.drawable.RippleDrawable) arg1).$init(oA2, oA3, oA3);
                    api.androidx.core.view.ViewCompat.setBackground(self, arg1);
                    return;
            }
        }
    }

    /** initNavigationIcon()V */
    public static void initNavigationIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).defaultNavigationIcon;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                case 3:
                    ((api.com.google.android.material.search.SearchBar) self).setNavigationIcon(o0);
                    i0 = 1;
                    ((api.com.google.android.material.search.SearchBar) self).setNavigationIconDecorative(i0);
                    return;
            }
        }
    }

    /** initTextView(ILjava/lang/String;Ljava/lang/String;)V */
    public static void initTextView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o0, arg1);
                case 2:
                    ((api.com.google.android.material.search.SearchBar) self).setText(arg2);
                    ((api.com.google.android.material.search.SearchBar) self).setHint(arg3);
                    oA1 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.search.SearchBar) self).textView;
                    oA1 = ((api.android.view.View) oA1).getLayoutParams();
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    arg2 = ((api.android.view.View) self).getResources();
                    iA3 = api.com.google.android.material.R$dimen.m3_searchbar_text_margin_start_no_navigation_icon;
                    iA2 = ((api.android.content.res.Resources) arg2).getDimensionPixelSize(iA3);
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginStart(oA1, iA2);
                case 4:
                    return;
            }
        }
    }

    /** lambda$new$0(Z)V */
    public static void lambda$new$0(Object self, int arg1) throws Throwable {
        ((api.android.view.View) self).setFocusableInTouchMode(arg1);
        return;
    }

    /** lambda$startOnLoadAnimation$1()V */
    public static void lambda$startOnLoadAnimation$1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).startOnLoadAnimation(self);
        return;
    }

    /** layoutCenterView()V */
    public static void layoutCenterView(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).centerView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    i1 = i1 / 2;
                    i2 = i0 / 2;
                    i5 = i1 - i2;
                    i7 = i5 + i0;
                    o0 = ((api.com.google.android.material.search.SearchBar) self).centerView;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    i1 = ((api.android.view.View) self).getMeasuredHeight();
                    i1 = i1 / 2;
                    i2 = i0 / 2;
                    i6 = i1 - i2;
                    i8 = i6 + i0;
                    o4 = ((api.com.google.android.material.search.SearchBar) self).centerView;
                    o3 = self;
                    ((api.com.google.android.material.search.SearchBar) o3).layoutChild(o4, i5, i6, i7, i8);
                    return;
            }
        }
    }

    /** layoutChild(Landroid/view/View;IIII)V */
    public static void layoutChild(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getMeasuredWidth();
                    i0 = i0 - arg4;
                    arg4 = ((api.android.view.View) self).getMeasuredWidth();
                    arg4 = arg4 - arg2;
                    ((api.android.view.View) arg1).layout(i0, arg3, arg4, arg5);
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) arg1).layout(arg2, arg3, arg4, arg5);
                case 3:
                    return;
            }
        }
    }

    /** maybeTintNavigationIcon(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object maybeTintNavigationIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).tintNavigationIcon;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).navigationIconTint;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 9; continue;
                case 5:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).defaultNavigationIcon;
                    if (arg1 != o0) { block = 7; continue; }
                case 6:
                    i0 = api.com.google.android.material.R$attr.colorOnSurfaceVariant;
                    block = 8; continue;
                case 7:
                    i0 = api.com.google.android.material.R$attr.colorOnSurface;
                case 8:
                    i0 = api.com.google.android.material.color.MaterialColors.getColor(self, i0);
                case 9:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(arg1, i0);
                case 10:
                    return arg1;
            }
        }
    }

    /** measureCenterView(II)V */
    public static void measureCenterView(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).centerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).measure(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setDefaultMargins()V */
    public static void setDefaultMargins(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).defaultMarginsEnabled;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getLayoutParams();
                    i0 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$dimen.m3_searchbar_margin_horizontal;
                    i1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                    i2 = api.com.google.android.material.R$dimen.m3_searchbar_margin_vertical;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i2);
                    o2 = ((api.android.view.View) self).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).leftMargin;
                    i3 = ((api.com.google.android.material.search.SearchBar) self).defaultIfZero(i3, i1);
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).leftMargin = i3;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin;
                    i3 = ((api.com.google.android.material.search.SearchBar) self).defaultIfZero(i3, i0);
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin = i3;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).rightMargin;
                    i1 = ((api.com.google.android.material.search.SearchBar) self).defaultIfZero(i3, i1);
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).rightMargin = i1;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).bottomMargin;
                    i0 = ((api.com.google.android.material.search.SearchBar) self).defaultIfZero(i1, i0);
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).bottomMargin = i0;
                case 3:
                    return;
            }
        }
    }

    /** setNavigationIconDecorative(Z)V */
    public static void setNavigationIconDecorative(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.internal.ToolbarUtils.getNavigationIconButton(self);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = arg1 ^ 1;
                    ((api.android.view.View) o0).setClickable(i1);
                    i1 = arg1 ^ 1;
                    ((api.android.view.View) o0).setFocusable(i1);
                    o1 = ((api.android.view.View) o0).getBackground();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.search.SearchBar) self).originalNavigationIconBackground = o1;
                case 4:
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    block = 7; continue;
                case 6:
                    oA1 = ((api.com.google.android.material.search.SearchBar) self).originalNavigationIconBackground;
                case 7:
                    ((api.android.view.View) o0).setBackgroundDrawable(oA1);
                    return;
            }
        }
    }

    /** setOrClearDefaultScrollFlags()V */
    public static void setOrClearDefaultScrollFlags(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getLayoutParams();
                    i0 = (o0 instanceof api.com.google.android.material.appbar.AppBarLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i1 = ((api.com.google.android.material.search.SearchBar) self).defaultScrollFlagsEnabled;
                    i2 = 53;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).getScrollFlags();
                    if (i1 != 0) { block = 6; continue; }
                case 3:
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).setScrollFlags(i2);
                    block = 6; continue;
                case 4:
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).getScrollFlags();
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).setScrollFlags(i1);
                case 6:
                    return;
            }
        }
    }

    /** setupTouchExplorationStateChangeListener()V */
    public static void setupTouchExplorationStateChangeListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).accessibilityManager;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).accessibilityManager;
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isTouchExplorationEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.android.view.View) self).setFocusableInTouchMode(i0);
                case 4:
                    o0 = api.com.google.android.material.search.SearchBar$1.$allocate();
                    ((api.com.google.android.material.search.SearchBar$1) o0).$init(self);
                    ((api.android.view.View) self).addOnAttachStateChangeListener(o0);
                case 5:
                    return;
            }
        }
    }

    /** validateAttributes(Landroid/util/AttributeSet;)V */
    public static void validateAttributes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "title";
                    o1 = "http://schemas.android.com/apk/res-auto";
                    o0 = ((api.android.util.AttributeSet) arg1).getAttributeValue(o1, o0);
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    o0 = "subtitle";
                    arg1 = ((api.android.util.AttributeSet) arg1).getAttributeValue(o1, o0);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "SearchBar does not support subtitle. Use hint or text instead.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "SearchBar does not support title. Use hint or text instead.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addCollapseAnimationListener(Landroid/animation/AnimatorListenerAdapter;)V */
    public static void addCollapseAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).addCollapseAnimationListener(arg1);
        return;
    }

    /** addExpandAnimationListener(Landroid/animation/AnimatorListenerAdapter;)V */
    public static void addExpandAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).addExpandAnimationListener(arg1);
        return;
    }

    /** addOnLoadAnimationCallback(Lcom/google/android/material/search/SearchBar$OnLoadAnimationCallback;)V */
    public static void addOnLoadAnimationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).addOnLoadAnimationCallback(arg1);
        return;
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).layoutInflated;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).centerView;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.ActionMenuView ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.search.SearchBar) self).centerView = arg1;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                case 4:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** clearText()V */
    public static void clearText(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
        o1 = "";
        ((api.android.widget.TextView) o0).setText(o1);
        return;
    }

    /** collapse(Landroid/view/View;)Z */
    public static int collapse(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.com.google.android.material.search.SearchBar) self).collapse(arg1, o0);
        return iA1;
    }

    /** collapse(Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;)Z */
    public static int collapse$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.com.google.android.material.search.SearchBar) self).collapse(arg1, arg2, i0);
        return iA1;
    }

    /** collapse(Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Z)Z */
    public static int collapse$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).isCollapsing();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).isExpanding();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).startCollapseAnimation(self, arg1, arg2, arg3);
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** expand(Landroid/view/View;)Z */
    public static int expand(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.com.google.android.material.search.SearchBar) self).expand(arg1, o0);
        return iA1;
    }

    /** expand(Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;)Z */
    public static int expand$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.com.google.android.material.search.SearchBar) self).expand(arg1, arg2, i0);
        return iA1;
    }

    /** expand(Landroid/view/View;Lcom/google/android/material/appbar/AppBarLayout;Z)Z */
    public static int expand$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).isExpanding();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).isCollapsing();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
                    ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).startExpandAnimation(self, arg1, arg2, arg3);
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getCenterView()Landroid/view/View; */
    public static Object getCenterView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).centerView;
        return o0;
    }

    /** getCompatElevation()F */
    public static float getCompatElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getElevation());
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(self));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getCornerSize()F */
    public static float getCornerSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getTopLeftCornerResolvedSize());
        return Float.intBitsToFloat(i0);
    }

    /** getHint()Ljava/lang/CharSequence; */
    public static Object getHint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
        o0 = ((api.android.widget.TextView) o0).getHint();
        return o0;
    }

    /** getMenuResId()I */
    public static int getMenuResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchBar) self).menuResId;
        return i0;
    }

    /** getStrokeColor()I */
    public static int getStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getStrokeColor();
        i0 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
        return i0;
    }

    /** getStrokeWidth()F */
    public static float getStrokeWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getStrokeWidth());
        return Float.intBitsToFloat(i0);
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
        o0 = ((api.android.widget.TextView) o0).getText();
        return o0;
    }

    /** getTextView()Landroid/widget/TextView; */
    public static Object getTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
        return o0;
    }

    /** inflateMenu(I)V */
    public static void inflateMenu(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$inflateMenu(arg1);
        ((api.com.google.android.material.search.SearchBar) self).menuResId = arg1;
        return;
    }

    /** isCollapsing()Z */
    public static int isCollapsing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        i0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).isCollapsing();
        return i0;
    }

    /** isDefaultScrollFlagsEnabled()Z */
    public static int isDefaultScrollFlagsEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchBar) self).defaultScrollFlagsEnabled;
        return i0;
    }

    /** isExpanding()Z */
    public static int isExpanding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        i0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).isExpanding();
        return i0;
    }

    /** isOnLoadAnimationFadeInEnabled()Z */
    public static int isOnLoadAnimationFadeInEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        i0 = ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).isOnLoadAnimationFadeInEnabled();
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$onAttachedToWindow();
        o0 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
        api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self, o0);
        ((api.com.google.android.material.search.SearchBar) self).setDefaultMargins();
        ((api.com.google.android.material.search.SearchBar) self).setOrClearDefaultScrollFlags();
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
                    o0 = api.android.widget.EditText.class;
                    o0 = ((api.java.lang.Class) o0).getCanonicalName();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
                    o0 = ((api.com.google.android.material.search.SearchBar) self).getText();
                    i1 = api.android.text.TextUtils.isEmpty(o0);
                    o2 = ((api.com.google.android.material.search.SearchBar) self).getHint();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setHintText(o2);
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setShowingHintText(i1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).getHint();
                case 2:
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setText(o0);
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
        ((api.com.google.android.material.search.SearchBar) self).layoutCenterView();
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$onMeasure(arg1, arg2);
        ((api.com.google.android.material.search.SearchBar) self).measureCenterView(arg1, arg2);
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
                    i0 = (arg1 instanceof api.com.google.android.material.search.SearchBar$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.search.SearchBar$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.androidx.appcompat.widget.Toolbar) self).$parent$onRestoreInstanceState(o0);
                    arg1 = ((api.com.google.android.material.search.SearchBar$SavedState) arg1).text;
                    ((api.com.google.android.material.search.SearchBar) self).setText(arg1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.search.SearchBar$SavedState.$allocate();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).$parent$onSaveInstanceState();
                    ((api.com.google.android.material.search.SearchBar$SavedState) o0).$init(o1);
                    o1 = ((api.com.google.android.material.search.SearchBar) self).getText();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.java.lang.CharSequence) o1).$toString();
                case 3:
                    ((api.com.google.android.material.search.SearchBar$SavedState) o0).text = o1;
                    return o0;
            }
        }
    }

    /** removeCollapseAnimationListener(Landroid/animation/AnimatorListenerAdapter;)Z */
    public static int removeCollapseAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        iA1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).removeCollapseAnimationListener(arg1);
        return iA1;
    }

    /** removeExpandAnimationListener(Landroid/animation/AnimatorListenerAdapter;)Z */
    public static int removeExpandAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        iA1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).removeExpandAnimationListener(arg1);
        return iA1;
    }

    /** removeOnLoadAnimationCallback(Lcom/google/android/material/search/SearchBar$OnLoadAnimationCallback;)Z */
    public static int removeOnLoadAnimationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        iA1 = ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).removeOnLoadAnimationCallback(arg1);
        return iA1;
    }

    /** setCenterView(Landroid/view/View;)V */
    public static void setCenterView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).centerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.search.SearchBar) self).centerView = o0;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewGroup) self).addView(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setDefaultScrollFlagsEnabled(Z)V */
    public static void setDefaultScrollFlagsEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchBar) self).defaultScrollFlagsEnabled = arg1;
        ((api.com.google.android.material.search.SearchBar) self).setOrClearDefaultScrollFlags();
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
                    o0 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setHint(I)V */
    public static void setHint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
        ((api.android.widget.TextView) o0).setHint(arg1);
        return;
    }

    /** setHint(Ljava/lang/CharSequence;)V */
    public static void setHint$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
        ((api.android.widget.TextView) o0).setHint(arg1);
        return;
    }

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setNavigationIcon(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchBar) self).maybeTintNavigationIcon(arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).$parent$setNavigationIcon(arg1);
        return;
    }

    /** setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setNavigationOnClickListener(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).forceDefaultNavigationOnClickListener;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.widget.Toolbar) self).$parent$setNavigationOnClickListener(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.com.google.android.material.search.SearchBar) self).setNavigationIconDecorative(iA1);
                    return;
            }
        }
    }

    /** setOnLoadAnimationFadeInEnabled(Z)V */
    public static void setOnLoadAnimationFadeInEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).setOnLoadAnimationFadeInEnabled(arg1);
        return;
    }

    /** setStrokeColor(I)V */
    public static void setStrokeColor(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchBar) self).getStrokeColor();
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
                    oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setStrokeColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setStrokeWidth(F)V */
    public static void setStrokeWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.search.SearchBar) self).getStrokeWidth());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchBar) self).backgroundShape;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setStrokeWidth(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setSubtitle(Ljava/lang/CharSequence;)V */
    public static void setSubtitle(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setText(I)V */
    public static void setText(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
        ((api.android.widget.TextView) o0).setText(arg1);
        return;
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).textView;
        ((api.android.widget.TextView) o0).setText(arg1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        return;
    }

    /** startOnLoadAnimation()V */
    public static void startOnLoadAnimation(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.search.a.$allocate();
        ((api.com.google.android.material.search.a) o0).$init(self);
        ((api.android.view.View) self).post(o0);
        return;
    }

    /** stopOnLoadAnimation()V */
    public static void stopOnLoadAnimation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchBar) self).searchBarAnimationHelper;
        ((api.com.google.android.material.search.SearchBarAnimationHelper) o0).stopOnLoadAnimation(self);
        return;
    }
}
