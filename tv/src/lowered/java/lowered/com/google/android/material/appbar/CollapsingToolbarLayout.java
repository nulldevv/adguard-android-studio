package lowered.com.google.android.material.appbar;

/** CollapsingToolbarLayout.java (com.google.android.material.appbar.CollapsingToolbarLayout) */
public final class CollapsingToolbarLayout {
    public static final int DEFAULT_SCRIM_ANIMATION_DURATION = 600;
    public static final int DEF_STYLE_RES = 0;
    public static final int TITLE_COLLAPSE_MODE_FADE = 1;
    public static int TITLE_COLLAPSE_MODE_SCALE;
    /** Lcom/google/android/material/internal/CollapsingTextHelper; */
    public Object collapsingTextHelper;
    public boolean collapsingTitleEnabled;
    /** Landroid/graphics/drawable/Drawable; */
    public Object contentScrim;
    public int currentOffset;
    public boolean drawCollapsingTitle;
    /** Landroid/view/View; */
    public Object dummyView;
    /** Lcom/google/android/material/elevation/ElevationOverlayProvider; */
    public Object elevationOverlayProvider;
    public int expandedMarginBottom;
    public int expandedMarginEnd;
    public int expandedMarginStart;
    public int expandedMarginTop;
    public int extraMultilineHeight;
    public boolean extraMultilineHeightEnabled;
    public boolean forceApplySystemWindowInsetTop;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object lastInsets;
    /** Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener; */
    public Object onOffsetChangedListener;
    public boolean refreshToolbar;
    public int scrimAlpha;
    public long scrimAnimationDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object scrimAnimationFadeInInterpolator;
    /** Landroid/animation/TimeInterpolator; */
    public Object scrimAnimationFadeOutInterpolator;
    /** Landroid/animation/ValueAnimator; */
    public Object scrimAnimator;
    public int scrimVisibleHeightTrigger;
    public boolean scrimsAreShown;
    /** Landroid/graphics/drawable/Drawable; */
    public Object statusBarScrim;
    public int titleCollapseMode;
    /** Landroid/graphics/Rect; */
    public Object tmpRect;
    /** Landroid/view/ViewGroup; */
    public Object toolbar;
    /** Landroid/view/View; */
    public Object toolbarDirectChild;
    public int toolbarId;
    public int topInsetApplied;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Design_CollapsingToolbar;
        api.com.google.android.material.appbar.CollapsingToolbarLayout.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.collapsingToolbarLayoutStyle;
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null, o8 = null, o9 = null, oA3 = null;
        int i0 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = api.com.google.android.material.appbar.CollapsingToolbarLayout.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
                    ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
                    iA1 = 1;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).refreshToolbar = iA1;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).tmpRect = o0;
                    i6 = -1;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimVisibleHeightTrigger = i6;
                    i7 = 0;
                    o7 = null;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).topInsetApplied = i7;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).extraMultilineHeight = i7;
                    o8 = ((api.android.view.View) self).getContext();
                    o9 = api.com.google.android.material.internal.CollapsingTextHelper.$allocate();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).$init(self);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper = o9;
                    o0 = api.com.google.android.material.animation.AnimationUtils.DECELERATE_INTERPOLATOR;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setTextSizeInterpolator(o0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setRtlTextDirectionHeuristicsEnabled(i7);
                    o0 = api.com.google.android.material.elevation.ElevationOverlayProvider.$allocate();
                    ((api.com.google.android.material.elevation.ElevationOverlayProvider) o0).$init(o8);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).elevationOverlayProvider = o0;
                    o2 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout;
                    o5 = new int[i7];
                    o0 = o8;
                    o1 = arg2;
                    i3 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleGravity;
                    i0 = 0x800053;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, i0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setExpandedTextGravity(arg3);
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleGravity;
                    i0 = 0x800013;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, i0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setCollapsedTextGravity(arg3);
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMargin;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginBottom = arg3;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginEnd = arg3;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginTop = arg3;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginStart = arg3;
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginStart;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginStart;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginStart = arg3;
                case 2:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginEnd;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginEnd;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginEnd = arg3;
                case 4:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginTop;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginTop;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginTop = arg3;
                case 6:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginBottom;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginBottom;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginBottom = arg3;
                case 8:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_titleEnabled;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, iA1);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled = arg3;
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_title;
                    oA3 = ((api.android.content.res.TypedArray) arg2).getText(arg3);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setTitle(oA3);
                    arg3 = api.com.google.android.material.R$style.TextAppearance_Design_CollapsingToolbar_Expanded;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setExpandedTextAppearance(arg3);
                    arg3 = api.androidx.appcompat.R$style.TextAppearance_AppCompat_Widget_ActionBar_Title;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setCollapsedTextAppearance(arg3);
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleTextAppearance;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleTextAppearance;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i7);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setExpandedTextAppearance(arg3);
                case 10:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 12; continue; }
                case 11:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i7);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setCollapsedTextAppearance(arg3);
                case 12:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_titleTextEllipsize;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_titleTextEllipsize;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, i6);
                    oA3 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).convertEllipsizeToTruncateAt(arg3);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setTitleEllipsize(oA3);
                case 14:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleTextColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 16; continue; }
                case 15:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleTextColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o8, arg2, arg3);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setExpandedTextColor(oA3);
                case 16:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 18; continue; }
                case 17:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o8, arg2, arg3);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setCollapsedTextColor(oA3);
                case 18:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i6);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimVisibleHeightTrigger = arg3;
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_maxLines;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 20; continue; }
                case 19:
                    arg3 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_maxLines;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, iA1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setMaxLines(iA1);
                case 20:
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_titlePositionInterpolator;
                    iA1 = ((api.android.content.res.TypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_titlePositionInterpolator;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getResourceId(iA1, i7);
                    arg1 = api.android.view.animation.AnimationUtils.loadInterpolator(o8, iA1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o9).setPositionInterpolator(arg1);
                case 22:
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_scrimAnimationDuration;
                    arg3 = 600;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getInt(iA1, arg3);
                    l0 = (long) iA1;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimationDuration = l0;
                    iA1 = api.com.google.android.material.R$attr.motionEasingStandardInterpolator;
                    oA3 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
                    arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o8, iA1, oA3);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimationFadeInInterpolator = arg1;
                    iA1 = api.com.google.android.material.R$attr.motionEasingStandardInterpolator;
                    oA3 = api.com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
                    arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o8, iA1, oA3);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimationFadeOutInterpolator = arg1;
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_contentScrim;
                    arg1 = ((api.android.content.res.TypedArray) arg2).getDrawable(iA1);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setContentScrim(arg1);
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_statusBarScrim;
                    arg1 = ((api.android.content.res.TypedArray) arg2).getDrawable(iA1);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setStatusBarScrim(arg1);
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_titleCollapseMode;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getInt(iA1, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setTitleCollapseMode(iA1);
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_toolbarId;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getResourceId(iA1, i6);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbarId = iA1;
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(iA1, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).forceApplySystemWindowInsetTop = iA1;
                    iA1 = api.com.google.android.material.R$styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(iA1, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).extraMultilineHeightEnabled = iA1;
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    ((api.android.view.View) self).setWillNotDraw(i7);
                    arg1 = api.com.google.android.material.appbar.CollapsingToolbarLayout$1.$allocate();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout$1) arg1).$init(self);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(self, arg1);
                    return;
            }
        }
    }

    /** animateScrim(I)V */
    public static void animateScrim(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).ensureToolbar();
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimator;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.android.animation.ValueAnimator.$allocate();
                    ((api.android.animation.ValueAnimator) o0).$init();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimator = o0;
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    if (arg1 <= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimationFadeInInterpolator;
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimationFadeOutInterpolator;
                case 4:
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(o1);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimator;
                    o1 = api.com.google.android.material.appbar.CollapsingToolbarLayout$2.$allocate();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout$2) o1).$init(self);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                    block = 7; continue;
                case 5:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimator;
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 7:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimator;
                    l1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimationDuration;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimator;
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    oA1 = new int[] {i1, arg1};
                    ((api.android.animation.ValueAnimator) o0).setIntValues(oA1);
                    oA1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimator;
                    ((api.android.animation.ValueAnimator) oA1).start();
                    return;
            }
        }
    }

    /** convertEllipsizeToTruncateAt(I)Landroid/text/TextUtils$TruncateAt; */
    public static Object convertEllipsizeToTruncateAt(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    oA1 = api.android.text.TextUtils$TruncateAt.END;
                    return oA1;
                case 4:
                    oA1 = api.android.text.TextUtils$TruncateAt.MARQUEE;
                    return oA1;
                case 5:
                    oA1 = api.android.text.TextUtils$TruncateAt.MIDDLE;
                    return oA1;
                case 6:
                    oA1 = api.android.text.TextUtils$TruncateAt.START;
                    return oA1;
            }
        }
    }

    /** disableLiftOnScrollIfNeeded(Lcom/google/android/material/appbar/AppBarLayout;)V */
    public static void disableLiftOnScrollIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).isTitleCollapseFadeMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout) arg1).setLiftOnScroll(i0);
                case 2:
                    return;
            }
        }
    }

    /** ensureToolbar()V */
    public static void ensureToolbar(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).refreshToolbar;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar = o0;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbarDirectChild = o0;
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbarId;
                    i2 = -1;
                    if (i1 == i2) { block = 5; continue; }
                case 3:
                    o1 = ((api.android.view.View) self).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar = o1;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).findDirectChild(o1);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbarDirectChild = o1;
                case 5:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 12; continue; }
                case 6:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i3 = i2;
                case 7:
                    if (i3 >= i1) { block = 11; continue; }
                case 8:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    i5 = api.com.google.android.material.appbar.CollapsingToolbarLayout.isToolbar(o4);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    o0 = o4;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 11; continue;
                case 10:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 11:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar = o0;
                case 12:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateDummyView();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).refreshToolbar = i2;
                    return;
            }
        }
    }

    /** findDirectChild(Landroid/view/View;)Landroid/view/View; */
    public static Object findDirectChild(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                case 1:
                    if (o0 == self) { block = 6; continue; }
                case 2:
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = o0;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                case 5:
                    o0 = ((api.android.view.ViewParent) o0).getParent();
                    block = 1; continue;
                case 6:
                    return arg1;
            }
        }
    }

    /** getHeightWithMargins(Landroid/view/View;)I */
    public static int getHeightWithMargins(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    iA0 = ((api.android.view.View) arg1).getMeasuredHeight();
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    iA0 = iA0 + i1;
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    iA0 = iA0 + i0;
                    return iA0;
                case 2:
                    iA0 = ((api.android.view.View) arg1).getMeasuredHeight();
                    return iA0;
            }
        }
    }

    /** getToolbarTitle(Landroid/view/View;)Ljava/lang/CharSequence; */
    public static Object getToolbarTitle(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.Toolbar ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.Toolbar.class);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) arg1).getTitle();
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.android.widget.Toolbar ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Toolbar.class);
                    arg1 = ((api.android.widget.Toolbar) arg1).getTitle();
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getViewOffsetHelper(Landroid/view/View;)Lcom/google/android/material/appbar/ViewOffsetHelper; */
    public static Object getViewOffsetHelper(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$id.view_offset_helper;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.ViewOffsetHelper.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.appbar.ViewOffsetHelper.$allocate();
                    ((api.com.google.android.material.appbar.ViewOffsetHelper) o0).$init(arg1);
                    i1 = api.com.google.android.material.R$id.view_offset_helper;
                    ((api.android.view.View) arg1).setTag(i1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** isTitleCollapseFadeMode()Z */
    public static int isTitleCollapseFadeMode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).titleCollapseMode;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isToolbar(Landroid/view/View;)Z */
    public static int isToolbar(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.Toolbar ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = (arg1 instanceof api.android.widget.Toolbar ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** isToolbarChild(Landroid/view/View;)Z */
    public static int isToolbarChild(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbarDirectChild;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    if (o0 != self) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    if (arg1 != o0) { block = 7; continue; }
                case 4:
                    i1 = i2;
                    block = 7; continue;
                case 5:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    if (arg1 != o0) { block = 7; continue; }
                case 6:
                    block = 4; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** updateCollapsedBounds(Z)V */
    public static void updateCollapsedBounds(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbarDirectChild;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                case 3:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).getMaxOffsetForPinChild(o0);
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView;
                    o2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).tmpRect;
                    api.com.google.android.material.internal.DescendantOffsetUtils.getDescendantRect(self, o1, o2);
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    i2 = (o1 instanceof api.androidx.appcompat.widget.Toolbar ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.Toolbar.class);
                    i2 = ((api.androidx.appcompat.widget.Toolbar) o1).getTitleMarginStart();
                    i3 = ((api.androidx.appcompat.widget.Toolbar) o1).getTitleMarginEnd();
                    i4 = ((api.androidx.appcompat.widget.Toolbar) o1).getTitleMarginTop();
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o1).getTitleMarginBottom();
                    block = 8; continue;
                case 5:
                    i2 = (o1 instanceof api.android.widget.Toolbar ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Toolbar.class);
                    i2 = ((api.android.widget.Toolbar) o1).getTitleMarginStart();
                    i3 = ((api.android.widget.Toolbar) o1).getTitleMarginEnd();
                    i4 = ((api.android.widget.Toolbar) o1).getTitleMarginTop();
                    i1 = ((api.android.widget.Toolbar) o1).getTitleMarginBottom();
                    block = 8; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                    i1 = i2;
                    i3 = i1;
                    i4 = i3;
                case 8:
                    o5 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    o6 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).tmpRect;
                    i7 = ((api.android.graphics.Rect) o6).left;
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    i8 = i3;
                    block = 11; continue;
                case 10:
                    i8 = i2;
                case 11:
                    i7 = i7 + i8;
                    i8 = ((api.android.graphics.Rect) o6).top;
                    i8 = i8 + i0;
                    i8 = i8 + i4;
                    i4 = ((api.android.graphics.Rect) o6).right;
                    if (arg1 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = i3;
                case 14:
                    i4 = i4 - i2;
                    arg1 = ((api.android.graphics.Rect) o6).bottom;
                    arg1 = arg1 + i0;
                    arg1 = arg1 - i1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o5).setCollapsedBounds(i7, i8, i4, arg1);
                    return;
            }
        }
    }

    /** updateContentDescriptionFromTitle()V */
    public static void updateContentDescriptionFromTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).getTitle();
        ((api.android.view.View) self).setContentDescription(o0);
        return;
    }

    /** updateContentScrimBounds(Landroid/graphics/drawable/Drawable;II)V */
    public static void updateContentScrimBounds(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateContentScrimBounds(arg1, o0, arg2, arg3);
        return;
    }

    /** updateContentScrimBounds(Landroid/graphics/drawable/Drawable;Landroid/view/View;II)V */
    public static void updateContentScrimBounds$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).isTitleCollapseFadeMode();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg4 = ((api.android.view.View) arg2).getBottom();
                case 4:
                    iA2 = 0;
                    arg2 = null;
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(iA2, iA2, arg3, arg4);
                    return;
            }
        }
    }

    /** updateDummyView()V */
    public static void updateDummyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.android.view.View) o0).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView;
                    ((api.android.view.ViewGroup) o0).removeView(o1);
                case 4:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.android.view.View.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.android.view.View) o0).$init(o1);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView = o0;
                case 8:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView;
                    i2 = -1;
                    ((api.android.view.ViewGroup) o0).addView(o1, i2, i2);
                case 10:
                    return;
            }
        }
    }

    /** updateTextBounds(IIIIZ)V */
    public static void updateTextBounds(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
                    if (i0 == 0) { block = 17; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView;
                    if (o0 == null) { block = 17; continue; }
                case 2:
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).dummyView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).drawCollapsingTitle = i0;
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    if (arg5 == 0) { block = 17; continue; }
                case 8:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (i0 != i2) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateCollapsedBounds(i1);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    i2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginEnd;
                    block = 13; continue;
                case 12:
                    i2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginStart;
                case 13:
                    o3 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).tmpRect;
                    i3 = ((api.android.graphics.Rect) o3).top;
                    i4 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginTop;
                    i3 = i3 + i4;
                    arg3 = arg3 - arg1;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginStart;
                    block = 16; continue;
                case 15:
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginEnd;
                case 16:
                    arg3 = arg3 - arg1;
                    arg4 = arg4 - arg2;
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginBottom;
                    arg4 = arg4 - arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setExpandedBounds(i2, i3, arg3, arg4);
                    oA1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA1).recalculate(arg5);
                case 17:
                    return;
            }
        }
    }

    /** updateTitleFromToolbarIfNeeded()V */
    public static void updateTitleFromToolbarIfNeeded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getText();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    o0 = api.com.google.android.material.appbar.CollapsingToolbarLayout.getToolbarTitle(o0);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setTitle(o0);
                case 4:
                    return;
            }
        }
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams ? 1 : 0);
        return iA1;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).ensureToolbar();
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    ((api.android.graphics.drawable.Drawable) o0).setAlpha(i1);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 4:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).drawCollapsingTitle;
                    if (i0 == 0) { block = 13; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    if (o0 == null) { block = 12; continue; }
                case 7:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (o0 == null) { block = 12; continue; }
                case 8:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    if (i0 <= 0) { block = 12; continue; }
                case 9:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).isTitleCollapseFadeMode();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getExpansionFraction());
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o1).getFadeModeThresholdFraction());
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 12; continue; }
                case 11:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    o1 = ((api.android.graphics.drawable.Drawable) o1).getBounds();
                    o2 = api.android.graphics.Region$Op.DIFFERENCE;
                    ((api.android.graphics.Canvas) arg1).clipRect(o1, o2);
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).draw(arg1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    block = 13; continue;
                case 12:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).draw(arg1);
                case 13:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    if (o0 == null) { block = 20; continue; }
                case 14:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    if (i0 <= 0) { block = 20; continue; }
                case 15:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).lastInsets;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getSystemWindowInsetTop();
                    block = 18; continue;
                case 17:
                    i0 = i1;
                case 18:
                    if (i0 <= 0) { block = 20; continue; }
                case 19:
                    o2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    i3 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).currentOffset;
                    i3 = -i3;
                    i4 = ((api.android.view.View) self).getWidth();
                    i5 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).currentOffset;
                    i0 = i0 - i5;
                    ((api.android.graphics.drawable.Drawable) o2).setBounds(i1, i3, i4, i0);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    ((api.android.graphics.drawable.Drawable) o0).setAlpha(i1);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 20:
                    return;
            }
        }
    }

    /** drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z */
    public static int drawChild(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).isToolbarChild(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    i3 = ((api.android.view.View) self).getWidth();
                    i4 = ((api.android.view.View) self).getHeight();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateContentScrimBounds(o0, arg2, i3, i4);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    i3 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    ((api.android.graphics.drawable.Drawable) o0).setAlpha(i3);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                    i0 = i1;
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$drawChild(arg1, arg2, arg3);
                    if (iA1 != 0) { block = 9; continue; }
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.android.view.View) self).getDrawableState();
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.android.graphics.drawable.Drawable) o1).isStateful();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    i3 = ((api.android.graphics.drawable.Drawable) o2).isStateful();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i2 = ((api.android.graphics.drawable.Drawable) o2).setState(o0);
                    i1 = i1 | i2;
                case 7:
                    o2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o2).setState(o0);
                    i1 = i1 | i0;
                case 9:
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    ((api.android.view.View) self).invalidate();
                case 11:
                    return;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroid/widget/FrameLayout$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Lcom/google/android/material/appbar/CollapsingToolbarLayout$LayoutParams; */
    public static Object generateDefaultLayoutParams$3(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.$allocate();
        i1 = -1;
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).generateLayoutParams$2(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/widget/FrameLayout$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/widget/FrameLayout$LayoutParams; */
    public static Object generateLayoutParams$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.$allocate();
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams) o0).$init(arg1);
        return o0;
    }

    /** getCollapsedTitleGravity()I */
    public static int getCollapsedTitleGravity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getCollapsedTextGravity();
        return i0;
    }

    /** getCollapsedTitleTextSize()F */
    public static float getCollapsedTitleTextSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getCollapsedTextSize());
        return Float.intBitsToFloat(i0);
    }

    /** getCollapsedTitleTypeface()Landroid/graphics/Typeface; */
    public static Object getCollapsedTitleTypeface(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getCollapsedTypeface();
        return o0;
    }

    /** getContentScrim()Landroid/graphics/drawable/Drawable; */
    public static Object getContentScrim(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
        return o0;
    }

    /** getExpandedTitleGravity()I */
    public static int getExpandedTitleGravity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getExpandedTextGravity();
        return i0;
    }

    /** getExpandedTitleMarginBottom()I */
    public static int getExpandedTitleMarginBottom(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginBottom;
        return i0;
    }

    /** getExpandedTitleMarginEnd()I */
    public static int getExpandedTitleMarginEnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginEnd;
        return i0;
    }

    /** getExpandedTitleMarginStart()I */
    public static int getExpandedTitleMarginStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginStart;
        return i0;
    }

    /** getExpandedTitleMarginTop()I */
    public static int getExpandedTitleMarginTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginTop;
        return i0;
    }

    /** getExpandedTitleTextSize()F */
    public static float getExpandedTitleTextSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getExpandedTextSize());
        return Float.intBitsToFloat(i0);
    }

    /** getExpandedTitleTypeface()Landroid/graphics/Typeface; */
    public static Object getExpandedTitleTypeface(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getExpandedTypeface();
        return o0;
    }

    /** getHyphenationFrequency()I */
    public static int getHyphenationFrequency(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getHyphenationFrequency();
        return i0;
    }

    /** getLineCount()I */
    public static int getLineCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getLineCount();
        return i0;
    }

    /** getLineSpacingAdd()F */
    public static float getLineSpacingAdd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getLineSpacingAdd());
        return Float.intBitsToFloat(i0);
    }

    /** getLineSpacingMultiplier()F */
    public static float getLineSpacingMultiplier(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getLineSpacingMultiplier());
        return Float.intBitsToFloat(i0);
    }

    /** getMaxLines()I */
    public static int getMaxLines(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getMaxLines();
        return i0;
    }

    /** getMaxOffsetForPinChild(Landroid/view/View;)I */
    public static int getMaxOffsetForPinChild(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        o0 = api.com.google.android.material.appbar.CollapsingToolbarLayout.getViewOffsetHelper(arg1);
        o1 = ((api.android.view.View) arg1).getLayoutParams();
        o1 = bridge.Runtime.cast(o1, api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.class);
        i2 = ((api.android.view.View) self).getHeight();
        i0 = ((api.com.google.android.material.appbar.ViewOffsetHelper) o0).getLayoutTop();
        i2 = i2 - i0;
        iA1 = ((api.android.view.View) arg1).getHeight();
        i2 = i2 - iA1;
        iA1 = ((api.android.widget.FrameLayout$LayoutParams) o1).bottomMargin;
        i2 = i2 - iA1;
        return i2;
    }

    /** getScrimAlpha()I */
    public static int getScrimAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
        return i0;
    }

    /** getScrimAnimationDuration()J */
    public static long getScrimAnimationDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimationDuration;
        return l0;
    }

    /** getScrimVisibleHeightTrigger()I */
    public static int getScrimVisibleHeightTrigger(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimVisibleHeightTrigger;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).topInsetApplied;
                    i0 = i0 + i1;
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).extraMultilineHeight;
                    i0 = i0 + i1;
                    return i0;
                case 2:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).lastInsets;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getSystemWindowInsetTop();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = api.androidx.core.view.ViewCompat.getMinimumHeight(self);
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    i1 = i1 * 2;
                    i1 = i1 + i0;
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = api.java.lang.Math.min(i1, i0);
                    return i0;
                case 7:
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = i0 / 3;
                    return i0;
            }
        }
    }

    /** getStatusBarScrim()Landroid/graphics/drawable/Drawable; */
    public static Object getStatusBarScrim(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getTitleCollapseMode()I */
    public static int getTitleCollapseMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).titleCollapseMode;
        return i0;
    }

    /** getTitlePositionInterpolator()Landroid/animation/TimeInterpolator; */
    public static Object getTitlePositionInterpolator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getPositionInterpolator();
        return o0;
    }

    /** getTitleTextEllipsize()Landroid/text/TextUtils$TruncateAt; */
    public static Object getTitleTextEllipsize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getTitleTextEllipsize();
        return o0;
    }

    /** isExtraMultilineHeightEnabled()Z */
    public static int isExtraMultilineHeightEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).extraMultilineHeightEnabled;
        return i0;
    }

    /** isForceApplySystemWindowInsetTop()Z */
    public static int isForceApplySystemWindowInsetTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).forceApplySystemWindowInsetTop;
        return i0;
    }

    /** isRtlTextDirectionHeuristicsEnabled()Z */
    public static int isRtlTextDirectionHeuristicsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).isRtlTextDirectionHeuristicsEnabled();
        return i0;
    }

    /** isTitleEnabled()Z */
    public static int isTitleEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.android.view.View) self).getParent();
                    i1 = (o0 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.AppBarLayout.class);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).disableLiftOnScrollIfNeeded(o0);
                    i1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o0);
                    api.androidx.core.view.ViewCompat.setFitsSystemWindows(self, i1);
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).onOffsetChangedListener;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener.$allocate();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) o1).$init(self);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).onOffsetChangedListener = o1;
                case 3:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).onOffsetChangedListener;
                    ((api.com.google.android.material.appbar.AppBarLayout) o0).addOnOffsetChangedListener$2(o1);
                    api.androidx.core.view.ViewCompat.requestApplyInsets(self);
                case 4:
                    return;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onConfigurationChanged(arg1);
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).maybeUpdateFontWeightAdjustment(arg1);
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).onOffsetChangedListener;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i2 = (o0 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.AppBarLayout.class);
                    ((api.com.google.android.material.appbar.AppBarLayout) o0).removeOnOffsetChangedListener$2(o1);
                case 3:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).lastInsets;
                    i0 = 0;
                    o0 = null;
                    if (oA1 == null) { block = 7; continue; }
                case 1:
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) oA1).getSystemWindowInsetTop();
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = i0;
                case 2:
                    if (i2 >= i1) { block = 7; continue; }
                case 3:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i4 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o3);
                    if (i4 != 0) { block = 6; continue; }
                case 4:
                    i4 = ((api.android.view.View) o3).getTop();
                    if (i4 >= arg1) { block = 6; continue; }
                case 5:
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(o3, arg1);
                case 6:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 7:
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = i0;
                case 8:
                    if (i1 >= arg1) { block = 10; continue; }
                case 9:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o2 = api.com.google.android.material.appbar.CollapsingToolbarLayout.getViewOffsetHelper(o2);
                    ((api.com.google.android.material.appbar.ViewOffsetHelper) o2).onViewLayout();
                    i1 = i1 + 1;
                    block = 8; continue;
                case 10:
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    i3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    i6 = arg5;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) o2).updateTextBounds(i3, i4, i5, i6, i7);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateTitleFromToolbarIfNeeded();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateScrimVisibility();
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                case 11:
                    if (i0 >= arg1) { block = 13; continue; }
                case 12:
                    oA2 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    oA2 = api.com.google.android.material.appbar.CollapsingToolbarLayout.getViewOffsetHelper(oA2);
                    ((api.com.google.android.material.appbar.ViewOffsetHelper) oA2).applyOffsets();
                    i0 = i0 + 1;
                    block = 11; continue;
                case 13:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).ensureToolbar();
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                    arg2 = api.android.view.View$MeasureSpec.getMode(arg2);
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).lastInsets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getSystemWindowInsetTop();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0x40000000;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).forceApplySystemWindowInsetTop;
                    if (arg2 == 0) { block = 7; continue; }
                case 5:
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).topInsetApplied = i0;
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    arg2 = arg2 + i0;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i1);
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                case 7:
                    arg2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).extraMultilineHeightEnabled;
                    if (arg2 == 0) { block = 11; continue; }
                case 8:
                    oA2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    arg2 = ((api.com.google.android.material.internal.CollapsingTextHelper) oA2).getMaxLines();
                    i0 = 1;
                    if (arg2 <= i0) { block = 11; continue; }
                case 9:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateTitleFromToolbarIfNeeded();
                    i5 = ((api.android.view.View) self).getMeasuredWidth();
                    i6 = ((api.android.view.View) self).getMeasuredHeight();
                    i7 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = self;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) o2).updateTextBounds(i3, i4, i5, i6, i7);
                    oA2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    arg2 = ((api.com.google.android.material.internal.CollapsingTextHelper) oA2).getExpandedLineCount();
                    if (arg2 <= i0) { block = 11; continue; }
                case 10:
                    o2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o2).getExpandedTextFullHeight());
                    i2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
                    arg2 = arg2 - i0;
                    i2 = i2 * arg2;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).extraMultilineHeight = i2;
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).extraMultilineHeight;
                    arg2 = arg2 + i0;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i1);
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                case 11:
                    oA1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    if (oA1 == null) { block = 17; continue; }
                case 12:
                    oA2 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbarDirectChild;
                    if (oA2 == null) { block = 16; continue; }
                case 13:
                    if (oA2 != self) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = api.com.google.android.material.appbar.CollapsingToolbarLayout.getHeightWithMargins(oA2);
                    ((api.android.view.View) self).setMinimumHeight(arg1);
                    block = 17; continue;
                case 16:
                    arg1 = api.com.google.android.material.appbar.CollapsingToolbarLayout.getHeightWithMargins(oA1);
                    ((api.android.view.View) self).setMinimumHeight(arg1);
                case 17:
                    return;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
                    oA3 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (oA3 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateContentScrimBounds(oA3, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** onWindowInsetChanged(Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object onWindowInsetChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).lastInsets;
                    i1 = api.androidx.core.util.ObjectsCompat.$equals(o1, o0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).lastInsets = o0;
                    ((api.android.view.View) self).requestLayout();
                case 5:
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).consumeSystemWindowInsets();
                    return arg1;
            }
        }
    }

    /** setCollapsedTitleGravity(I)V */
    public static void setCollapsedTitleGravity(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCollapsedTextGravity(arg1);
        return;
    }

    /** setCollapsedTitleTextAppearance(I)V */
    public static void setCollapsedTitleTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCollapsedTextAppearance(arg1);
        return;
    }

    /** setCollapsedTitleTextColor(I)V */
    public static void setCollapsedTitleTextColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setCollapsedTitleTextColor(oA1);
        return;
    }

    /** setCollapsedTitleTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setCollapsedTitleTextColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCollapsedTextColor(arg1);
        return;
    }

    /** setCollapsedTitleTextSize(F)V */
    public static void setCollapsedTitleTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCollapsedTextSize(Float.intBitsToFloat(bits1));
        return;
    }

    /** setCollapsedTitleTypeface(Landroid/graphics/Typeface;)V */
    public static void setCollapsedTitleTypeface(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCollapsedTypeface(arg1);
        return;
    }

    /** setContentScrim(Landroid/graphics/drawable/Drawable;)V */
    public static void setContentScrim(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (o0 == arg1) { block = 8; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                case 5:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim = o1;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.android.view.View) self).getWidth();
                    i0 = ((api.android.view.View) self).getHeight();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateContentScrimBounds(o1, iA1, i0);
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    ((api.android.graphics.drawable.Drawable) arg1).setAlpha(i0);
                case 7:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 8:
                    return;
            }
        }
    }

    /** setContentScrimColor(I)V */
    public static void setContentScrimColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
        ((api.android.graphics.drawable.ColorDrawable) o0).$init(arg1);
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setContentScrim(o0);
        return;
    }

    /** setContentScrimResource(I)V */
    public static void setContentScrimResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setContentScrim(oA1);
        return;
    }

    /** setExpandedTitleColor(I)V */
    public static void setExpandedTitleColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setExpandedTitleTextColor(oA1);
        return;
    }

    /** setExpandedTitleGravity(I)V */
    public static void setExpandedTitleGravity(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setExpandedTextGravity(arg1);
        return;
    }

    /** setExpandedTitleMargin(IIII)V */
    public static void setExpandedTitleMargin(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginStart = arg1;
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginTop = arg2;
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginEnd = arg3;
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginBottom = arg4;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setExpandedTitleMarginBottom(I)V */
    public static void setExpandedTitleMarginBottom(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginBottom = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setExpandedTitleMarginEnd(I)V */
    public static void setExpandedTitleMarginEnd(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginEnd = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setExpandedTitleMarginStart(I)V */
    public static void setExpandedTitleMarginStart(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginStart = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setExpandedTitleMarginTop(I)V */
    public static void setExpandedTitleMarginTop(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).expandedMarginTop = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setExpandedTitleTextAppearance(I)V */
    public static void setExpandedTitleTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setExpandedTextAppearance(arg1);
        return;
    }

    /** setExpandedTitleTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setExpandedTitleTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setExpandedTextColor(arg1);
        return;
    }

    /** setExpandedTitleTextSize(F)V */
    public static void setExpandedTitleTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setExpandedTextSize(Float.intBitsToFloat(bits1));
        return;
    }

    /** setExpandedTitleTypeface(Landroid/graphics/Typeface;)V */
    public static void setExpandedTitleTypeface(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setExpandedTypeface(arg1);
        return;
    }

    /** setExtraMultilineHeightEnabled(Z)V */
    public static void setExtraMultilineHeightEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).extraMultilineHeightEnabled = arg1;
        return;
    }

    /** setForceApplySystemWindowInsetTop(Z)V */
    public static void setForceApplySystemWindowInsetTop(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).forceApplySystemWindowInsetTop = arg1;
        return;
    }

    /** setHyphenationFrequency(I)V */
    public static void setHyphenationFrequency(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setHyphenationFrequency(arg1);
        return;
    }

    /** setLineSpacingAdd(F)V */
    public static void setLineSpacingAdd(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setLineSpacingAdd(Float.intBitsToFloat(bits1));
        return;
    }

    /** setLineSpacingMultiplier(F)V */
    public static void setLineSpacingMultiplier(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setLineSpacingMultiplier(Float.intBitsToFloat(bits1));
        return;
    }

    /** setMaxLines(I)V */
    public static void setMaxLines(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setMaxLines(arg1);
        return;
    }

    /** setRtlTextDirectionHeuristicsEnabled(Z)V */
    public static void setRtlTextDirectionHeuristicsEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setRtlTextDirectionHeuristicsEnabled(arg1);
        return;
    }

    /** setScrimAlpha(I)V */
    public static void setScrimAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    if (arg1 == i0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).toolbar;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(o0);
                case 4:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha = arg1;
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 5:
                    return;
            }
        }
    }

    /** setScrimAnimationDuration(J)V */
    public static void setScrimAnimationDuration(Object self, long arg1) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAnimationDuration = arg1;
        return;
    }

    /** setScrimVisibleHeightTrigger(I)V */
    public static void setScrimVisibleHeightTrigger(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimVisibleHeightTrigger;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimVisibleHeightTrigger = arg1;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateScrimVisibility();
                case 2:
                    return;
            }
        }
    }

    /** setScrimsShown(Z)V */
    public static void setScrimsShown(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(self);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setScrimsShown(arg1, i0);
                    return;
            }
        }
    }

    /** setScrimsShown(ZZ)V */
    public static void setScrimsShown$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimsAreShown;
                    if (i0 == arg1) { block = 9; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = 255;
                    if (arg2 == 0) { block = 5; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i1;
                case 4:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).animateScrim(i0);
                    block = 8; continue;
                case 5:
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setScrimAlpha(i0);
                case 8:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimsAreShown = arg1;
                case 9:
                    return;
            }
        }
    }

    /** setStaticLayoutBuilderConfigurer(Lcom/google/android/material/appbar/CollapsingToolbarLayout$StaticLayoutBuilderConfigurer;)V */
    public static void setStaticLayoutBuilderConfigurer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setStaticLayoutBuilderConfigurer(arg1);
        return;
    }

    /** setStatusBarScrim(Landroid/graphics/drawable/Drawable;)V */
    public static void setStatusBarScrim(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    if (o0 == arg1) { block = 13; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                case 5:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim = o1;
                    if (o1 == null) { block = 12; continue; }
                case 6:
                    iA1 = ((api.android.graphics.drawable.Drawable) o1).isStateful();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    o0 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                case 8:
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(arg1, i0);
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    i0 = ((api.android.view.View) self).getVisibility();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                    block = 11; continue;
                case 10:
                    i0 = i1;
                case 11:
                    ((api.android.graphics.drawable.Drawable) arg1).setVisible(i0, i1);
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).scrimAlpha;
                    ((api.android.graphics.drawable.Drawable) arg1).setAlpha(i0);
                case 12:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 13:
                    return;
            }
        }
    }

    /** setStatusBarScrimColor(I)V */
    public static void setStatusBarScrimColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
        ((api.android.graphics.drawable.ColorDrawable) o0).$init(arg1);
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setStatusBarScrim(o0);
        return;
    }

    /** setStatusBarScrimResource(I)V */
    public static void setStatusBarScrimResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setStatusBarScrim(oA1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setText(arg1);
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateContentDescriptionFromTitle();
        return;
    }

    /** setTitleCollapseMode(I)V */
    public static void setTitleCollapseMode(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).titleCollapseMode = arg1;
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).isTitleCollapseFadeMode();
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setFadeModeEnabled(arg1);
                    o0 = ((api.android.view.View) self).getParent();
                    i1 = (o0 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.AppBarLayout.class);
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).disableLiftOnScrollIfNeeded(o0);
                case 2:
                    if (arg1 == 0) { block = 5; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (oA1 != null) { block = 5; continue; }
                case 4:
                    oA1 = ((api.android.view.View) self).getResources();
                    i0 = api.com.google.android.material.R$dimen.design_appbar_elevation;
                    arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) oA1).getDimension(i0));
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).elevationOverlayProvider;
                    arg1 = ((api.com.google.android.material.elevation.ElevationOverlayProvider) o0).compositeOverlayWithThemeSurfaceColorIfNeeded(Float.intBitsToFloat(arg1));
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setContentScrimColor(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setTitleEllipsize(Landroid/text/TextUtils$TruncateAt;)V */
    public static void setTitleEllipsize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setTitleTextEllipsize(arg1);
        return;
    }

    /** setTitleEnabled(Z)V */
    public static void setTitleEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTitleEnabled = arg1;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateContentDescriptionFromTitle();
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).updateDummyView();
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setTitlePositionInterpolator(Landroid/animation/TimeInterpolator;)V */
    public static void setTitlePositionInterpolator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setPositionInterpolator(arg1);
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setVisibility(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = i0;
                case 3:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.android.graphics.drawable.Drawable) o1).isVisible();
                    if (i1 == arg1) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, i0);
                case 6:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (o1 == null) { block = 9; continue; }
                case 7:
                    i1 = ((api.android.graphics.drawable.Drawable) o1).isVisible();
                    if (i1 == arg1) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, i0);
                case 9:
                    return;
            }
        }
    }

    /** updateScrimVisibility()V */
    public static void updateScrimVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getHeight();
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).currentOffset;
                    i0 = i0 + i1;
                    i1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).getScrimVisibleHeightTrigger();
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).setScrimsShown(i0);
                case 6:
                    return;
            }
        }
    }

    /** verifyDrawable(Landroid/graphics/drawable/Drawable;)Z */
    public static int verifyDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$verifyDrawable(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).contentScrim;
                    if (arg1 == o0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) self).statusBarScrim;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }
}
