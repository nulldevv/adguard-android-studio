package lowered.com.google.android.material.appbar;

/** AppBarLayout.java (com.google.android.material.appbar.AppBarLayout) */
public final class AppBarLayout {
    public static final int DEF_STYLE_RES = 0;
    public static final int INVALID_SCROLL_RANGE = -1;
    public static final int PENDING_ACTION_ANIMATE_ENABLED = 4;
    public static final int PENDING_ACTION_COLLAPSED = 2;
    public static final int PENDING_ACTION_EXPANDED = 1;
    public static final int PENDING_ACTION_FORCE = 8;
    public static int PENDING_ACTION_NONE;
    public float appBarElevation;
    /** Lcom/google/android/material/appbar/AppBarLayout$Behavior; */
    public Object behavior;
    public int currentOffset;
    public int downPreScrollRange;
    public int downScrollRange;
    public boolean haveChildWithInterpolator;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object lastInsets;
    public boolean liftOnScroll;
    /** Landroid/content/res/ColorStateList; */
    public Object liftOnScrollColor;
    /** Landroid/animation/ValueAnimator; */
    public Object liftOnScrollColorAnimator;
    public long liftOnScrollColorDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object liftOnScrollColorInterpolator;
    /** Landroid/animation/ValueAnimator$AnimatorUpdateListener; */
    public Object liftOnScrollColorUpdateListener;
    /** Ljava/util/List; */
    public Object liftOnScrollListeners;
    /** Ljava/lang/ref/WeakReference; */
    public Object liftOnScrollTargetView;
    public int liftOnScrollTargetViewId;
    public boolean liftable;
    public boolean liftableOverride;
    public boolean lifted;
    /** Ljava/util/List; */
    public Object listeners;
    public int pendingAction;
    /** Landroid/graphics/drawable/Drawable; */
    public Object statusBarForeground;
    /** [I */
    public int[] tmpStatesArray;
    public int totalScrollRange;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Design_AppBarLayout;
        api.com.google.android.material.appbar.AppBarLayout.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.appbar.AppBarLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.appBarLayoutStyle;
        ((api.com.google.android.material.appbar.AppBarLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = api.com.google.android.material.appbar.AppBarLayout.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
                    ((api.android.widget.LinearLayout) self).$init(arg1, arg2, arg3);
                    iA1 = -1;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).totalScrollRange = iA1;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).downPreScrollRange = iA1;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).downScrollRange = iA1;
                    i6 = 0;
                    o6 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).pendingAction = i6;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollListeners = o0;
                    o7 = ((api.android.view.View) self).getContext();
                    i0 = 1;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).setOrientation(i0);
                    o0 = ((api.android.view.View) self).getOutlineProvider();
                    o1 = api.android.view.ViewOutlineProvider.BACKGROUND;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    api.com.google.android.material.appbar.ViewUtilsLollipop.setBoundsViewOutlineProvider(self);
                case 2:
                    api.com.google.android.material.appbar.ViewUtilsLollipop.setStateListAnimatorFromAttrs(self, arg2, arg3, i4);
                    o2 = api.com.google.android.material.R$styleable.AppBarLayout;
                    o5 = new int[i6];
                    o0 = o7;
                    o1 = arg2;
                    i3 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_android_background;
                    oA3 = ((api.android.content.res.TypedArray) arg2).getDrawable(arg3);
                    api.androidx.core.view.ViewCompat.setBackground(self, oA3);
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_liftOnScrollColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o7, arg2, arg3);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColor = oA3;
                    o0 = ((api.android.view.View) self).getBackground();
                    i0 = (o0 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.android.view.View) self).getBackground();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.ColorDrawable.class);
                    o1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).$init();
                    i0 = ((api.android.graphics.drawable.ColorDrawable) o0).getColor();
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setFillColor(o0);
                    if (oA3 == null) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).initializeLiftOnScrollWithColor(o1);
                    block = 6; continue;
                case 5:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).initializeLiftOnScrollWithElevation(o7, o1);
                case 6:
                    api.androidx.core.view.ViewCompat.setBackground(self, o1);
                case 7:
                    arg3 = api.com.google.android.material.R$attr.motionDurationMedium2;
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$integer.app_bar_elevation_anim_duration;
                    i0 = ((api.android.content.res.Resources) o0).getInteger(i1);
                    arg3 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o7, arg3, i0);
                    l0 = (long) arg3;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorDuration = l0;
                    arg3 = api.com.google.android.material.R$attr.motionEasingStandardInterpolator;
                    o0 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
                    oA3 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o7, arg3, o0);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorInterpolator = oA3;
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_expanded;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_expanded;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i6);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).setExpanded(arg3, i6, i6);
                case 9:
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_elevation;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 11; continue; }
                case 10:
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_elevation;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i6);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    api.com.google.android.material.appbar.ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(self, Float.intBitsToFloat(arg3));
                case 11:
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_android_keyboardNavigationCluster;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 13; continue; }
                case 12:
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_android_keyboardNavigationCluster;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i6);
                    ((api.android.view.View) self).setKeyboardNavigationCluster(arg3);
                case 13:
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_android_touchscreenBlocksFocus;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 15; continue; }
                case 14:
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_android_touchscreenBlocksFocus;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i6);
                    ((api.android.view.ViewGroup) self).setTouchscreenBlocksFocus(arg3);
                case 15:
                    oA3 = ((api.android.view.View) self).getResources();
                    i0 = api.com.google.android.material.R$dimen.design_appbar_elevation;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.Resources) oA3).getDimension(i0));
                    ((api.com.google.android.material.appbar.AppBarLayout) self).appBarElevation = Float.intBitsToFloat(arg3);
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_liftOnScroll;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i6);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScroll = arg3;
                    arg3 = api.com.google.android.material.R$styleable.AppBarLayout_liftOnScrollTargetViewId;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, iA1);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetViewId = iA1;
                    iA1 = api.com.google.android.material.R$styleable.AppBarLayout_statusBarForeground;
                    arg1 = ((api.android.content.res.TypedArray) arg2).getDrawable(iA1);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).setStatusBarForeground(arg1);
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    arg1 = api.com.google.android.material.appbar.AppBarLayout$1.$allocate();
                    ((api.com.google.android.material.appbar.AppBarLayout$1) arg1).$init(self);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(self, arg1);
                    return;
            }
        }
    }

    /** a(Lcom/google/android/material/appbar/AppBarLayout;Lcom/google/android/material/shape/MaterialShapeDrawable;Landroid/animation/ValueAnimator;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout) arg1).lambda$initializeLiftOnScrollWithElevation$1(arg2, arg3);
        return;
    }

    /** b(Lcom/google/android/material/appbar/AppBarLayout;Lcom/google/android/material/shape/MaterialShapeDrawable;Landroid/animation/ValueAnimator;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout) arg1).lambda$initializeLiftOnScrollWithColor$0(arg2, arg3);
        return;
    }

    /** clearLiftOnScrollTargetView()V */
    public static void clearLiftOnScrollTargetView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.ref.Reference) o0).clear();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetView = o0;
                    return;
            }
        }
    }

    /** findLiftOnScrollTargetView(Landroid/view/View;)Landroid/view/View; */
    public static Object findLiftOnScrollTargetView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 10; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetViewId;
                    i2 = -1;
                    if (i0 == i2) { block = 10; continue; }
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    block = 5; continue;
                case 4:
                    arg1 = o1;
                case 5:
                    if (arg1 != null) { block = 8; continue; }
                case 6:
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.android.view.View) self).getParent();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetViewId;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                case 8:
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetView = o0;
                case 10:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetView;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                case 12:
                    return o1;
            }
        }
    }

    /** hasCollapsibleChild()Z */
    public static int hasCollapsibleChild(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    o3 = ((api.android.view.View) o3).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i3 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o3).isCollapsible();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** initializeLiftOnScrollWithColor(Lcom/google/android/material/shape/MaterialShapeDrawable;)V */
    public static void initializeLiftOnScrollWithColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).lifted;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 255;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setAlpha(i0);
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColor;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setFillColor(o0);
                    o0 = api.com.google.android.material.appbar.b.$allocate();
                    ((api.com.google.android.material.appbar.b) o0).$init(self, arg1);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorUpdateListener = o0;
                    return;
            }
        }
    }

    /** initializeLiftOnScrollWithElevation(Landroid/content/Context;Lcom/google/android/material/shape/MaterialShapeDrawable;)V */
    public static void initializeLiftOnScrollWithElevation(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.shape.MaterialShapeDrawable) arg2).initializeElevationOverlay(arg1);
        arg1 = api.com.google.android.material.appbar.a.$allocate();
        ((api.com.google.android.material.appbar.a) arg1).$init(self, arg2);
        ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorUpdateListener = arg1;
        return;
    }

    /** invalidateScrollRanges()V */
    public static void invalidateScrollRanges(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).behavior;
                    i1 = -1;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout) self).totalScrollRange;
                    if (i2 == i1) { block = 5; continue; }
                case 2:
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout) self).pendingAction;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = api.androidx.customview.view.AbsSavedState.EMPTY_STATE;
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) o0).saveScrollState(o2, self);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).totalScrollRange = i1;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).downPreScrollRange = i1;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).downScrollRange = i1;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.google.android.material.appbar.AppBarLayout) self).behavior;
                    i2 = 0;
                    o2 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseBehavior) o1).restoreScrollState(o0, i2);
                case 8:
                    return;
            }
        }
    }

    /** lambda$initializeLiftOnScrollWithColor$0(Lcom/google/android/material/shape/MaterialShapeDrawable;Landroid/animation/ValueAnimator;)V */
    public static void lambda$initializeLiftOnScrollWithColor$0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.animation.ValueAnimator) arg2).getAnimatedValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setAlpha(iA2);
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.appbar.AppBarLayout$LiftOnScrollListener.class);
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).getFillColor();
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).getFillColor();
                    o2 = ((api.android.content.res.ColorStateList) o2).withAlpha(iA2);
                    i2 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
                    i3 = 0;
                    o3 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout$LiftOnScrollListener) o1).onUpdate(Float.intBitsToFloat(i3), i2);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** lambda$initializeLiftOnScrollWithElevation$1(Lcom/google/android/material/shape/MaterialShapeDrawable;Landroid/animation/ValueAnimator;)V */
    public static void lambda$initializeLiftOnScrollWithElevation$1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.animation.ValueAnimator) arg2).getAnimatedValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setElevation(Float.intBitsToFloat(iA2));
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    i1 = (o0 instanceof api.com.google.android.material.shape.MaterialShapeDrawable ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.shape.MaterialShapeDrawable.class);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(iA2));
                case 2:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.appbar.AppBarLayout$LiftOnScrollListener.class);
                    i2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).getResolvedTintColor();
                    ((api.com.google.android.material.appbar.AppBarLayout$LiftOnScrollListener) o1).onUpdate(Float.intBitsToFloat(iA2), i2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** setExpanded(ZZZ)V */
    public static void setExpanded(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 2;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = 4;
                    block = 6; continue;
                case 5:
                    arg2 = i0;
                case 6:
                    arg1 = arg1 | arg2;
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    i0 = 8;
                case 8:
                    arg1 = arg1 | i0;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).pendingAction = arg1;
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** setLiftableState(Z)Z */
    public static int setLiftableState(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftable;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftable = arg1;
                    ((api.android.view.View) self).refreshDrawableState();
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** shouldDrawStatusBarForeground()Z */
    public static int shouldDrawStatusBarForeground(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTopInset();
                    if (i0 <= 0) { block = 3; continue; }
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

    /** shouldOffsetFirstChild()Z */
    public static int shouldOffsetFirstChild(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i2 = ((api.android.view.View) o0).getVisibility();
                    i3 = 8;
                    if (i2 == i3) { block = 4; continue; }
                case 2:
                    i0 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** startLiftOnScrollColorAnimation(FF)V */
    public static void startLiftOnScrollColorAnimation(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 2:
                    i0 = 2;
                    o0 = new float[i0];
                    i1 = 0;
                    o1 = null;
                    ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
                    bits1 = 1;
                    ((float[]) o0)[bits1] = Float.intBitsToFloat(bits2);
                    oA1 = api.android.animation.ValueAnimator.ofFloat(o0);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorAnimator = oA1;
                    l0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorDuration;
                    ((api.android.animation.ValueAnimator) oA1).setDuration(l0);
                    oA1 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorAnimator;
                    oA2 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorInterpolator;
                    ((api.android.animation.ValueAnimator) oA1).setInterpolator(oA2);
                    oA1 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorUpdateListener;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    oA2 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorAnimator;
                    ((api.android.animation.ValueAnimator) oA2).addUpdateListener(oA1);
                case 4:
                    oA1 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColorAnimator;
                    ((api.android.animation.ValueAnimator) oA1).start();
                    return;
            }
        }
    }

    /** updateWillNotDraw()V */
    public static void updateWillNotDraw(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).shouldDrawStatusBarForeground();
        i0 = i0 ^ 1;
        ((api.android.view.View) self).setWillNotDraw(i0);
        return;
    }

    /** addLiftOnScrollListener(Lcom/google/android/material/appbar/AppBarLayout$LiftOnScrollListener;)V */
    public static void addLiftOnScrollListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollListeners;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$BaseOnOffsetChangedListener;)V */
    public static void addOnOffsetChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).listeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.appbar.AppBarLayout) self).listeners = o0;
                case 2:
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).listeners;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).listeners;
                    ((api.java.util.List) o0).add(arg1);
                case 5:
                    return;
            }
        }
    }

    /** addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V */
    public static void addOnOffsetChangedListener$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout) self).addOnOffsetChangedListener$2(arg1);
        return;
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.com.google.android.material.appbar.AppBarLayout$LayoutParams ? 1 : 0);
        return iA1;
    }

    /** clearLiftOnScrollListener()V */
    public static void clearLiftOnScrollListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollListeners;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).shouldDrawStatusBarForeground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout) self).currentOffset;
                    i1 = -i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                case 2:
                    return;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.android.view.View) self).getDrawableState();
                    o1 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    i2 = ((api.android.graphics.drawable.Drawable) o1).isStateful();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).invalidateDrawable(o1);
                case 4:
                    return;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroid/widget/LinearLayout$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Lcom/google/android/material/appbar/AppBarLayout$LayoutParams; */
    public static Object generateDefaultLayoutParams$3(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.google.android.material.appbar.AppBarLayout$LayoutParams.$allocate();
        i1 = -1;
        i2 = -2;
        ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).$init(i1, i2);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).generateLayoutParams$2(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/widget/LinearLayout$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/widget/LinearLayout$LayoutParams; */
    public static Object generateLayoutParams$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).generateLayoutParams$2(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Lcom/google/android/material/appbar/AppBarLayout$LayoutParams; */
    public static Object generateLayoutParams$5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.appbar.AppBarLayout$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Lcom/google/android/material/appbar/AppBarLayout$LayoutParams; */
    public static Object generateLayoutParams$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.widget.LinearLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.appbar.AppBarLayout$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.LinearLayout$LayoutParams.class);
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).$init(arg1);
                    return o0;
                case 2:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.appbar.AppBarLayout$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).$init$2(arg1);
                    return o0;
                case 4:
                    o0 = api.com.google.android.material.appbar.AppBarLayout$LayoutParams.$allocate();
                    ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o0).$init$3(arg1);
                    return o0;
            }
        }
    }

    /** getBehavior()Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.appbar.AppBarLayout$Behavior.$allocate();
        ((api.com.google.android.material.appbar.AppBarLayout$Behavior) o0).$init();
        ((api.com.google.android.material.appbar.AppBarLayout) self).behavior = o0;
        return o0;
    }

    /** getDownNestedPreScrollRange()I */
    public static int getDownNestedPreScrollRange(Object self) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).downPreScrollRange;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i0 < 0) { block = 20; continue; }
                case 4:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i4 = ((api.android.view.View) o3).getVisibility();
                    i5 = 8;
                    if (i4 != i5) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    o4 = ((api.android.view.View) o3).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i5 = ((api.android.view.View) o3).getMeasuredHeight();
                    i6 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o4).scrollFlags;
                    i7 = i6 & 5;
                    i8 = 5;
                    if (i7 != i8) { block = 17; continue; }
                case 7:
                    i7 = ((api.android.widget.LinearLayout$LayoutParams) o4).topMargin;
                    i4 = ((api.android.widget.LinearLayout$LayoutParams) o4).bottomMargin;
                    i7 = i7 + i4;
                    i4 = i6 & 8;
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    i4 = api.androidx.core.view.ViewCompat.getMinimumHeight(o3);
                case 9:
                    i7 = i7 + i4;
                    block = 13; continue;
                case 10:
                    i4 = i6 & 2;
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    i4 = api.androidx.core.view.ViewCompat.getMinimumHeight(o3);
                    i4 = i5 - i4;
                    block = 9; continue;
                case 12:
                    i7 = i7 + i5;
                case 13:
                    if (i0 != 0) { block = 16; continue; }
                case 14:
                    i3 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o3);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    i3 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTopInset();
                    i5 = i5 - i3;
                    i7 = api.java.lang.Math.min(i7, i5);
                case 16:
                    i2 = i2 + i7;
                    block = 19; continue;
                case 17:
                    if (i2 <= 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 20:
                    i0 = api.java.lang.Math.max(i1, i2);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).downPreScrollRange = i0;
                    return i0;
            }
        }
    }

    /** getDownNestedScrollRange()I */
    public static int getDownNestedScrollRange(Object self) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).downScrollRange;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 3:
                    if (i2 >= i0) { block = 10; continue; }
                case 4:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i5 = ((api.android.view.View) o4).getVisibility();
                    i6 = 8;
                    if (i5 != i6) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i6 = ((api.android.view.View) o4).getMeasuredHeight();
                    i7 = ((api.android.widget.LinearLayout$LayoutParams) o5).topMargin;
                    i8 = ((api.android.widget.LinearLayout$LayoutParams) o5).bottomMargin;
                    i7 = i7 + i8;
                    i6 = i6 + i7;
                    i5 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o5).scrollFlags;
                    i7 = i5 & 1;
                    if (i7 == 0) { block = 10; continue; }
                case 7:
                    i3 = i3 + i6;
                    i5 = i5 & 2;
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    i0 = api.androidx.core.view.ViewCompat.getMinimumHeight(o4);
                    i3 = i3 - i0;
                    block = 10; continue;
                case 9:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 10:
                    i0 = api.java.lang.Math.max(i1, i3);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).downScrollRange = i0;
                    return i0;
            }
        }
    }

    /** getLiftOnScrollTargetViewId()I */
    public static int getLiftOnScrollTargetViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetViewId;
        return i0;
    }

    /** getMinimumHeightForVisibleOverlappingContent()I */
    public static int getMinimumHeightForVisibleOverlappingContent(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTopInset();
                    i1 = api.androidx.core.view.ViewCompat.getMinimumHeight(self);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = i1 * 2;
                    i1 = i1 + i0;
                    return i1;
                case 2:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = 1;
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    i1 = i1 - i2;
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i1 = api.androidx.core.view.ViewCompat.getMinimumHeight(o1);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = i0 / 3;
                    return i0;
            }
        }
    }

    /** getPendingAction()I */
    public static int getPendingAction(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).pendingAction;
        return i0;
    }

    /** getStatusBarForeground()Landroid/graphics/drawable/Drawable; */
    public static Object getStatusBarForeground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
        return o0;
    }

    /** getTargetElevation()F */
    public static float getTargetElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return Float.intBitsToFloat(i0);
    }

    /** getTopInset()I */
    public static int getTopInset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).lastInsets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getSystemWindowInsetTop();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getTotalScrollRange()I */
    public static int getTotalScrollRange(Object self) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).totalScrollRange;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 3:
                    if (i2 >= i0) { block = 13; continue; }
                case 4:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i5 = ((api.android.view.View) o4).getVisibility();
                    i6 = 8;
                    if (i5 != i6) { block = 6; continue; }
                case 5:
                    block = 12; continue;
                case 6:
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    i6 = ((api.android.view.View) o4).getMeasuredHeight();
                    i7 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) o5).scrollFlags;
                    i8 = i7 & 1;
                    if (i8 == 0) { block = 13; continue; }
                case 7:
                    i8 = ((api.android.widget.LinearLayout$LayoutParams) o5).topMargin;
                    i6 = i6 + i8;
                    i5 = ((api.android.widget.LinearLayout$LayoutParams) o5).bottomMargin;
                    i6 = i6 + i5;
                    i3 = i3 + i6;
                    if (i2 != 0) { block = 10; continue; }
                case 8:
                    i5 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o4);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    i5 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTopInset();
                    i3 = i3 - i5;
                case 10:
                    i5 = i7 & 2;
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    i0 = api.androidx.core.view.ViewCompat.getMinimumHeight(o4);
                    i3 = i3 - i0;
                    block = 13; continue;
                case 12:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 13:
                    i0 = api.java.lang.Math.max(i1, i3);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).totalScrollRange = i0;
                    return i0;
            }
        }
    }

    /** getUpNestedPreScrollRange()I */
    public static int getUpNestedPreScrollRange(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTotalScrollRange();
        return i0;
    }

    /** hasChildWithInterpolator()Z */
    public static int hasChildWithInterpolator(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).haveChildWithInterpolator;
        return i0;
    }

    /** hasScrollableChildren()Z */
    public static int hasScrollableChildren(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTotalScrollRange();
                    if (i0 == 0) { block = 2; continue; }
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

    /** isLiftOnScroll()Z */
    public static int isLiftOnScroll(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScroll;
        return i0;
    }

    /** isLifted()Z */
    public static int isLifted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).lifted;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self);
        return;
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).tmpStatesArray;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    o0 = new int[i0];
                    ((api.com.google.android.material.appbar.AppBarLayout) self).tmpStatesArray = o0;
                case 2:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).tmpStatesArray;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    arg1 = arg1 + i1;
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftable;
                    i2 = api.com.google.android.material.R$attr.state_liftable;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = -i2;
                case 5:
                    i3 = 0;
                    o3 = null;
                    ((int[]) o0)[i3] = i2;
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    i2 = ((api.com.google.android.material.appbar.AppBarLayout) self).lifted;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i2 = api.com.google.android.material.R$attr.state_lifted;
                    block = 9; continue;
                case 8:
                    i2 = api.com.google.android.material.R$attr.state_lifted;
                    i2 = -i2;
                case 9:
                    i3 = 1;
                    ((int[]) o0)[i3] = i2;
                    i2 = api.com.google.android.material.R$attr.state_collapsible;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i2 = -i2;
                case 12:
                    i3 = 2;
                    ((int[]) o0)[i3] = i2;
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    i1 = ((api.com.google.android.material.appbar.AppBarLayout) self).lifted;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    i1 = api.com.google.android.material.R$attr.state_collapsed;
                    block = 16; continue;
                case 15:
                    i1 = api.com.google.android.material.R$attr.state_collapsed;
                    i1 = -i1;
                case 16:
                    i2 = 3;
                    ((int[]) o0)[i2] = i1;
                    oA1 = api.android.view.View.mergeDrawableStates(oA1, o0);
                    return oA1;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        ((api.com.google.android.material.appbar.AppBarLayout) self).clearLiftOnScrollTargetView();
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA3 = null, oA4 = null, oA5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    arg1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    arg2 = 1;
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).shouldOffsetFirstChild();
                    if (arg1 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTopInset();
                    arg3 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg3 = arg3 - arg2;
                case 3:
                    if (arg3 < 0) { block = 5; continue; }
                case 4:
                    oA4 = ((api.android.view.ViewGroup) self).getChildAt(arg3);
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(oA4, arg1);
                    arg3 = arg3 + -1;
                    block = 3; continue;
                case 5:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).invalidateScrollRanges();
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).haveChildWithInterpolator = arg1;
                    arg3 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg4 = arg1;
                case 6:
                    if (arg4 >= arg3) { block = 10; continue; }
                case 7:
                    oA5 = ((api.android.view.ViewGroup) self).getChildAt(arg4);
                    oA5 = ((api.android.view.View) oA5).getLayoutParams();
                    oA5 = bridge.Runtime.cast(oA5, api.com.google.android.material.appbar.AppBarLayout$LayoutParams.class);
                    oA5 = ((api.com.google.android.material.appbar.AppBarLayout$LayoutParams) oA5).getScrollInterpolator();
                    if (oA5 == null) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).haveChildWithInterpolator = arg2;
                    block = 10; continue;
                case 9:
                    arg4 = arg4 + 1;
                    block = 6; continue;
                case 10:
                    oA3 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    if (oA3 == null) { block = 12; continue; }
                case 11:
                    arg4 = ((api.android.view.View) self).getWidth();
                    arg5 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTopInset();
                    ((api.android.graphics.drawable.Drawable) oA3).setBounds(arg1, arg1, arg4, arg5);
                case 12:
                    arg3 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftableOverride;
                    if (arg3 != 0) { block = 18; continue; }
                case 13:
                    arg3 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScroll;
                    if (arg3 != 0) { block = 17; continue; }
                case 14:
                    arg3 = ((api.com.google.android.material.appbar.AppBarLayout) self).hasCollapsibleChild();
                    if (arg3 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg2 = arg1;
                case 17:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).setLiftableState(arg2);
                case 18:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                    arg1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i0 = 0x40000000;
                    if (arg1 == i0) { block = 9; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).shouldOffsetFirstChild();
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    i0 = ((api.android.view.View) self).getMeasuredHeight();
                    i1 = -2147483648;
                    if (arg1 == i1) { block = 7; continue; }
                case 4:
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTopInset();
                    i0 = i0 + arg1;
                    block = 8; continue;
                case 7:
                    arg1 = ((api.android.view.View) self).getMeasuredHeight();
                    i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).getTopInset();
                    arg1 = arg1 + i0;
                    i0 = 0;
                    o0 = null;
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i0 = api.androidx.core.math.MathUtils.clamp(arg1, i0, arg2);
                case 8:
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    ((api.android.view.View) self).setMeasuredDimension(arg1, i0);
                case 9:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).invalidateScrollRanges();
                    return;
            }
        }
    }

    /** onOffsetChanged(I)V */
    public static void onOffsetChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).currentOffset = arg1;
                    i0 = ((api.android.view.View) self).willNotDraw();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 2:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).listeners;
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 8; continue; }
                case 5:
                    o2 = ((api.com.google.android.material.appbar.AppBarLayout) self).listeners;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.appbar.AppBarLayout$BaseOnOffsetChangedListener.class);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.appbar.AppBarLayout$BaseOnOffsetChangedListener) o2).onOffsetChanged(self, arg1);
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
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
                    o1 = ((api.com.google.android.material.appbar.AppBarLayout) self).lastInsets;
                    i1 = api.androidx.core.util.ObjectsCompat.$equals(o1, o0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).lastInsets = o0;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).updateWillNotDraw();
                    ((api.android.view.View) self).requestLayout();
                case 5:
                    return arg1;
            }
        }
    }

    /** removeLiftOnScrollListener(Lcom/google/android/material/appbar/AppBarLayout$LiftOnScrollListener;)Z */
    public static int removeLiftOnScrollListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollListeners;
        iA1 = ((api.java.util.List) o0).remove(arg1);
        return iA1;
    }

    /** removeOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$BaseOnOffsetChangedListener;)V */
    public static void removeOnOffsetChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).listeners;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.java.util.List) o0).remove(arg1);
                case 3:
                    return;
            }
        }
    }

    /** removeOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V */
    public static void removeOnOffsetChangedListener$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout) self).removeOnOffsetChangedListener(arg1);
        return;
    }

    /** resetPendingAction()V */
    public static void resetPendingAction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.appbar.AppBarLayout) self).pendingAction = i0;
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        api.com.google.android.material.shape.MaterialShapeUtils.setElevation(self, Float.intBitsToFloat(bits1));
        return;
    }

    /** setExpanded(Z)V */
    public static void setExpanded$2(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.core.view.ViewCompat.isLaidOut(self);
        ((api.com.google.android.material.appbar.AppBarLayout) self).setExpanded(arg1, i0);
        return;
    }

    /** setExpanded(ZZ)V */
    public static void setExpanded$3(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) self).setExpanded(arg1, arg2, i0);
        return;
    }

    /** setLiftOnScroll(Z)V */
    public static void setLiftOnScroll(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScroll = arg1;
        return;
    }

    /** setLiftOnScrollTargetView(Landroid/view/View;)V */
    public static void setLiftOnScrollTargetView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetViewId = i0;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).clearLiftOnScrollTargetView();
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetView = o0;
                case 3:
                    return;
            }
        }
    }

    /** setLiftOnScrollTargetViewId(I)V */
    public static void setLiftOnScrollTargetViewId(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollTargetViewId = arg1;
        ((api.com.google.android.material.appbar.AppBarLayout) self).clearLiftOnScrollTargetView();
        return;
    }

    /** setLiftable(Z)Z */
    public static int setLiftable(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) self).liftableOverride = i0;
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).setLiftableState(arg1);
        return arg1;
    }

    /** setLiftableOverrideEnabled(Z)V */
    public static void setLiftableOverrideEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.AppBarLayout) self).liftableOverride = arg1;
        return;
    }

    /** setLifted(Z)Z */
    public static int setLifted(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).setLiftedState(arg1, i0);
        return arg1;
    }

    /** setLiftedState(Z)Z */
    public static int setLiftedState(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftableOverride;
        i0 = i0 ^ 1;
        arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).setLiftedState(arg1, i0);
        return arg1;
    }

    /** setLiftedState(ZZ)Z */
    public static int setLiftedState$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 18; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.appbar.AppBarLayout) self).lifted;
                    if (arg2 == arg1) { block = 18; continue; }
                case 2:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).lifted = arg1;
                    ((api.android.view.View) self).refreshDrawableState();
                    arg2 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScroll;
                    if (arg2 == 0) { block = 17; continue; }
                case 3:
                    oA2 = ((api.android.view.View) self).getBackground();
                    arg2 = (oA2 instanceof api.com.google.android.material.shape.MaterialShapeDrawable ? 1 : 0);
                    if (arg2 == 0) { block = 17; continue; }
                case 4:
                    oA2 = ((api.com.google.android.material.appbar.AppBarLayout) self).liftOnScrollColor;
                    i0 = 0;
                    o0 = null;
                    if (oA2 == null) { block = 11; continue; }
                case 5:
                    arg2 = 0x437f0000;
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    i1 = i0;
                    block = 8; continue;
                case 7:
                    i1 = arg2;
                case 8:
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    i0 = arg2;
                case 10:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).startLiftOnScrollColorAnimation(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    block = 17; continue;
                case 11:
                    if (arg1 == 0) { block = 13; continue; }
                case 12:
                    arg2 = i0;
                    block = 14; continue;
                case 13:
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.appbar.AppBarLayout) self).appBarElevation);
                case 14:
                    if (arg1 == 0) { block = 16; continue; }
                case 15:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.appbar.AppBarLayout) self).appBarElevation);
                case 16:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).startLiftOnScrollColorAnimation(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i0));
                case 17:
                    arg1 = 1;
                    return arg1;
                case 18:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.LinearLayout) self).$parent$setOrientation(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "AppBarLayout is always vertical and does not support horizontal orientation";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setStatusBarForeground(Landroid/graphics/drawable/Drawable;)V */
    public static void setStatusBarForeground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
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
                    ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground = o1;
                    if (o1 == null) { block = 12; continue; }
                case 6:
                    iA1 = ((api.android.graphics.drawable.Drawable) o1).isStateful();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    o0 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                case 8:
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(arg1, i0);
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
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
                    arg1 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                case 12:
                    ((api.com.google.android.material.appbar.AppBarLayout) self).updateWillNotDraw();
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 13:
                    return;
            }
        }
    }

    /** setStatusBarForegroundColor(I)V */
    public static void setStatusBarForegroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
        ((api.android.graphics.drawable.ColorDrawable) o0).$init(arg1);
        ((api.com.google.android.material.appbar.AppBarLayout) self).setStatusBarForeground(o0);
        return;
    }

    /** setStatusBarForegroundResource(I)V */
    public static void setStatusBarForegroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.com.google.android.material.appbar.AppBarLayout) self).setStatusBarForeground(oA1);
        return;
    }

    /** setTargetElevation(F)V */
    public static void setTargetElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        api.com.google.android.material.appbar.ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(self, Float.intBitsToFloat(bits1));
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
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
                    o1 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, i0);
                case 5:
                    return;
            }
        }
    }

    /** shouldLift(Landroid/view/View;)Z */
    public static int shouldLift(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).findLiftOnScrollTargetView(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    i0 = -1;
                    i0 = ((api.android.view.View) arg1).canScrollVertically(i0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.android.view.View) arg1).getScrollY();
                    if (iA1 <= 0) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return iA1;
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
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.appbar.AppBarLayout) self).statusBarForeground;
                    if (arg1 != o0) { block = 3; continue; }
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
}
