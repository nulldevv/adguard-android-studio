package lowered.com.google.android.material.snackbar;

/** BaseTransientBottomBar.java (com.google.android.material.snackbar.BaseTransientBottomBar) */
public final class BaseTransientBottomBar {
    public static final int ANIMATION_MODE_FADE = 1;
    public static final int ANIMATION_MODE_SLIDE = 0;
    public static final float ANIMATION_SCALE_FROM_VALUE = 0x1.99999a0000000p-1f;
    public static final int DEFAULT_ANIMATION_FADE_DURATION = 180;
    /** Landroid/animation/TimeInterpolator; */
    public static Object DEFAULT_ANIMATION_FADE_INTERPOLATOR;
    public static final int DEFAULT_ANIMATION_FADE_IN_DURATION = 150;
    public static final int DEFAULT_ANIMATION_FADE_OUT_DURATION = 75;
    /** Landroid/animation/TimeInterpolator; */
    public static Object DEFAULT_ANIMATION_SCALE_INTERPOLATOR;
    /** Landroid/animation/TimeInterpolator; */
    public static Object DEFAULT_ANIMATION_SLIDE_INTERPOLATOR;
    public static final int DEFAULT_SLIDE_ANIMATION_DURATION = 250;
    public static final int LENGTH_INDEFINITE = -2;
    public static final int LENGTH_LONG = 0;
    public static final int LENGTH_SHORT = -1;
    public static final int MSG_DISMISS = 1;
    public static int MSG_SHOW;
    /** [I */
    public static int[] SNACKBAR_STYLE_ATTR;
    public static String TAG;
    public static boolean USE_OFFSET_API;
    /** Landroid/os/Handler; */
    public static Object handler;
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object accessibilityManager;
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar$Anchor; */
    public Object anchor;
    public boolean anchorViewLayoutListenerEnabled;
    public int animationFadeInDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object animationFadeInterpolator;
    public int animationFadeOutDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object animationScaleInterpolator;
    public int animationSlideDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object animationSlideInterpolator;
    public int appliedBottomMarginGestureInset;
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior; */
    public Object behavior;
    /** Ljava/lang/Runnable; */
    public Object bottomMarginGestureInsetRunnable;
    /** Ljava/util/List; */
    public Object callbacks;
    /** Lcom/google/android/material/snackbar/ContentViewCallback; */
    public Object contentViewCallback;
    /** Landroid/content/Context; */
    public Object context;
    public int duration;
    public int extraBottomMarginAnchorView;
    public int extraBottomMarginGestureInset;
    public int extraBottomMarginWindowInset;
    public int extraLeftMarginWindowInset;
    public int extraRightMarginWindowInset;
    public boolean gestureInsetBottomIgnored;
    /** Lcom/google/android/material/snackbar/SnackbarManager$Callback; */
    public Object managerCallback;
    public boolean pendingShowingView;
    /** Landroid/view/ViewGroup; */
    public Object targetParent;
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar$SnackbarBaseLayout; */
    public Object view;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        api.com.google.android.material.snackbar.BaseTransientBottomBar.DEFAULT_ANIMATION_SLIDE_INTERPOLATOR = o0;
        o0 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        api.com.google.android.material.snackbar.BaseTransientBottomBar.DEFAULT_ANIMATION_FADE_INTERPOLATOR = o0;
        o0 = api.com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
        api.com.google.android.material.snackbar.BaseTransientBottomBar.DEFAULT_ANIMATION_SCALE_INTERPOLATOR = o0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.snackbar.BaseTransientBottomBar.USE_OFFSET_API = i0;
        i0 = api.com.google.android.material.R$attr.snackbarStyle;
        o0 = new int[] {i0};
        api.com.google.android.material.snackbar.BaseTransientBottomBar.SNACKBAR_STYLE_ATTR = o0;
        o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.class;
        o0 = ((api.java.lang.Class) o0).getSimpleName();
        api.com.google.android.material.snackbar.BaseTransientBottomBar.TAG = o0;
        o0 = api.android.os.Handler.$allocate();
        o1 = api.android.os.Looper.getMainLooper();
        o2 = api.com.google.android.material.snackbar.BaseTransientBottomBar$1.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$1) o2).$init();
        ((api.android.os.Handler) o0).$init(o1, o2);
        api.com.google.android.material.snackbar.BaseTransientBottomBar.handler = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;Lcom/google/android/material/snackbar/ContentViewCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).anchorViewLayoutListenerEnabled = i0;
                    o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$2.$allocate();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$2) o1).$init(self);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).bottomMarginGestureInsetRunnable = o1;
                    o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$5.$allocate();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$5) o1).$init(self);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).managerCallback = o1;
                    if (arg2 == null) { block = 8; continue; }
                case 1:
                    if (arg3 == null) { block = 7; continue; }
                case 2:
                    if (arg4 == null) { block = 6; continue; }
                case 3:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).targetParent = arg2;
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).contentViewCallback = arg4;
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).context = arg1;
                    api.com.google.android.material.internal.ThemeEnforcement.checkAppCompatTheme(arg1);
                    arg4 = api.android.view.LayoutInflater.from(arg1);
                    i1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getSnackbarBaseLayoutResId();
                    arg2 = ((api.android.view.LayoutInflater) arg4).inflate(i1, arg2, i0);
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.class);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view = arg2;
                    api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.access$500(arg2, self);
                    iA4 = (arg3 instanceof api.com.google.android.material.snackbar.SnackbarContentLayout ? 1 : 0);
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    arg4 = arg3;
                    arg4 = bridge.Runtime.cast(arg4, api.com.google.android.material.snackbar.SnackbarContentLayout.class);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) arg2).getActionTextColorAlpha());
                    ((api.com.google.android.material.snackbar.SnackbarContentLayout) arg4).updateActionTextColorAlphaIfNeeded(Float.intBitsToFloat(i0));
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) arg2).getMaxInlineActionWidth();
                    ((api.com.google.android.material.snackbar.SnackbarContentLayout) arg4).setMaxInlineActionWidth(i0);
                case 5:
                    ((api.android.view.ViewGroup) arg2).addView(arg3);
                    iA3 = 1;
                    api.androidx.core.view.ViewCompat.setAccessibilityLiveRegion(arg2, iA3);
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg2, iA3);
                    api.androidx.core.view.ViewCompat.setFitsSystemWindows(arg2, iA3);
                    arg3 = api.com.google.android.material.snackbar.BaseTransientBottomBar$3.$allocate();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$3) arg3).$init(self);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(arg2, arg3);
                    arg3 = api.com.google.android.material.snackbar.BaseTransientBottomBar$4.$allocate();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$4) arg3).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg2, arg3);
                    arg2 = "accessibility";
                    arg2 = ((api.android.content.Context) arg1).getSystemService(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.accessibility.AccessibilityManager.class);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).accessibilityManager = arg2;
                    iA2 = api.com.google.android.material.R$attr.motionDurationLong2;
                    iA3 = 250;
                    iA2 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(arg1, iA2, iA3);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationSlideDuration = iA2;
                    iA2 = api.com.google.android.material.R$attr.motionDurationLong2;
                    iA3 = 150;
                    iA2 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(arg1, iA2, iA3);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationFadeInDuration = iA2;
                    iA2 = api.com.google.android.material.R$attr.motionDurationMedium1;
                    iA3 = 75;
                    iA2 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(arg1, iA2, iA3);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationFadeOutDuration = iA2;
                    iA2 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
                    arg3 = api.com.google.android.material.snackbar.BaseTransientBottomBar.DEFAULT_ANIMATION_FADE_INTERPOLATOR;
                    arg2 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(arg1, iA2, arg3);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationFadeInterpolator = arg2;
                    iA2 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
                    arg3 = api.com.google.android.material.snackbar.BaseTransientBottomBar.DEFAULT_ANIMATION_SCALE_INTERPOLATOR;
                    arg2 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(arg1, iA2, arg3);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationScaleInterpolator = arg2;
                    iA2 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
                    arg3 = api.com.google.android.material.snackbar.BaseTransientBottomBar.DEFAULT_ANIMATION_SLIDE_INTERPOLATOR;
                    arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(arg1, iA2, arg3);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationSlideInterpolator = arg1;
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Transient bottom bar must have non-null callback";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Transient bottom bar must have non-null content";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Transient bottom bar must have non-null parent";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(Landroid/view/ViewGroup;Landroid/view/View;Lcom/google/android/material/snackbar/ContentViewCallback;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) arg1).getContext();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).$init(o0, arg1, arg2, arg3);
        return;
    }

    /** access$000(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)Landroid/content/Context; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).context;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).getViewAbsoluteBottom();
        return iA0;
    }

    /** access$1200(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void access$1200(Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).startFadeInAnimation();
        return;
    }

    /** access$1300(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void access$1300(Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).startSlideInAnimation();
        return;
    }

    /** access$1400(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)I */
    public static int access$1400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).animationSlideDuration;
        return iA0;
    }

    /** access$1500(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)I */
    public static int access$1500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).animationFadeInDuration;
        return iA0;
    }

    /** access$1600(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)Lcom/google/android/material/snackbar/ContentViewCallback; */
    public static Object access$1600(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).contentViewCallback;
        return arg1;
    }

    /** access$1700()Z */
    public static int access$1700() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.USE_OFFSET_API;
        return i0;
    }

    /** access$1800(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)I */
    public static int access$1800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).animationFadeOutDuration;
        return iA0;
    }

    /** access$1900(ILcom/google/android/material/shape/ShapeAppearanceModel;)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object access$1900(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.createMaterialShapeDrawableBackground(arg1, arg2);
        return oA0;
    }

    /** access$200(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)I */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).extraBottomMarginGestureInset;
        return iA0;
    }

    /** access$2000(ILandroid/content/res/Resources;)Landroid/graphics/drawable/GradientDrawable; */
    public static Object access$2000(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.createGradientDrawableBackground(arg1, arg2);
        return oA0;
    }

    /** access$2100(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)Z */
    public static int access$2100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).anchorViewLayoutListenerEnabled;
        return iA0;
    }

    /** access$2200(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void access$2200(Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).recalculateAndUpdateMargins();
        return;
    }

    /** access$302(Lcom/google/android/material/snackbar/BaseTransientBottomBar;I)I */
    public static int access$302(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).appliedBottomMarginGestureInset = arg2;
        return arg2;
    }

    /** access$400()Ljava/lang/String; */
    public static Object access$400() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.TAG;
        return o0;
    }

    /** access$602(Lcom/google/android/material/snackbar/BaseTransientBottomBar;I)I */
    public static int access$602(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).extraBottomMarginWindowInset = arg2;
        return arg2;
    }

    /** access$702(Lcom/google/android/material/snackbar/BaseTransientBottomBar;I)I */
    public static int access$702(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).extraLeftMarginWindowInset = arg2;
        return arg2;
    }

    /** access$802(Lcom/google/android/material/snackbar/BaseTransientBottomBar;I)I */
    public static int access$802(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).extraRightMarginWindowInset = arg2;
        return arg2;
    }

    /** access$900(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void access$900(Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).updateMargins();
        return;
    }

    /** animateViewOut(I)V */
    public static void animateViewOut(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) o0).getAnimationMode();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).startFadeOutAnimation(arg1);
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).startSlideOutAnimation(arg1);
                case 3:
                    return;
            }
        }
    }

    /** calculateBottomMarginForAnchorView()I */
    public static int calculateBottomMarginForAnchorView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getAnchorView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = 2;
                    o1 = new int[i0];
                    o2 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getAnchorView();
                    ((api.android.view.View) o2).getLocationOnScreen(o1);
                    i2 = 1;
                    i1 = ((int[]) o1)[i2];
                    o0 = new int[i0];
                    o3 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).targetParent;
                    ((api.android.view.View) o3).getLocationOnScreen(o0);
                    i0 = ((int[]) o0)[i2];
                    o2 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).targetParent;
                    i2 = ((api.android.view.View) o2).getHeight();
                    i0 = i0 + i2;
                    i0 = i0 - i1;
                    return i0;
            }
        }
    }

    /** createGradientDrawableBackground(ILandroid/content/res/Resources;)Landroid/graphics/drawable/GradientDrawable; */
    public static Object createGradientDrawableBackground(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = api.com.google.android.material.R$dimen.mtrl_snackbar_background_corner_radius;
        iA1 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg2).getDimension(i0));
        o0 = api.android.graphics.drawable.GradientDrawable.$allocate();
        ((api.android.graphics.drawable.GradientDrawable) o0).$init();
        i1 = 0;
        o1 = null;
        ((api.android.graphics.drawable.GradientDrawable) o0).setShape(i1);
        ((api.android.graphics.drawable.GradientDrawable) o0).setCornerRadius(Float.intBitsToFloat(iA1));
        ((api.android.graphics.drawable.GradientDrawable) o0).setColor(arg1);
        return o0;
    }

    /** createMaterialShapeDrawableBackground(ILcom/google/android/material/shape/ShapeAppearanceModel;)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object createMaterialShapeDrawableBackground(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(arg2);
        oA0 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(oA0);
        return o0;
    }

    /** getAlphaAnimator([F)Landroid/animation/ValueAnimator; */
    public static Object getAlphaAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.android.animation.ValueAnimator.ofFloat(arg1);
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationFadeInterpolator;
        ((api.android.animation.ValueAnimator) arg1).setInterpolator(o0);
        o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar$11.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$11) o0).$init(self);
        ((api.android.animation.ValueAnimator) arg1).addUpdateListener(o0);
        return arg1;
    }

    /** getScaleAnimator([F)Landroid/animation/ValueAnimator; */
    public static Object getScaleAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.android.animation.ValueAnimator.ofFloat(arg1);
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationScaleInterpolator;
        ((api.android.animation.ValueAnimator) arg1).setInterpolator(o0);
        o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar$12.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$12) o0).$init(self);
        ((api.android.animation.ValueAnimator) arg1).addUpdateListener(o0);
        return arg1;
    }

    /** getTranslationYBottom()I */
    public static int getTranslationYBottom(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    i0 = ((api.android.view.View) o0).getHeight();
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    i2 = (o1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    i0 = i0 + i1;
                case 2:
                    return i0;
            }
        }
    }

    /** getViewAbsoluteBottom()I */
    public static int getViewAbsoluteBottom(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 2;
        o0 = new int[i0];
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        ((api.android.view.View) o1).getLocationOnScreen(o0);
        i1 = 1;
        i0 = ((int[]) o0)[i1];
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        i1 = ((api.android.view.View) o1).getHeight();
        i0 = i0 + i1;
        return i0;
    }

    /** isSwipeDismissable()Z */
    public static int isSwipeDismissable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).getBehavior();
                    i0 = (o0 instanceof api.com.google.android.material.behavior.SwipeDismissBehavior ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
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

    /** recalculateAndUpdateMargins()V */
    public static void recalculateAndUpdateMargins(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).calculateBottomMarginForAnchorView();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).extraBottomMarginAnchorView = i0;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).updateMargins();
        return;
    }

    /** setUpBehavior(Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;)V */
    public static void setUpBehavior(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).behavior;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getNewBehavior();
                case 2:
                    i1 = (o0 instanceof api.com.google.android.material.snackbar.BaseTransientBottomBar$Behavior ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.snackbar.BaseTransientBottomBar$Behavior.class);
                    api.com.google.android.material.snackbar.BaseTransientBottomBar$Behavior.access$1100(o1, self);
                case 4:
                    o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$7.$allocate();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$7) o1).$init(self);
                    ((api.com.google.android.material.behavior.SwipeDismissBehavior) o0).setListener(o1);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).setBehavior(o0);
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getAnchorView();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = 80;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).insetEdge = i0;
                case 6:
                    return;
            }
        }
    }

    /** shouldUpdateGestureInset()Z */
    public static int shouldUpdateGestureInset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).extraBottomMarginGestureInset;
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).gestureInsetBottomIgnored;
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).isSwipeDismissable();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** showViewImpl()V */
    public static void showViewImpl(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).shouldAnimate();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animateViewIn();
                    block = 5; continue;
                case 2:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                case 4:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).onViewShown();
                case 5:
                    return;
            }
        }
    }

    /** startFadeInAnimation()V */
    public static void startFadeInAnimation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l0 = 0L;
        i0 = 2;
        o1 = new float[i0];
        ((float[]) o1)[0] = Float.intBitsToFloat(0);
        ((float[]) o1)[1] = Float.intBitsToFloat(1065353216);
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getAlphaAnimator(o1);
        o2 = new float[i0];
        ((float[]) o2)[0] = Float.intBitsToFloat(1061997773);
        ((float[]) o2)[1] = Float.intBitsToFloat(1065353216);
        o2 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getScaleAnimator(o2);
        o3 = api.android.animation.AnimatorSet.$allocate();
        ((api.android.animation.AnimatorSet) o3).$init();
        o0 = new api.android.animation.Animator[i0];
        i4 = 0;
        o4 = null;
        ((Object[]) o0)[i4] = o1;
        i1 = 1;
        ((Object[]) o0)[i1] = o2;
        ((api.android.animation.AnimatorSet) o3).playTogether(o0);
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationFadeInDuration;
        l0 = (long) i0;
        ((api.android.animation.AnimatorSet) o3).setDuration(l0);
        o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar$9.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$9) o0).$init(self);
        ((api.android.animation.Animator) o3).addListener(o0);
        ((api.android.animation.AnimatorSet) o3).start();
        return;
    }

    /** startFadeOutAnimation(I)V */
    public static void startFadeOutAnimation(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        i0 = 2;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(1065353216);
        ((float[]) o0)[1] = Float.intBitsToFloat(0);
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getAlphaAnimator(o0);
        i1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationFadeOutDuration;
        l1 = (long) i1;
        ((api.android.animation.ValueAnimator) o0).setDuration(l1);
        o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$10.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$10) o1).$init(self, arg1);
        ((api.android.animation.Animator) o0).addListener(o1);
        ((api.android.animation.ValueAnimator) o0).start();
        return;
    }

    /** startSlideInAnimation()V */
    public static void startSlideInAnimation(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getTranslationYBottom();
                    i1 = api.com.google.android.material.snackbar.BaseTransientBottomBar.USE_OFFSET_API;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(o1, i0);
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    i2 = Float.floatToRawIntBits((float) i0);
                    ((api.android.view.View) o1).setTranslationY(Float.intBitsToFloat(i2));
                case 3:
                    o1 = api.android.animation.ValueAnimator.$allocate();
                    ((api.android.animation.ValueAnimator) o1).$init();
                    i2 = 0;
                    o2 = null;
                    o2 = new int[] {i0, i2};
                    ((api.android.animation.ValueAnimator) o1).setIntValues(o2);
                    o2 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationSlideInterpolator;
                    ((api.android.animation.ValueAnimator) o1).setInterpolator(o2);
                    i2 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationSlideDuration;
                    l2 = (long) i2;
                    ((api.android.animation.ValueAnimator) o1).setDuration(l2);
                    o2 = api.com.google.android.material.snackbar.BaseTransientBottomBar$13.$allocate();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$13) o2).$init(self);
                    ((api.android.animation.Animator) o1).addListener(o2);
                    o2 = api.com.google.android.material.snackbar.BaseTransientBottomBar$14.$allocate();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$14) o2).$init(self, i0);
                    ((api.android.animation.ValueAnimator) o1).addUpdateListener(o2);
                    ((api.android.animation.ValueAnimator) o1).start();
                    return;
            }
        }
    }

    /** startSlideOutAnimation(I)V */
    public static void startSlideOutAnimation(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        long l1 = 0L;
        o0 = api.android.animation.ValueAnimator.$allocate();
        ((api.android.animation.ValueAnimator) o0).$init();
        i1 = 0;
        o1 = null;
        i2 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getTranslationYBottom();
        o1 = new int[] {i1, i2};
        ((api.android.animation.ValueAnimator) o0).setIntValues(o1);
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationSlideInterpolator;
        ((api.android.animation.ValueAnimator) o0).setInterpolator(o1);
        i1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animationSlideDuration;
        l1 = (long) i1;
        ((api.android.animation.ValueAnimator) o0).setDuration(l1);
        o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$15.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$15) o1).$init(self, arg1);
        ((api.android.animation.Animator) o0).addListener(o1);
        oA1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$16.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$16) oA1).$init(self);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(oA1);
        ((api.android.animation.ValueAnimator) o0).start();
        return;
    }

    /** updateMargins()V */
    public static void updateMargins(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    i1 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.TAG;
                    o1 = "Unable to update margins because layout params are not MarginLayoutParams";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    return;
                case 2:
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.access$1000(o1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.TAG;
                    o1 = "Unable to update margins because original view margins are not set";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    return;
                case 4:
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o1 = ((api.android.view.View) o1).getParent();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getAnchorView();
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).extraBottomMarginAnchorView;
                    block = 9; continue;
                case 8:
                    i1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).extraBottomMarginWindowInset;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    o2 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o2 = api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.access$1000(o2);
                    i2 = ((api.android.graphics.Rect) o2).bottom;
                    i2 = i2 + i1;
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.access$1000(o1);
                    i1 = ((api.android.graphics.Rect) o1).left;
                    i3 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).extraLeftMarginWindowInset;
                    i1 = i1 + i3;
                    o3 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o3 = api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.access$1000(o3);
                    i3 = ((api.android.graphics.Rect) o3).right;
                    i4 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).extraRightMarginWindowInset;
                    i3 = i3 + i4;
                    o4 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o4 = api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.access$1000(o4);
                    i4 = ((api.android.graphics.Rect) o4).top;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    if (i5 != i2) { block = 15; continue; }
                case 10:
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    if (i5 != i1) { block = 15; continue; }
                case 11:
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    if (i5 != i3) { block = 15; continue; }
                case 12:
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    if (i5 == i4) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i5 = 0;
                    o5 = null;
                    block = 16; continue;
                case 15:
                    i5 = 1;
                case 16:
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin = i2;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin = i1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin = i3;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin = i4;
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    ((api.android.view.View) o0).requestLayout();
                case 18:
                    if (i5 != 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).appliedBottomMarginGestureInset;
                    i1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).extraBottomMarginGestureInset;
                    if (i0 == i1) { block = 23; continue; }
                case 20:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 23; continue; }
                case 21:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).shouldUpdateGestureInset();
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).bottomMarginGestureInsetRunnable;
                    ((api.android.view.View) o0).removeCallbacks(o1);
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).bottomMarginGestureInsetRunnable;
                    ((api.android.view.View) o0).post(o1);
                case 23:
                    return;
            }
        }
    }

    /** addCallback(Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;)Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public static Object addCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).callbacks;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).callbacks = o0;
                case 4:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).callbacks;
                    ((api.java.util.List) o0).add(arg1);
                    return self;
            }
        }
    }

    /** animateViewIn()V */
    public static void animateViewIn(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$8.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$8) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        int i0 = 0;
        i0 = 3;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).dispatchDismiss(i0);
        return;
    }

    /** dispatchDismiss(I)V */
    public static void dispatchDismiss(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.snackbar.SnackbarManager.getInstance();
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).managerCallback;
        ((api.com.google.android.material.snackbar.SnackbarManager) o0).dismiss(o1, arg1);
        return;
    }

    /** getAnchorView()Landroid/view/View; */
    public static Object getAnchorView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).anchor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$Anchor) o0).getAnchorView();
                case 3:
                    return o0;
            }
        }
    }

    /** getAnimationMode()I */
    public static int getAnimationMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) o0).getAnimationMode();
        return i0;
    }

    /** getBehavior()Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).behavior;
        return o0;
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).context;
        return o0;
    }

    /** getDuration()I */
    public static int getDuration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).duration;
        return i0;
    }

    /** getNewBehavior()Lcom/google/android/material/behavior/SwipeDismissBehavior; */
    public static Object getNewBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar$Behavior.$allocate();
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$Behavior) o0).$init();
        return o0;
    }

    /** getSnackbarBaseLayoutResId()I */
    public static int getSnackbarBaseLayoutResId(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).hasSnackbarStyleAttr();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$layout.mtrl_layout_snackbar;
                    block = 3; continue;
                case 2:
                    i0 = api.com.google.android.material.R$layout.design_layout_snackbar;
                case 3:
                    return i0;
            }
        }
    }

    /** getView()Landroid/view/View; */
    public static Object getView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        return o0;
    }

    /** hasSnackbarStyleAttr()Z */
    public static int hasSnackbarStyleAttr(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).context;
                    o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar.SNACKBAR_STYLE_ATTR;
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    i3 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    if (i3 == i2) { block = 2; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    return i1;
            }
        }
    }

    /** hideView(I)V */
    public static void hideView(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).shouldAnimate();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).animateViewOut(arg1);
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).onViewHidden(arg1);
                case 4:
                    return;
            }
        }
    }

    /** isAnchorViewLayoutListenerEnabled()Z */
    public static int isAnchorViewLayoutListenerEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).anchorViewLayoutListenerEnabled;
        return i0;
    }

    /** isGestureInsetBottomIgnored()Z */
    public static int isGestureInsetBottomIgnored(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).gestureInsetBottomIgnored;
        return i0;
    }

    /** isShown()Z */
    public static int isShown(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.com.google.android.material.snackbar.SnackbarManager.getInstance();
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).managerCallback;
        i0 = ((api.com.google.android.material.snackbar.SnackbarManager) o0).isCurrent(o1);
        return i0;
    }

    /** isShownOrQueued()Z */
    public static int isShownOrQueued(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.com.google.android.material.snackbar.SnackbarManager.getInstance();
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).managerCallback;
        i0 = ((api.com.google.android.material.snackbar.SnackbarManager) o0).isCurrentOrNext(o1);
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o0 = ((api.android.view.View) o0).getRootWindowInsets();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.core.view.t0.a(o0);
                    i0 = api.androidx.appcompat.widget.m.a(o0);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).extraBottomMarginGestureInset = i0;
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).updateMargins();
                case 3:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).isShownOrQueued();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.handler;
                    o1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$6.$allocate();
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$6) o1).$init(self);
                    ((api.android.os.Handler) o0).post(o1);
                case 2:
                    return;
            }
        }
    }

    /** onLayoutChange()V */
    public static void onLayoutChange(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).pendingShowingView;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).showViewImpl();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).pendingShowingView = i0;
                case 2:
                    return;
            }
        }
    }

    /** onViewHidden(I)V */
    public static void onViewHidden(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.snackbar.SnackbarManager.getInstance();
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).managerCallback;
                    ((api.com.google.android.material.snackbar.SnackbarManager) o0).onDismissed(o1);
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).callbacks;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).callbacks;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback.class);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback) o1).onDismissed(self, arg1);
                    i0 = i0 + -1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    oA1 = ((api.android.view.View) oA1).getParent();
                    i0 = (oA1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.ViewGroup.class);
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    ((api.android.view.ViewGroup) oA1).removeView(o0);
                case 6:
                    return;
            }
        }
    }

    /** onViewShown()V */
    public static void onViewShown(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.snackbar.SnackbarManager.getInstance();
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).managerCallback;
                    ((api.com.google.android.material.snackbar.SnackbarManager) o0).onShown(o1);
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).callbacks;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).callbacks;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback.class);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback) o1).onShown(self);
                    i0 = i0 + -1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** removeCallback(Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;)Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public static Object removeCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).callbacks;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    ((api.java.util.List) o0).remove(arg1);
                    return self;
            }
        }
    }

    /** setAnchorView(I)Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public static Object setAnchorView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).targetParent;
                    o0 = ((api.android.view.View) o0).findViewById(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).setAnchorView(o0);
                    return oA1;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to find anchor view with id: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setAnchorView(Landroid/view/View;)Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public static Object setAnchorView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).anchor;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$Anchor) o0).unanchor();
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = api.com.google.android.material.snackbar.BaseTransientBottomBar$Anchor.anchor(self, arg1);
                case 5:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).anchor = arg1;
                    return self;
            }
        }
    }

    /** setAnchorViewLayoutListenerEnabled(Z)V */
    public static void setAnchorViewLayoutListenerEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).anchorViewLayoutListenerEnabled = arg1;
        return;
    }

    /** setAnimationMode(I)Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public static Object setAnimationMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) o0).setAnimationMode(arg1);
        return self;
    }

    /** setBehavior(Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior;)Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public static Object setBehavior(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).behavior = arg1;
        return self;
    }

    /** setDuration(I)Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public static Object setDuration(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).duration = arg1;
        return self;
    }

    /** setGestureInsetBottomIgnored(Z)Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public static Object setGestureInsetBottomIgnored(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).gestureInsetBottomIgnored = arg1;
        return self;
    }

    /** shouldAnimate()Z */
    public static int shouldAnimate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).accessibilityManager;
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.android.view.accessibility.AccessibilityManager) o0).getEnabledAccessibilityServiceList(i1);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.google.android.material.snackbar.SnackbarManager.getInstance();
        i1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getDuration();
        o2 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).managerCallback;
        ((api.com.google.android.material.snackbar.SnackbarManager) o0).show(i1, o2);
        return;
    }

    /** showView()V */
    public static void showView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).setUpBehavior(o0);
                case 3:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).targetParent;
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) o0).addToTargetParent(o1);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).recalculateAndUpdateMargins();
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    i1 = 4;
                    ((api.android.view.View) o0).setVisibility(i1);
                case 4:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).showViewImpl();
                    return;
                case 6:
                    i0 = 1;
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).pendingShowingView = i0;
                    return;
            }
        }
    }
}
