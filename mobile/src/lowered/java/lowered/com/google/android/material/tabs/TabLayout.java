package lowered.com.google.android.material.tabs;

/** TabLayout.java (com.google.android.material.tabs.TabLayout) */
public final class TabLayout {
    public static final int ANIMATION_DURATION = 300;
    public static final int DEFAULT_GAP_TEXT_ICON = 8;
    public static final int DEFAULT_HEIGHT = 48;
    public static final int DEFAULT_HEIGHT_WITH_TEXT_ICON = 72;
    public static final int DEF_STYLE_RES = 0;
    public static final int FIXED_WRAP_GUTTER_MIN = 16;
    public static final int GRAVITY_CENTER = 1;
    public static final int GRAVITY_FILL = 0;
    public static final int GRAVITY_START = 2;
    public static final int INDICATOR_ANIMATION_MODE_ELASTIC = 1;
    public static final int INDICATOR_ANIMATION_MODE_FADE = 2;
    public static final int INDICATOR_ANIMATION_MODE_LINEAR = 0;
    public static final int INDICATOR_GRAVITY_BOTTOM = 0;
    public static final int INDICATOR_GRAVITY_CENTER = 1;
    public static final int INDICATOR_GRAVITY_STRETCH = 3;
    public static final int INDICATOR_GRAVITY_TOP = 2;
    public static final int INVALID_WIDTH = -1;
    public static final String LOG_TAG = "TabLayout";
    public static final int MODE_AUTO = 2;
    public static final int MODE_FIXED = 1;
    public static final int MODE_SCROLLABLE = 0;
    public static final int SELECTED_INDICATOR_HEIGHT_DEFAULT = -1;
    public static final int TAB_LABEL_VISIBILITY_LABELED = 1;
    public static final int TAB_LABEL_VISIBILITY_UNLABELED = 0;
    public static final int TAB_MIN_WIDTH_MARGIN = 56;
    /** Landroidx/core/util/Pools$Pool; */
    public static Object tabPool;
    /** Lcom/google/android/material/tabs/TabLayout$AdapterChangeListener; */
    public Object adapterChangeListener;
    public int contentInsetStart;
    /** Lcom/google/android/material/tabs/TabLayout$BaseOnTabSelectedListener; */
    public Object currentVpSelectedListener;
    public int defaultTabTextAppearance;
    public int indicatorPosition;
    public boolean inlineLabel;
    public int mode;
    /** Lcom/google/android/material/tabs/TabLayout$TabLayoutOnPageChangeListener; */
    public Object pageChangeListener;
    /** Landroidx/viewpager/widget/PagerAdapter; */
    public Object pagerAdapter;
    /** Landroid/database/DataSetObserver; */
    public Object pagerAdapterObserver;
    public int requestedTabMaxWidth;
    public int requestedTabMinWidth;
    /** Landroid/animation/ValueAnimator; */
    public Object scrollAnimator;
    public int scrollableTabMinWidth;
    /** Lcom/google/android/material/tabs/TabLayout$BaseOnTabSelectedListener; */
    public Object selectedListener;
    /** Ljava/util/ArrayList; */
    public Object selectedListeners;
    /** Lcom/google/android/material/tabs/TabLayout$Tab; */
    public Object selectedTab;
    public int selectedTabTextAppearance;
    public float selectedTabTextSize;
    public boolean setupViewPagerImplicitly;
    /** Lcom/google/android/material/tabs/TabLayout$SlidingTabIndicator; */
    public Object slidingTabIndicator;
    public int tabBackgroundResId;
    public int tabGravity;
    /** Landroid/content/res/ColorStateList; */
    public Object tabIconTint;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object tabIconTintMode;
    public int tabIndicatorAnimationDuration;
    public int tabIndicatorAnimationMode;
    public boolean tabIndicatorFullWidth;
    public int tabIndicatorGravity;
    public int tabIndicatorHeight;
    /** Lcom/google/android/material/tabs/TabIndicatorInterpolator; */
    public Object tabIndicatorInterpolator;
    /** Landroid/animation/TimeInterpolator; */
    public Object tabIndicatorTimeInterpolator;
    public int tabMaxWidth;
    public int tabPaddingBottom;
    public int tabPaddingEnd;
    public int tabPaddingStart;
    public int tabPaddingTop;
    /** Landroid/content/res/ColorStateList; */
    public Object tabRippleColorStateList;
    /** Landroid/graphics/drawable/Drawable; */
    public Object tabSelectedIndicator;
    public int tabSelectedIndicatorColor;
    public int tabTextAppearance;
    /** Landroid/content/res/ColorStateList; */
    public Object tabTextColors;
    public float tabTextMultiLineSize;
    public float tabTextSize;
    /** Landroidx/core/util/Pools$Pool; */
    public Object tabViewPool;
    /** Ljava/util/ArrayList; */
    public Object tabs;
    public boolean unboundedRipple;
    /** Landroidx/viewpager/widget/ViewPager; */
    public Object viewPager;
    public int viewPagerScrollState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Design_TabLayout;
        api.com.google.android.material.tabs.TabLayout.DEF_STYLE_RES = i0;
        o0 = api.androidx.core.util.Pools$SynchronizedPool.$allocate();
        i1 = 16;
        ((api.androidx.core.util.Pools$SynchronizedPool) o0).$init(i1);
        api.com.google.android.material.tabs.TabLayout.tabPool = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.tabs.TabLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.tabStyle;
        ((api.com.google.android.material.tabs.TabLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = api.com.google.android.material.tabs.TabLayout.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
                    ((api.android.widget.HorizontalScrollView) self).$init(arg1, arg2, arg3);
                    iA1 = -1;
                    ((api.com.google.android.material.tabs.TabLayout) self).indicatorPosition = iA1;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.tabs.TabLayout) self).tabs = o0;
                    ((api.com.google.android.material.tabs.TabLayout) self).selectedTabTextAppearance = iA1;
                    i6 = 0;
                    o6 = null;
                    ((api.com.google.android.material.tabs.TabLayout) self).tabSelectedIndicatorColor = i6;
                    i0 = 0x7fffffff;
                    ((api.com.google.android.material.tabs.TabLayout) self).tabMaxWidth = i0;
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorHeight = iA1;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners = o0;
                    o0 = api.androidx.core.util.Pools$SimplePool.$allocate();
                    i1 = 12;
                    ((api.androidx.core.util.Pools$SimplePool) o0).$init(i1);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabViewPool = o0;
                    o7 = ((api.android.view.View) self).getContext();
                    ((api.android.view.View) self).setHorizontalScrollBarEnabled(i6);
                    o8 = api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) o8).$init(self, o7);
                    ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator = o8;
                    o0 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    i1 = -2;
                    ((api.android.widget.FrameLayout$LayoutParams) o0).$init(i1, iA1);
                    ((api.android.widget.HorizontalScrollView) self).$parent$addView(o8, i6, o0);
                    o2 = api.com.google.android.material.R$styleable.TabLayout;
                    i0 = api.com.google.android.material.R$styleable.TabLayout_tabTextAppearance;
                    o5 = new int[] {i0};
                    o0 = o7;
                    o1 = arg2;
                    i3 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    oA3 = ((api.android.view.View) self).getBackground();
                    arg3 = (oA3 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA3 = ((api.android.view.View) self).getBackground();
                    oA3 = bridge.Runtime.cast(oA3, api.android.graphics.drawable.ColorDrawable.class);
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init();
                    arg3 = ((api.android.graphics.drawable.ColorDrawable) oA3).getColor();
                    oA3 = api.android.content.res.ColorStateList.valueOf(arg3);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(oA3);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).initializeElevationOverlay(o7);
                    arg3 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(self));
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(arg3));
                    api.androidx.core.view.ViewCompat.setBackground(self, o0);
                case 2:
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIndicator;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getDrawable(o7, arg2, arg3);
                    ((api.com.google.android.material.tabs.TabLayout) self).setSelectedTabIndicator(oA3);
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIndicatorColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getColor(arg3, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).setSelectedTabIndicatorColor(arg3);
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIndicatorHeight;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, iA1);
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) o8).setSelectedIndicatorHeight(arg3);
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIndicatorGravity;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).setSelectedTabIndicatorGravity(arg3);
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIndicatorAnimationMode;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).setTabIndicatorAnimationMode(arg3);
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIndicatorFullWidth;
                    i0 = 1;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i0);
                    ((api.com.google.android.material.tabs.TabLayout) self).setTabIndicatorFullWidth(arg3);
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabPadding;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingBottom = arg3;
                    ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingEnd = arg3;
                    ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingTop = arg3;
                    ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingStart = arg3;
                    i1 = api.com.google.android.material.R$styleable.TabLayout_tabPaddingStart;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i1, arg3);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingStart = arg3;
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabPaddingTop;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingTop;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i1);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingTop = arg3;
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabPaddingEnd;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingEnd;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i1);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingEnd = arg3;
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabPaddingBottom;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingBottom;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i1);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingBottom = arg3;
                    arg3 = api.com.google.android.material.internal.ThemeEnforcement.isMaterial3Theme(o7);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.com.google.android.material.R$attr.textAppearanceTitleSmall;
                    ((api.com.google.android.material.tabs.TabLayout) self).defaultTabTextAppearance = arg3;
                    block = 5; continue;
                case 4:
                    arg3 = api.com.google.android.material.R$attr.textAppearanceButton;
                    ((api.com.google.android.material.tabs.TabLayout) self).defaultTabTextAppearance = arg3;
                case 5:
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabTextAppearance;
                    i1 = api.com.google.android.material.R$style.TextAppearance_Design_Tab;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i1);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabTextAppearance = arg3;
                    o1 = api.androidx.appcompat.R$styleable.TextAppearance;
                    o1 = ((api.android.content.Context) o7).obtainStyledAttributes(arg3, o1);
                case 6:
                    try {
                        i2 = api.androidx.appcompat.R$styleable.TextAppearance_android_textSize;
                        i2 = ((api.android.content.res.TypedArray) o1).getDimensionPixelSize(i2, i6);
                        i2 = Float.floatToRawIntBits((float) i2);
                        ((api.com.google.android.material.tabs.TabLayout) self).tabTextSize = Float.intBitsToFloat(i2);
                        i2 = api.androidx.appcompat.R$styleable.TextAppearance_android_textColor;
                        o2 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o7, o1, i2);
                        ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 7:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    i1 = api.com.google.android.material.R$styleable.TabLayout_tabSelectedTextAppearance;
                    i1 = ((api.android.content.res.TypedArray) arg2).hasValue(i1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i1 = api.com.google.android.material.R$styleable.TabLayout_tabSelectedTextAppearance;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, arg3);
                    ((api.com.google.android.material.tabs.TabLayout) self).selectedTabTextAppearance = arg3;
                case 9:
                    arg3 = ((api.com.google.android.material.tabs.TabLayout) self).selectedTabTextAppearance;
                    if (arg3 == iA1) { block = 17; continue; }
                case 10:
                    o1 = api.androidx.appcompat.R$styleable.TextAppearance;
                    oA3 = ((api.android.content.Context) o7).obtainStyledAttributes(arg3, o1);
                case 11:
                    try {
                        i1 = api.androidx.appcompat.R$styleable.TextAppearance_android_textSize;
                        i2 = Float.floatToRawIntBits(((api.com.google.android.material.tabs.TabLayout) self).tabTextSize);
                        i2 = (int) Float.intBitsToFloat(i2);
                        i1 = ((api.android.content.res.TypedArray) oA3).getDimensionPixelSize(i1, i2);
                        i1 = Float.floatToRawIntBits((float) i1);
                        ((api.com.google.android.material.tabs.TabLayout) self).selectedTabTextSize = Float.intBitsToFloat(i1);
                        i1 = api.androidx.appcompat.R$styleable.TextAppearance_android_textColor;
                        o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o7, oA3, i1);
                        if (o1 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        o2 = ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors;
                        i2 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
                        i3 = 0x10100a1;
                        o3 = new int[] {i3};
                        i4 = ((api.android.content.res.ColorStateList) o1).getDefaultColor();
                        i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(o3, i4);
                        o1 = api.com.google.android.material.tabs.TabLayout.createColorStateList(i2, i1);
                        ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    arg1 = caughtError;
                    block = 16; continue;
                case 15:
                    ((api.android.content.res.TypedArray) oA3).recycle();
                    block = 17; continue;
                case 16:
                    ((api.android.content.res.TypedArray) oA3).recycle();
                    throw (Throwable) arg1;
                case 17:
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabTextColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 19; continue; }
                case 18:
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabTextColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o7, arg2, arg3);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors = oA3;
                case 19:
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabSelectedTextColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 21; continue; }
                case 20:
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabSelectedTextColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getColor(arg3, i6);
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors;
                    i1 = ((api.android.content.res.ColorStateList) o1).getDefaultColor();
                    oA3 = api.com.google.android.material.tabs.TabLayout.createColorStateList(i1, arg3);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors = oA3;
                case 21:
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIconTint;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o7, arg2, arg3);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIconTint = oA3;
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIconTintMode;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, iA1);
                    i1 = 0;
                    o1 = null;
                    oA3 = api.com.google.android.material.internal.ViewUtils.parseTintMode(arg3, o1);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIconTintMode = oA3;
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabRippleColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o7, arg2, arg3);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabRippleColorStateList = oA3;
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabIndicatorAnimationDuration;
                    i1 = 300;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, i1);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorAnimationDuration = arg3;
                    arg3 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    oA3 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o7, arg3, o1);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorTimeInterpolator = oA3;
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabMinWidth;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, iA1);
                    ((api.com.google.android.material.tabs.TabLayout) self).requestedTabMinWidth = arg3;
                    arg3 = api.com.google.android.material.R$styleable.TabLayout_tabMaxWidth;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, iA1);
                    ((api.com.google.android.material.tabs.TabLayout) self).requestedTabMaxWidth = iA1;
                    iA1 = api.com.google.android.material.R$styleable.TabLayout_tabBackground;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getResourceId(iA1, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabBackgroundResId = iA1;
                    iA1 = api.com.google.android.material.R$styleable.TabLayout_tabContentStart;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(iA1, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).contentInsetStart = iA1;
                    iA1 = api.com.google.android.material.R$styleable.TabLayout_tabMode;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getInt(iA1, i0);
                    ((api.com.google.android.material.tabs.TabLayout) self).mode = iA1;
                    iA1 = api.com.google.android.material.R$styleable.TabLayout_tabGravity;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getInt(iA1, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabGravity = iA1;
                    iA1 = api.com.google.android.material.R$styleable.TabLayout_tabInlineLabel;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(iA1, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).inlineLabel = iA1;
                    iA1 = api.com.google.android.material.R$styleable.TabLayout_tabUnboundedRipple;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(iA1, i6);
                    ((api.com.google.android.material.tabs.TabLayout) self).unboundedRipple = iA1;
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    arg1 = ((api.android.view.View) self).getResources();
                    iA2 = api.com.google.android.material.R$dimen.design_tab_text_size_2line;
                    iA2 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(iA2);
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    ((api.com.google.android.material.tabs.TabLayout) self).tabTextMultiLineSize = Float.intBitsToFloat(iA2);
                    iA2 = api.com.google.android.material.R$dimen.design_tab_scrollable_min_width;
                    iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(iA2);
                    ((api.com.google.android.material.tabs.TabLayout) self).scrollableTabMinWidth = iA1;
                    ((api.com.google.android.material.tabs.TabLayout) self).applyModeAndGravity();
                    return;
                case 22:
                    arg1 = caughtError;
                    ((api.android.content.res.TypedArray) o1).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** access$1100(Lcom/google/android/material/tabs/TabLayout;)I */
    public static int access$1100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.tabs.TabLayout) arg1).defaultTabTextAppearance;
        return iA0;
    }

    /** access$1200(Lcom/google/android/material/tabs/TabLayout;)I */
    public static int access$1200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.tabs.TabLayout) arg1).selectedTabTextAppearance;
        return iA0;
    }

    /** access$1300(Lcom/google/android/material/tabs/TabLayout;)I */
    public static int access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.tabs.TabLayout) arg1).tabTextAppearance;
        return iA0;
    }

    /** access$1600(Lcom/google/android/material/tabs/TabLayout;)I */
    public static int access$1600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.tabs.TabLayout) arg1).viewPagerScrollState;
        return iA0;
    }

    /** access$1700(Lcom/google/android/material/tabs/TabLayout;)Lcom/google/android/material/tabs/TabIndicatorInterpolator; */
    public static Object access$1700(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.tabs.TabLayout) arg1).tabIndicatorInterpolator;
        return arg1;
    }

    /** access$1900(Lcom/google/android/material/tabs/TabLayout;)Landroid/animation/TimeInterpolator; */
    public static Object access$1900(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.tabs.TabLayout) arg1).tabIndicatorTimeInterpolator;
        return arg1;
    }

    /** addTabFromItemView(Lcom/google/android/material/tabs/TabItem;)V */
    public static void addTabFromItemView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).newTab();
                    o1 = ((api.com.google.android.material.tabs.TabItem) arg1).text;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o0).setText(o1);
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabItem) arg1).icon;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o0).setIcon(o1);
                case 4:
                    i1 = ((api.com.google.android.material.tabs.TabItem) arg1).customLayout;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o0).setCustomView(i1);
                case 6:
                    o1 = ((api.android.view.View) arg1).getContentDescription();
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.android.view.View) arg1).getContentDescription();
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o0).setContentDescription(arg1);
                case 8:
                    ((api.com.google.android.material.tabs.TabLayout) self).addTab(o0);
                    return;
            }
        }
    }

    /** addTabView(Lcom/google/android/material/tabs/TabLayout$Tab;)V */
    public static void addTabView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).view;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.tabs.TabLayout$TabView) o0).setSelected(i1);
        ((api.android.view.View) o0).setActivated(i1);
        o1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
        iA1 = ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).getPosition();
        o2 = ((api.com.google.android.material.tabs.TabLayout) self).createLayoutParamsForTabs();
        ((api.android.view.ViewGroup) o1).addView(o0, iA1, o2);
        return;
    }

    /** addViewInternal(Landroid/view/View;)V */
    public static void addViewInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.tabs.TabItem ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.tabs.TabItem.class);
                    ((api.com.google.android.material.tabs.TabLayout) self).addTabFromItemView(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Only TabItem instances can be added to TabLayout";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** animateToTab(I)V */
    public static void animateToTab(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.view.View) self).getWindowToken();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(self);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) o0).childrenNeedLayout();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = ((api.android.view.View) self).getScrollX();
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).calculateScrollXForTab(arg1, Float.intBitsToFloat(i1));
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.tabs.TabLayout) self).ensureScrollAnimator();
                    o2 = ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator;
                    o0 = new int[] {i0, i1};
                    ((api.android.animation.ValueAnimator) o2).setIntValues(o0);
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator;
                    ((api.android.animation.ValueAnimator) o0).start();
                case 8:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorAnimationDuration;
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) o0).animateIndicatorToPosition(arg1, i1);
                    return;
                case 9:
                    i0 = 1;
                    ((api.com.google.android.material.tabs.TabLayout) self).setScrollPosition(arg1, Float.intBitsToFloat(i1), i0);
                    return;
            }
        }
    }

    /** applyGravityForModeScrollable(I)V */
    public static void applyGravityForModeScrollable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 4; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    oA1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    ((api.android.widget.LinearLayout) oA1).setGravity(i0);
                    block = 7; continue;
                case 5:
                    oA1 = "TabLayout";
                    o0 = "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(oA1, o0);
                case 6:
                    oA1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i0 = 0x800003;
                    ((api.android.widget.LinearLayout) oA1).setGravity(i0);
                case 7:
                    return;
            }
        }
    }

    /** applyModeAndGravity()V */
    public static void applyModeAndGravity(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).mode;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).contentInsetStart;
                    i3 = ((api.com.google.android.material.tabs.TabLayout) self).tabPaddingStart;
                    i0 = i0 - i3;
                    i0 = api.java.lang.Math.max(i2, i0);
                case 5:
                    o3 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    api.androidx.core.view.ViewCompat.setPaddingRelative(o3, i0, i2, i2, i2);
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).mode;
                    i2 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 6:
                    if (i0 == i2) { block = 9; continue; }
                case 7:
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabGravity;
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    o0 = "TabLayout";
                    o1 = "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                case 11:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    ((api.android.widget.LinearLayout) o0).setGravity(i2);
                    block = 13; continue;
                case 12:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabGravity;
                    ((api.com.google.android.material.tabs.TabLayout) self).applyGravityForModeScrollable(i0);
                case 13:
                    ((api.com.google.android.material.tabs.TabLayout) self).updateTabViews(i2);
                    return;
            }
        }
    }

    /** calculateScrollXForTab(IF)I */
    public static int calculateScrollXForTab(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).mode;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    o0 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = arg1 + 1;
                    o3 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i3 = ((api.android.view.ViewGroup) o3).getChildCount();
                    if (arg1 >= i3) { block = 8; continue; }
                case 7:
                    o3 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    oA1 = ((api.android.view.ViewGroup) o3).getChildAt(arg1);
                    block = 9; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                case 9:
                    i3 = ((api.android.view.View) o0).getWidth();
                    if (oA1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.android.view.View) oA1).getWidth();
                case 11:
                    arg1 = ((api.android.view.View) o0).getLeft();
                    i0 = i3 / 2;
                    arg1 = arg1 + i0;
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = i0 / i2;
                    arg1 = arg1 - i0;
                    i3 = i3 + i1;
                    i0 = Float.floatToRawIntBits((float) i3);
                    i1 = 0x3f000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits2));
                    bits2 = (int) Float.intBitsToFloat(i0);
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    arg1 = arg1 + bits2;
                    block = 14; continue;
                case 13:
                    arg1 = arg1 - bits2;
                case 14:
                    return arg1;
            }
        }
    }

    /** configureTab(Lcom/google/android/material/tabs/TabLayout$Tab;I)V */
    public static void configureTab(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).setPosition(arg2);
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    ((api.java.util.ArrayList) o0).add(arg2, arg1);
                    arg1 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    arg2 = arg2 + 1;
                    i0 = -1;
                case 1:
                    if (arg2 >= iA1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    o1 = ((api.java.util.ArrayList) o1).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    i1 = ((api.com.google.android.material.tabs.TabLayout$Tab) o1).getPosition();
                    i2 = ((api.com.google.android.material.tabs.TabLayout) self).indicatorPosition;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i0 = arg2;
                case 4:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    o1 = ((api.java.util.ArrayList) o1).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o1).setPosition(arg2);
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 5:
                    ((api.com.google.android.material.tabs.TabLayout) self).indicatorPosition = i0;
                    return;
            }
        }
    }

    /** createColorStateList(II)Landroid/content/res/ColorStateList; */
    public static Object createColorStateList(int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA0 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        i0 = 2;
        o1 = new int[i0][];
        o0 = new int[i0];
        o2 = api.android.widget.HorizontalScrollView.SELECTED_STATE_SET;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        ((int[]) o0)[i3] = arg2;
        oA1 = api.android.widget.HorizontalScrollView.EMPTY_STATE_SET;
        i2 = 1;
        ((Object[]) o1)[i2] = oA1;
        ((int[]) o0)[i2] = arg1;
        oA0 = api.android.content.res.ColorStateList.$allocate();
        ((api.android.content.res.ColorStateList) oA0).$init(o1, o0);
        return oA0;
    }

    /** createLayoutParamsForTabs()Landroid/widget/LinearLayout$LayoutParams; */
    public static Object createLayoutParamsForTabs(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.widget.LinearLayout$LayoutParams.$allocate();
        i1 = -2;
        i2 = -1;
        ((api.android.widget.LinearLayout$LayoutParams) o0).$init(i1, i2);
        ((api.com.google.android.material.tabs.TabLayout) self).updateTabViewLayoutParams(o0);
        return o0;
    }

    /** createTabView(Lcom/google/android/material/tabs/TabLayout$Tab;)Lcom/google/android/material/tabs/TabLayout$TabView; */
    public static Object createTabView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabViewPool;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.util.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tabs.TabLayout$TabView.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.com.google.android.material.tabs.TabLayout$TabView.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.com.google.android.material.tabs.TabLayout$TabView) o0).$init(self, o1);
                case 5:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) o0).setTab(arg1);
                    i1 = 1;
                    ((api.android.view.View) o0).setFocusable(i1);
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getTabMinWidth();
                    ((api.android.view.View) o0).setMinimumWidth(i1);
                    o1 = api.com.google.android.material.tabs.TabLayout$Tab.access$300(arg1);
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.google.android.material.tabs.TabLayout$Tab.access$400(arg1);
                    ((api.android.view.View) o0).setContentDescription(arg1);
                    block = 8; continue;
                case 7:
                    arg1 = api.com.google.android.material.tabs.TabLayout$Tab.access$300(arg1);
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 8:
                    return o0;
            }
        }
    }

    /** dispatchTabReselected(Lcom/google/android/material/tabs/TabLayout$Tab;)V */
    public static void dispatchTabReselected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener.class);
                    ((api.com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener) o1).onTabReselected(arg1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** dispatchTabSelected(Lcom/google/android/material/tabs/TabLayout$Tab;)V */
    public static void dispatchTabSelected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener.class);
                    ((api.com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener) o1).onTabSelected(arg1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** dispatchTabUnselected(Lcom/google/android/material/tabs/TabLayout$Tab;)V */
    public static void dispatchTabUnselected(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener.class);
                    ((api.com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener) o1).onTabUnselected(arg1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** ensureScrollAnimator()V */
    public static void ensureScrollAnimator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.animation.ValueAnimator.$allocate();
                    ((api.android.animation.ValueAnimator) o0).$init();
                    ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator = o0;
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorTimeInterpolator;
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(o1);
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorAnimationDuration;
                    l1 = (long) i1;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator;
                    o1 = api.com.google.android.material.tabs.TabLayout$1.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$1) o1).$init(self);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                case 2:
                    return;
            }
        }
    }

    /** getDefaultHeight()I */
    public static int getDefaultHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    if (o2 == null) { block = 7; continue; }
                case 3:
                    o3 = ((api.com.google.android.material.tabs.TabLayout$Tab) o2).getIcon();
                    if (o3 == null) { block = 7; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$Tab) o2).getText();
                    i2 = api.android.text.TextUtils.isEmpty(o2);
                    if (i2 != 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).inlineLabel;
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    i0 = 72;
                    block = 9; continue;
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    i0 = 48;
                case 9:
                    return i0;
            }
        }
    }

    /** getTabMinWidth()I */
    public static int getTabMinWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).requestedTabMinWidth;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).mode;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    i1 = 2;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).scrollableTabMinWidth;
                case 7:
                    return i0;
            }
        }
    }

    /** getTabScrollRange()I */
    public static int getTabScrollRange(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
        i0 = ((api.android.view.View) o0).getWidth();
        i1 = ((api.android.view.View) self).getWidth();
        i0 = i0 - i1;
        i1 = ((api.android.view.View) self).getPaddingLeft();
        i0 = i0 - i1;
        i1 = ((api.android.view.View) self).getPaddingRight();
        i0 = i0 - i1;
        i1 = 0;
        o1 = null;
        i0 = api.java.lang.Math.max(i1, i0);
        return i0;
    }

    /** isScrollingEnabled()Z */
    public static int isScrollingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).getTabMode();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).getTabMode();
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** removeTabViewAt(I)V */
    public static void removeTabViewAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    o0 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tabs.TabLayout$TabView.class);
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    ((api.android.view.ViewGroup) o1).removeViewAt(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout$TabView) o0).reset();
                    oA1 = ((api.com.google.android.material.tabs.TabLayout) self).tabViewPool;
                    ((api.androidx.core.util.Pools$Pool) oA1).release(o0);
                case 2:
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** setSelectedTabView(I)V */
    public static void setSelectedTabView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    if (arg1 >= i0) { block = 23; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    if (i2 >= i0) { block = 23; continue; }
                case 3:
                    o3 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    o3 = ((api.android.view.ViewGroup) o3).getChildAt(i2);
                    i4 = 1;
                    if (i2 != arg1) { block = 5; continue; }
                case 4:
                    i5 = ((api.android.view.View) o3).isSelected();
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    if (i2 == arg1) { block = 15; continue; }
                case 6:
                    i5 = ((api.android.view.View) o3).isSelected();
                    if (i5 == 0) { block = 15; continue; }
                case 7:
                    if (i2 != arg1) { block = 9; continue; }
                case 8:
                    i5 = i4;
                    block = 10; continue;
                case 9:
                    i5 = i1;
                case 10:
                    ((api.android.view.View) o3).setSelected(i5);
                    if (i2 != arg1) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i4 = i1;
                case 13:
                    ((api.android.view.View) o3).setActivated(i4);
                    i4 = (o3 instanceof api.com.google.android.material.tabs.TabLayout$TabView ? 1 : 0);
                    if (i4 == 0) { block = 22; continue; }
                case 14:
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.tabs.TabLayout$TabView.class);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) o3).updateTab();
                    block = 22; continue;
                case 15:
                    if (i2 != arg1) { block = 17; continue; }
                case 16:
                    i5 = i4;
                    block = 18; continue;
                case 17:
                    i5 = i1;
                case 18:
                    ((api.android.view.View) o3).setSelected(i5);
                    if (i2 != arg1) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i4 = i1;
                case 21:
                    ((api.android.view.View) o3).setActivated(i4);
                case 22:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 23:
                    return;
            }
        }
    }

    /** setupWithViewPager(Landroidx/viewpager/widget/ViewPager;ZZ)V */
    public static void setupWithViewPager(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).viewPager;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).pageChangeListener;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.viewpager.widget.ViewPager) o0).removeOnPageChangeListener(o1);
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).adapterChangeListener;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).viewPager;
                    ((api.androidx.viewpager.widget.ViewPager) o1).removeOnAdapterChangeListener(o0);
                case 5:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).currentVpSelectedListener;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.tabs.TabLayout) self).removeOnTabSelectedListener(o0);
                    ((api.com.google.android.material.tabs.TabLayout) self).currentVpSelectedListener = o1;
                case 7:
                    if (arg1 == null) { block = 15; continue; }
                case 8:
                    ((api.com.google.android.material.tabs.TabLayout) self).viewPager = arg1;
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).pageChangeListener;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener) o0).$init(self);
                    ((api.com.google.android.material.tabs.TabLayout) self).pageChangeListener = o0;
                case 10:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).pageChangeListener;
                    ((api.com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener) o0).reset();
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).pageChangeListener;
                    ((api.androidx.viewpager.widget.ViewPager) arg1).addOnPageChangeListener(o0);
                    o0 = api.com.google.android.material.tabs.TabLayout$ViewPagerOnTabSelectedListener.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$ViewPagerOnTabSelectedListener) o0).$init(arg1);
                    ((api.com.google.android.material.tabs.TabLayout) self).currentVpSelectedListener = o0;
                    ((api.com.google.android.material.tabs.TabLayout) self).addOnTabSelectedListener(o0);
                    o0 = ((api.androidx.viewpager.widget.ViewPager) arg1).getAdapter();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.tabs.TabLayout) self).setPagerAdapter(o0, arg2);
                case 12:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).adapterChangeListener;
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = api.com.google.android.material.tabs.TabLayout$AdapterChangeListener.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$AdapterChangeListener) o0).$init(self);
                    ((api.com.google.android.material.tabs.TabLayout) self).adapterChangeListener = o0;
                case 14:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).adapterChangeListener;
                    ((api.com.google.android.material.tabs.TabLayout$AdapterChangeListener) o0).setAutoRefresh(arg2);
                    oA2 = ((api.com.google.android.material.tabs.TabLayout) self).adapterChangeListener;
                    ((api.androidx.viewpager.widget.ViewPager) arg1).addOnAdapterChangeListener(oA2);
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) arg1).getCurrentItem();
                    arg2 = 0;
                    oA2 = null;
                    i0 = 1;
                    ((api.com.google.android.material.tabs.TabLayout) self).setScrollPosition(iA1, Float.intBitsToFloat(arg2), i0);
                    block = 16; continue;
                case 15:
                    ((api.com.google.android.material.tabs.TabLayout) self).viewPager = o1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.tabs.TabLayout) self).setPagerAdapter(o1, iA1);
                case 16:
                    ((api.com.google.android.material.tabs.TabLayout) self).setupViewPagerImplicitly = arg3;
                    return;
            }
        }
    }

    /** updateAllTabs()V */
    public static void updateAllTabs(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o2).updateView();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** updateTabViewLayoutParams(Landroid/widget/LinearLayout$LayoutParams;)V */
    public static void updateTabViewLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).mode;
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabGravity;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).width = i0;
                    i0 = 0x3f800000;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).weight = Float.intBitsToFloat(i0);
                    block = 4; continue;
                case 3:
                    i0 = -2;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).width = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).weight = Float.intBitsToFloat(i0);
                case 4:
                    return;
            }
        }
    }

    /** addOnTabSelectedListener(Lcom/google/android/material/tabs/TabLayout$BaseOnTabSelectedListener;)V */
    public static void addOnTabSelectedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** addOnTabSelectedListener(Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;)V */
    public static void addOnTabSelectedListener$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout) self).addOnTabSelectedListener(arg1);
        return;
    }

    /** addTab(Lcom/google/android/material/tabs/TabLayout$Tab;)V */
    public static void addTab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
        i0 = ((api.java.util.ArrayList) o0).isEmpty();
        ((api.com.google.android.material.tabs.TabLayout) self).addTab(arg1, i0);
        return;
    }

    /** addTab(Lcom/google/android/material/tabs/TabLayout$Tab;I)V */
    public static void addTab$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
        i0 = ((api.java.util.ArrayList) o0).isEmpty();
        ((api.com.google.android.material.tabs.TabLayout) self).addTab(arg1, arg2, i0);
        return;
    }

    /** addTab(Lcom/google/android/material/tabs/TabLayout$Tab;IZ)V */
    public static void addTab$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).parent;
                    if (o0 != self) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).configureTab(arg1, arg2);
                    ((api.com.google.android.material.tabs.TabLayout) self).addTabView(arg1);
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).select();
                case 3:
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Tab belongs to a different TabLayout.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addTab(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V */
    public static void addTab$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
        i0 = ((api.java.util.ArrayList) o0).size();
        ((api.com.google.android.material.tabs.TabLayout) self).addTab(arg1, i0, arg2);
        return;
    }

    /** addView(Landroid/view/View;)V */
    public static void addView(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout) self).addViewInternal(arg1);
        return;
    }

    /** addView(Landroid/view/View;I)V */
    public static void addView$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout) self).addViewInternal(arg1);
        return;
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout) self).addViewInternal(arg1);
        return;
    }

    /** addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void addView$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout) self).addViewInternal(arg1);
        return;
    }

    /** clearOnTabSelectedListeners()V */
    public static void clearOnTabSelectedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
        ((api.java.util.ArrayList) o0).clear();
        return;
    }

    /** createTabFromPool()Lcom/google/android/material/tabs/TabLayout$Tab; */
    public static Object createTabFromPool(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.tabs.TabLayout.tabPool;
                    o0 = ((api.androidx.core.util.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.tabs.TabLayout$Tab.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o0).$init();
                case 2:
                    return o0;
            }
        }
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.tabs.TabLayout) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/widget/FrameLayout$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.widget.FrameLayout) self).generateDefaultLayoutParams();
        return arg1;
    }

    /** getSelectedTabPosition()I */
    public static int getSelectedTabPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedTab;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getPosition();
                    block = 3; continue;
                case 2:
                    i0 = -1;
                case 3:
                    return i0;
            }
        }
    }

    /** getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab; */
    public static Object getTabAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).getTabCount();
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return oA1;
            }
        }
    }

    /** getTabCount()I */
    public static int getTabCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** getTabGravity()I */
    public static int getTabGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabGravity;
        return i0;
    }

    /** getTabIconTint()Landroid/content/res/ColorStateList; */
    public static Object getTabIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabIconTint;
        return o0;
    }

    /** getTabIndicatorAnimationMode()I */
    public static int getTabIndicatorAnimationMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorAnimationMode;
        return i0;
    }

    /** getTabIndicatorGravity()I */
    public static int getTabIndicatorGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorGravity;
        return i0;
    }

    /** getTabMaxWidth()I */
    public static int getTabMaxWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabMaxWidth;
        return i0;
    }

    /** getTabMode()I */
    public static int getTabMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).mode;
        return i0;
    }

    /** getTabRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getTabRippleColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabRippleColorStateList;
        return o0;
    }

    /** getTabSelectedIndicator()Landroid/graphics/drawable/Drawable; */
    public static Object getTabSelectedIndicator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabSelectedIndicator;
        return o0;
    }

    /** getTabTextColors()Landroid/content/res/ColorStateList; */
    public static Object getTabTextColors(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors;
        return o0;
    }

    /** hasUnboundedRipple()Z */
    public static int hasUnboundedRipple(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).unboundedRipple;
        return i0;
    }

    /** isInlineLabel()Z */
    public static int isInlineLabel(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).inlineLabel;
        return i0;
    }

    /** isTabIndicatorFullWidth()Z */
    public static int isTabIndicatorFullWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorFullWidth;
        return i0;
    }

    /** newTab()Lcom/google/android/material/tabs/TabLayout$Tab; */
    public static Object newTab(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).createTabFromPool();
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o0).parent = self;
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).createTabView(o0);
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o0).view = o1;
                    i1 = api.com.google.android.material.tabs.TabLayout$Tab.access$000(o0);
                    i2 = -1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).view;
                    i2 = api.com.google.android.material.tabs.TabLayout$Tab.access$000(o0);
                    ((api.android.view.View) o1).setId(i2);
                case 2:
                    return o0;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self);
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).viewPager;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getParent();
                    i1 = (o0 instanceof api.androidx.viewpager.widget.ViewPager ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.viewpager.widget.ViewPager.class);
                    i1 = 1;
                    ((api.com.google.android.material.tabs.TabLayout) self).setupWithViewPager(o0, i1, i1);
                case 3:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).setupViewPagerImplicitly;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.tabs.TabLayout) self).setupWithViewPager(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.tabs.TabLayout) self).setupViewPagerImplicitly = i0;
                case 2:
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i1 = ((api.android.view.ViewGroup) o1).getChildCount();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    o1 = ((api.android.view.ViewGroup) o1).getChildAt(i0);
                    i2 = (o1 instanceof api.com.google.android.material.tabs.TabLayout$TabView ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tabs.TabLayout$TabView.class);
                    api.com.google.android.material.tabs.TabLayout$TabView.access$500(o1, arg1);
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
        i0 = ((api.com.google.android.material.tabs.TabLayout) self).getTabCount();
        i1 = 0;
        o1 = null;
        i2 = 1;
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(i2, i0, i1, i2);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionInfo(o0);
        return;
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).isScrollingEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.widget.HorizontalScrollView) self).$parent$onInterceptTouchEvent(arg1);
                    if (iA1 == 0) { block = 3; continue; }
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

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getDefaultHeight();
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.dpToPx(o0, i1));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    i1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i2 = -2147483648;
                    i3 = 0;
                    o3 = null;
                    i4 = 0x40000000;
                    i5 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg2 = ((api.android.view.View) self).getPaddingTop();
                    i0 = i0 + arg2;
                    arg2 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 + arg2;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i4);
                    block = 7; continue;
                case 4:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i1 != i5) { block = 7; continue; }
                case 5:
                    i1 = api.android.view.View$MeasureSpec.getSize(arg2);
                    if (i1 < i0) { block = 7; continue; }
                case 6:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    ((api.android.view.View) o1).setMinimumHeight(i0);
                case 7:
                    i0 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).requestedTabMaxWidth;
                    if (i1 <= 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = 56;
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.dpToPx(o1, i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i0);
                case 11:
                    ((api.com.google.android.material.tabs.TabLayout) self).tabMaxWidth = i1;
                case 12:
                    ((api.android.widget.HorizontalScrollView) self).$parent$onMeasure(arg1, arg2);
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (arg1 != i5) { block = 21; continue; }
                case 13:
                    oA1 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).mode;
                    if (i0 == 0) { block = 19; continue; }
                case 14:
                    if (i0 == i5) { block = 17; continue; }
                case 15:
                    i1 = 2;
                    if (i0 == i1) { block = 19; continue; }
                case 16:
                    block = 21; continue;
                case 17:
                    i0 = ((api.android.view.View) oA1).getMeasuredWidth();
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    if (i0 == i1) { block = 21; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i0 = ((api.android.view.View) oA1).getMeasuredWidth();
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    if (i0 >= i1) { block = 21; continue; }
                case 20:
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 + i1;
                    o1 = ((api.android.view.View) oA1).getLayoutParams();
                    i1 = ((api.android.view.ViewGroup$LayoutParams) o1).height;
                    arg2 = api.android.view.ViewGroup.getChildMeasureSpec(arg2, i0, i1);
                    i0 = ((api.android.view.View) self).getMeasuredWidth();
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i4);
                    ((api.android.view.View) oA1).measure(i0, arg2);
                case 21:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 8;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).isScrollingEnabled();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    iA1 = ((api.android.widget.HorizontalScrollView) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** populateFromPagerAdapter()V */
    public static void populateFromPagerAdapter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.tabs.TabLayout) self).removeAllTabs();
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).pagerAdapter;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    o3 = ((api.com.google.android.material.tabs.TabLayout) self).newTab();
                    o4 = ((api.com.google.android.material.tabs.TabLayout) self).pagerAdapter;
                    o4 = ((api.androidx.viewpager.widget.PagerAdapter) o4).getPageTitle(i2);
                    o3 = ((api.com.google.android.material.tabs.TabLayout$Tab) o3).setText(o4);
                    ((api.com.google.android.material.tabs.TabLayout) self).addTab(o3, i1);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).viewPager;
                    if (o1 == null) { block = 9; continue; }
                case 5:
                    if (i0 <= 0) { block = 9; continue; }
                case 6:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) o1).getCurrentItem();
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getSelectedTabPosition();
                    if (i0 == i1) { block = 9; continue; }
                case 7:
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getTabCount();
                    if (i0 >= i1) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).getTabAt(i0);
                    ((api.com.google.android.material.tabs.TabLayout) self).selectTab(o0);
                case 9:
                    return;
            }
        }
    }

    /** releaseFromTabPool(Lcom/google/android/material/tabs/TabLayout$Tab;)Z */
    public static int releaseFromTabPool(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.com.google.android.material.tabs.TabLayout.tabPool;
        iA1 = ((api.androidx.core.util.Pools$Pool) o0).release(arg1);
        return iA1;
    }

    /** removeAllTabs()V */
    public static void removeAllTabs(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.tabs.TabLayout) self).removeTabViewAt(i0);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    ((api.java.util.Iterator) o0).remove();
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o1).reset();
                    ((api.com.google.android.material.tabs.TabLayout) self).releaseFromTabPool(o1);
                    block = 4; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.tabs.TabLayout) self).selectedTab = o0;
                    return;
            }
        }
    }

    /** removeOnTabSelectedListener(Lcom/google/android/material/tabs/TabLayout$BaseOnTabSelectedListener;)V */
    public static void removeOnTabSelectedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListeners;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return;
    }

    /** removeOnTabSelectedListener(Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;)V */
    public static void removeOnTabSelectedListener$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout) self).removeOnTabSelectedListener(arg1);
        return;
    }

    /** removeTab(Lcom/google/android/material/tabs/TabLayout$Tab;)V */
    public static void removeTab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).parent;
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).getPosition();
                    ((api.com.google.android.material.tabs.TabLayout) self).removeTabAt(iA1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Tab does not belong to this TabLayout.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** removeTabAt(I)V */
    public static void removeTabAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedTab;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getPosition();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.com.google.android.material.tabs.TabLayout) self).removeTabViewAt(arg1);
                    o2 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    o2 = ((api.java.util.ArrayList) o2).remove(arg1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o2).reset();
                    ((api.com.google.android.material.tabs.TabLayout) self).releaseFromTabPool(o2);
                case 5:
                    o2 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i3 = -1;
                    i4 = arg1;
                case 6:
                    if (i4 >= i2) { block = 10; continue; }
                case 7:
                    o5 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    i5 = ((api.com.google.android.material.tabs.TabLayout$Tab) o5).getPosition();
                    i6 = ((api.com.google.android.material.tabs.TabLayout) self).indicatorPosition;
                    if (i5 != i6) { block = 9; continue; }
                case 8:
                    i3 = i4;
                case 9:
                    o5 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.tabs.TabLayout$Tab.class);
                    ((api.com.google.android.material.tabs.TabLayout$Tab) o5).setPosition(i4);
                    i4 = i4 + 1;
                    block = 6; continue;
                case 10:
                    ((api.com.google.android.material.tabs.TabLayout) self).indicatorPosition = i3;
                    if (i0 != arg1) { block = 15; continue; }
                case 11:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    arg1 = 0;
                    oA1 = null;
                    block = 14; continue;
                case 13:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabs;
                    arg1 = arg1 + -1;
                    arg1 = api.java.lang.Math.max(i1, arg1);
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.tabs.TabLayout$Tab.class);
                case 14:
                    ((api.com.google.android.material.tabs.TabLayout) self).selectTab(oA1);
                case 15:
                    return;
            }
        }
    }

    /** selectTab(Lcom/google/android/material/tabs/TabLayout$Tab;)V */
    public static void selectTab(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.tabs.TabLayout) self).selectTab(arg1, i0);
        return;
    }

    /** selectTab(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V */
    public static void selectTab$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedTab;
                    if (o0 != arg1) { block = 3; continue; }
                case 1:
                    if (o0 == null) { block = 19; continue; }
                case 2:
                    ((api.com.google.android.material.tabs.TabLayout) self).dispatchTabReselected(arg1);
                    iA1 = ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).getPosition();
                    ((api.com.google.android.material.tabs.TabLayout) self).animateToTab(iA1);
                    block = 19; continue;
                case 3:
                    i1 = -1;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.com.google.android.material.tabs.TabLayout$Tab) arg1).getPosition();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    if (arg2 == 0) { block = 14; continue; }
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    arg2 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).getPosition();
                    if (arg2 != i1) { block = 11; continue; }
                case 9:
                    if (i2 == i1) { block = 11; continue; }
                case 10:
                    arg2 = 0;
                    oA2 = null;
                    i3 = 1;
                    ((api.com.google.android.material.tabs.TabLayout) self).setScrollPosition(i2, Float.intBitsToFloat(arg2), i3);
                    block = 12; continue;
                case 11:
                    ((api.com.google.android.material.tabs.TabLayout) self).animateToTab(i2);
                case 12:
                    if (i2 == i1) { block = 14; continue; }
                case 13:
                    ((api.com.google.android.material.tabs.TabLayout) self).setSelectedTabView(i2);
                case 14:
                    ((api.com.google.android.material.tabs.TabLayout) self).selectedTab = arg1;
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    oA2 = ((api.com.google.android.material.tabs.TabLayout$Tab) o0).parent;
                    if (oA2 == null) { block = 17; continue; }
                case 16:
                    ((api.com.google.android.material.tabs.TabLayout) self).dispatchTabUnselected(o0);
                case 17:
                    if (arg1 == null) { block = 19; continue; }
                case 18:
                    ((api.com.google.android.material.tabs.TabLayout) self).dispatchTabSelected(arg1);
                case 19:
                    return;
            }
        }
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        api.com.google.android.material.shape.MaterialShapeUtils.setElevation(self, Float.intBitsToFloat(bits1));
        return;
    }

    /** setInlineLabel(Z)V */
    public static void setInlineLabel(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).inlineLabel;
                    if (i0 == arg1) { block = 7; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).inlineLabel = arg1;
                    arg1 = 0;
                    oA1 = null;
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    if (arg1 >= i0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    o0 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
                    i1 = (o0 instanceof api.com.google.android.material.tabs.TabLayout$TabView ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tabs.TabLayout$TabView.class);
                    ((api.com.google.android.material.tabs.TabLayout$TabView) o0).updateOrientation();
                case 5:
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 6:
                    ((api.com.google.android.material.tabs.TabLayout) self).applyModeAndGravity();
                case 7:
                    return;
            }
        }
    }

    /** setInlineLabelResource(I)V */
    public static void setInlineLabelResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.tabs.TabLayout) self).setInlineLabel(arg1);
        return;
    }

    /** setOnTabSelectedListener(Lcom/google/android/material/tabs/TabLayout$BaseOnTabSelectedListener;)V */
    public static void setOnTabSelectedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).selectedListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).removeOnTabSelectedListener(o0);
                case 2:
                    ((api.com.google.android.material.tabs.TabLayout) self).selectedListener = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.tabs.TabLayout) self).addOnTabSelectedListener(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setOnTabSelectedListener(Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;)V */
    public static void setOnTabSelectedListener$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout) self).setOnTabSelectedListener(arg1);
        return;
    }

    /** setPagerAdapter(Landroidx/viewpager/widget/PagerAdapter;Z)V */
    public static void setPagerAdapter(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).pagerAdapter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).pagerAdapterObserver;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.viewpager.widget.PagerAdapter) o0).unregisterDataSetObserver(o1);
                case 3:
                    ((api.com.google.android.material.tabs.TabLayout) self).pagerAdapter = arg1;
                    if (arg2 == 0) { block = 8; continue; }
                case 4:
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    oA2 = ((api.com.google.android.material.tabs.TabLayout) self).pagerAdapterObserver;
                    if (oA2 != null) { block = 7; continue; }
                case 6:
                    oA2 = api.com.google.android.material.tabs.TabLayout$PagerAdapterObserver.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$PagerAdapterObserver) oA2).$init(self);
                    ((api.com.google.android.material.tabs.TabLayout) self).pagerAdapterObserver = oA2;
                case 7:
                    oA2 = ((api.com.google.android.material.tabs.TabLayout) self).pagerAdapterObserver;
                    ((api.androidx.viewpager.widget.PagerAdapter) arg1).registerDataSetObserver(oA2);
                case 8:
                    ((api.com.google.android.material.tabs.TabLayout) self).populateFromPagerAdapter();
                    return;
            }
        }
    }

    /** setScrollAnimatorListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void setScrollAnimatorListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.tabs.TabLayout) self).ensureScrollAnimator();
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator;
        ((api.android.animation.Animator) o0).addListener(arg1);
        return;
    }

    /** setScrollPosition(IFZ)V */
    public static void setScrollPosition(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.tabs.TabLayout) self).setScrollPosition(arg1, Float.intBitsToFloat(bits2), arg3, i0);
        return;
    }

    /** setScrollPosition(IFZZ)V */
    public static void setScrollPosition$2(Object self, int arg1, float arg2, int arg3, int arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i5 = 1;
        o0 = self;
        i1 = arg1;
        i2 = bits2;
        i3 = arg3;
        i4 = arg4;
        ((api.com.google.android.material.tabs.TabLayout) o0).setScrollPosition(i1, Float.intBitsToFloat(i2), i3, i4, i5);
        return;
    }

    /** setScrollPosition(IFZZZ)V */
    public static void setScrollPosition$3(Object self, int arg1, float arg2, int arg3, int arg4, int arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null, o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits((float) arg1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits2));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 30; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i1 = ((api.android.view.ViewGroup) o1).getChildCount();
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    block = 30; continue;
                case 3:
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    oA4 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) oA4).setIndicatorPositionFromTabPosition(arg1, Float.intBitsToFloat(bits2));
                case 5:
                    oA4 = ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator;
                    if (oA4 == null) { block = 8; continue; }
                case 6:
                    arg4 = ((api.android.animation.ValueAnimator) oA4).isRunning();
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    oA4 = ((api.com.google.android.material.tabs.TabLayout) self).scrollAnimator;
                    ((api.android.animation.ValueAnimator) oA4).cancel();
                case 8:
                    bits2 = ((api.com.google.android.material.tabs.TabLayout) self).calculateScrollXForTab(arg1, Float.intBitsToFloat(bits2));
                    arg4 = ((api.android.view.View) self).getScrollX();
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getSelectedTabPosition();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (arg1 >= i1) { block = 10; continue; }
                case 9:
                    if (bits2 >= arg4) { block = 13; continue; }
                case 10:
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getSelectedTabPosition();
                    if (arg1 <= i1) { block = 12; continue; }
                case 11:
                    if (bits2 <= arg4) { block = 13; continue; }
                case 12:
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getSelectedTabPosition();
                    if (arg1 != i1) { block = 14; continue; }
                case 13:
                    i1 = i3;
                    block = 15; continue;
                case 14:
                    i1 = i2;
                case 15:
                    i4 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (i4 != i3) { block = 22; continue; }
                case 16:
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getSelectedTabPosition();
                    if (arg1 >= i1) { block = 18; continue; }
                case 17:
                    if (bits2 <= arg4) { block = 25; continue; }
                case 18:
                    i1 = ((api.com.google.android.material.tabs.TabLayout) self).getSelectedTabPosition();
                    if (arg1 <= i1) { block = 20; continue; }
                case 19:
                    if (bits2 >= arg4) { block = 25; continue; }
                case 20:
                    arg4 = ((api.com.google.android.material.tabs.TabLayout) self).getSelectedTabPosition();
                    if (arg1 != arg4) { block = 23; continue; }
                case 21:
                    block = 25; continue;
                case 22:
                    if (i1 != 0) { block = 25; continue; }
                case 23:
                    arg4 = ((api.com.google.android.material.tabs.TabLayout) self).viewPagerScrollState;
                    if (arg4 == i3) { block = 25; continue; }
                case 24:
                    if (arg5 == 0) { block = 28; continue; }
                case 25:
                    if (arg1 >= 0) { block = 27; continue; }
                case 26:
                    bits2 = i2;
                case 27:
                    ((api.android.view.View) self).scrollTo(bits2, i2);
                case 28:
                    if (arg3 == 0) { block = 30; continue; }
                case 29:
                    ((api.com.google.android.material.tabs.TabLayout) self).setSelectedTabView(i0);
                case 30:
                    return;
            }
        }
    }

    /** setSelectedTabIndicator(I)V */
    public static void setSelectedTabIndicator(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    ((api.com.google.android.material.tabs.TabLayout) self).setSelectedTabIndicator(oA1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.tabs.TabLayout) self).setSelectedTabIndicator(oA1);
                case 3:
                    return;
            }
        }
    }

    /** setSelectedTabIndicator(Landroid/graphics/drawable/Drawable;)V */
    public static void setSelectedTabIndicator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.graphics.drawable.GradientDrawable.$allocate();
                    ((api.android.graphics.drawable.GradientDrawable) arg1).$init();
                case 2:
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    ((api.com.google.android.material.tabs.TabLayout) self).tabSelectedIndicator = arg1;
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabSelectedIndicatorColor;
                    api.com.google.android.material.drawable.DrawableUtils.setTint(arg1, i0);
                    iA1 = ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorHeight;
                    i0 = -1;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.tabs.TabLayout) self).tabSelectedIndicator;
                    iA1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                case 4:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) o0).setSelectedIndicatorHeight(iA1);
                    return;
            }
        }
    }

    /** setSelectedTabIndicatorColor(I)V */
    public static void setSelectedTabIndicatorColor(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.com.google.android.material.tabs.TabLayout) self).tabSelectedIndicatorColor = arg1;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabSelectedIndicator;
        api.com.google.android.material.drawable.DrawableUtils.setTint(o0, arg1);
        arg1 = 0;
        oA1 = null;
        ((api.com.google.android.material.tabs.TabLayout) self).updateTabViews(arg1);
        return;
    }

    /** setSelectedTabIndicatorGravity(I)V */
    public static void setSelectedTabIndicatorGravity(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorGravity;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorGravity = arg1;
                    oA1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setSelectedTabIndicatorHeight(I)V */
    public static void setSelectedTabIndicatorHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorHeight = arg1;
        o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
        ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) o0).setSelectedIndicatorHeight(arg1);
        return;
    }

    /** setTabGravity(I)V */
    public static void setTabGravity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).tabGravity;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).tabGravity = arg1;
                    ((api.com.google.android.material.tabs.TabLayout) self).applyModeAndGravity();
                case 2:
                    return;
            }
        }
    }

    /** setTabIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setTabIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabIconTint;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIconTint = arg1;
                    ((api.com.google.android.material.tabs.TabLayout) self).updateAllTabs();
                case 2:
                    return;
            }
        }
    }

    /** setTabIconTintResource(I)V */
    public static void setTabIconTintResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.tabs.TabLayout) self).setTabIconTint(oA1);
        return;
    }

    /** setTabIndicatorAnimationMode(I)V */
    public static void setTabIndicatorAnimationMode(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorAnimationMode = arg1;
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.google.android.material.tabs.FadeTabIndicatorInterpolator.$allocate();
                    ((api.com.google.android.material.tabs.FadeTabIndicatorInterpolator) oA1).$init();
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorInterpolator = oA1;
                    block = 7; continue;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " is not a valid TabIndicatorAnimationMode";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 5:
                    oA1 = api.com.google.android.material.tabs.ElasticTabIndicatorInterpolator.$allocate();
                    ((api.com.google.android.material.tabs.ElasticTabIndicatorInterpolator) oA1).$init();
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorInterpolator = oA1;
                    block = 7; continue;
                case 6:
                    oA1 = api.com.google.android.material.tabs.TabIndicatorInterpolator.$allocate();
                    ((api.com.google.android.material.tabs.TabIndicatorInterpolator) oA1).$init();
                    ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorInterpolator = oA1;
                case 7:
                    return;
            }
        }
    }

    /** setTabIndicatorFullWidth(Z)V */
    public static void setTabIndicatorFullWidth(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.com.google.android.material.tabs.TabLayout) self).tabIndicatorFullWidth = arg1;
        oA1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
        api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator.access$100(oA1);
        oA1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
        api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(oA1);
        return;
    }

    /** setTabMode(I)V */
    public static void setTabMode(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).mode;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).mode = arg1;
                    ((api.com.google.android.material.tabs.TabLayout) self).applyModeAndGravity();
                case 2:
                    return;
            }
        }
    }

    /** setTabRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setTabRippleColor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabRippleColorStateList;
                    if (o0 == arg1) { block = 6; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).tabRippleColorStateList = arg1;
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    if (iA1 >= i0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    o0 = ((api.android.view.ViewGroup) o0).getChildAt(iA1);
                    i1 = (o0 instanceof api.com.google.android.material.tabs.TabLayout$TabView ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tabs.TabLayout$TabView.class);
                    o1 = ((api.android.view.View) self).getContext();
                    api.com.google.android.material.tabs.TabLayout$TabView.access$200(o0, o1);
                case 5:
                    iA1 = iA1 + 1;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** setTabRippleColorResource(I)V */
    public static void setTabRippleColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.tabs.TabLayout) self).setTabRippleColor(oA1);
        return;
    }

    /** setTabTextColors(II)V */
    public static void setTabTextColors(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = api.com.google.android.material.tabs.TabLayout.createColorStateList(arg1, arg2);
        ((api.com.google.android.material.tabs.TabLayout) self).setTabTextColors(oA1);
        return;
    }

    /** setTabTextColors(Landroid/content/res/ColorStateList;)V */
    public static void setTabTextColors$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).tabTextColors = arg1;
                    ((api.com.google.android.material.tabs.TabLayout) self).updateAllTabs();
                case 2:
                    return;
            }
        }
    }

    /** setTabsFromPagerAdapter(Landroidx/viewpager/widget/PagerAdapter;)V */
    public static void setTabsFromPagerAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.tabs.TabLayout) self).setPagerAdapter(arg1, i0);
        return;
    }

    /** setUnboundedRipple(Z)V */
    public static void setUnboundedRipple(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).unboundedRipple;
                    if (i0 == arg1) { block = 6; continue; }
                case 1:
                    ((api.com.google.android.material.tabs.TabLayout) self).unboundedRipple = arg1;
                    arg1 = 0;
                    oA1 = null;
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    if (arg1 >= i0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    o0 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
                    i1 = (o0 instanceof api.com.google.android.material.tabs.TabLayout$TabView ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tabs.TabLayout$TabView.class);
                    o1 = ((api.android.view.View) self).getContext();
                    api.com.google.android.material.tabs.TabLayout$TabView.access$200(o0, o1);
                case 5:
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** setUnboundedRippleResource(I)V */
    public static void setUnboundedRippleResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.tabs.TabLayout) self).setUnboundedRipple(arg1);
        return;
    }

    /** setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V */
    public static void setupWithViewPager$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.tabs.TabLayout) self).setupWithViewPager(arg1, i0);
        return;
    }

    /** setupWithViewPager(Landroidx/viewpager/widget/ViewPager;Z)V */
    public static void setupWithViewPager$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.tabs.TabLayout) self).setupWithViewPager(arg1, arg2, i0);
        return;
    }

    /** shouldDelayChildPressedState()Z */
    public static int shouldDelayChildPressedState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) self).getTabScrollRange();
                    if (i0 <= 0) { block = 2; continue; }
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

    /** updateTabViews(Z)V */
    public static void updateTabViews(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    i1 = ((api.android.view.ViewGroup) o1).getChildCount();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabLayout) self).slidingTabIndicator;
                    o1 = ((api.android.view.ViewGroup) o1).getChildAt(i0);
                    i2 = ((api.com.google.android.material.tabs.TabLayout) self).getTabMinWidth();
                    ((api.android.view.View) o1).setMinimumWidth(i2);
                    o2 = ((api.android.view.View) o1).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.android.widget.LinearLayout$LayoutParams.class);
                    ((api.com.google.android.material.tabs.TabLayout) self).updateTabViewLayoutParams(o2);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o1).requestLayout();
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** updateViewPagerScrollState(I)V */
    public static void updateViewPagerScrollState(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout) self).viewPagerScrollState = arg1;
        return;
    }
}
