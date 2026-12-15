package lowered.com.google.android.material.progressindicator;

/** BaseProgressIndicator.java (com.google.android.material.progressindicator.BaseProgressIndicator) */
public abstract class BaseProgressIndicator {
    public static final float DEFAULT_OPACITY = 0x1.99999a0000000p-3f;
    public static final int DEF_STYLE_RES = 0;
    public static final int HIDE_INWARD = 2;
    public static final int HIDE_NONE = 0;
    public static final int HIDE_OUTWARD = 1;
    public static final int MAX_ALPHA = 255;
    public static final int MAX_HIDE_DELAY = 1000;
    public static final int SHOW_INWARD = 2;
    public static final int SHOW_NONE = 0;
    public static final int SHOW_OUTWARD = 1;
    /** Lcom/google/android/material/progressindicator/AnimatorDurationScaleProvider; */
    public Object animatorDurationScaleProvider;
    /** Ljava/lang/Runnable; */
    public Object delayedHide;
    /** Ljava/lang/Runnable; */
    public Object delayedShow;
    /** Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback; */
    public Object hideAnimationCallback;
    public boolean isIndeterminateModeChangeRequested;
    public boolean isParentDoneInitializing;
    public long lastShowStartTime;
    public int minHideDelay;
    public int showDelay;
    /** Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public Object spec;
    public int storedProgress;
    public boolean storedProgressAnimated;
    /** Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback; */
    public Object switchIndeterminateModeCallback;
    public int visibilityAfterHide;

    /** createSpec(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public abstract Object createSpec(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_ProgressIndicator;
        api.com.google.android.material.progressindicator.BaseProgressIndicator.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        i0 = api.com.google.android.material.progressindicator.BaseProgressIndicator.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i0);
        ((api.android.widget.ProgressBar) self).$init(arg1, arg2, arg3);
        l0 = -1L;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).lastShowStartTime = l0;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).isIndeterminateModeChangeRequested = iA1;
        i0 = 4;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).visibilityAfterHide = i0;
        o0 = api.com.google.android.material.progressindicator.BaseProgressIndicator$1.$allocate();
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator$1) o0).$init(self);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedShow = o0;
        o0 = api.com.google.android.material.progressindicator.BaseProgressIndicator$2.$allocate();
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator$2) o0).$init(self);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedHide = o0;
        o0 = api.com.google.android.material.progressindicator.BaseProgressIndicator$3.$allocate();
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator$3) o0).$init(self);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).switchIndeterminateModeCallback = o0;
        o0 = api.com.google.android.material.progressindicator.BaseProgressIndicator$4.$allocate();
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator$4) o0).$init(self);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).hideAnimationCallback = o0;
        o1 = ((api.android.view.View) self).getContext();
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).createSpec(o1, arg2);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec = o0;
        o3 = api.com.google.android.material.R$styleable.BaseProgressIndicator;
        o6 = new int[iA1];
        o2 = arg2;
        i4 = arg3;
        i5 = arg4;
        arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o1, o2, o3, i4, i5, o6);
        iA2 = api.com.google.android.material.R$styleable.BaseProgressIndicator_showDelay;
        arg3 = -1;
        iA2 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, arg3);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).showDelay = iA2;
        iA2 = api.com.google.android.material.R$styleable.BaseProgressIndicator_minHideDelay;
        iA2 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, arg3);
        arg3 = 1000;
        iA2 = api.java.lang.Math.min(iA2, arg3);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).minHideDelay = iA2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        arg1 = api.com.google.android.material.progressindicator.AnimatorDurationScaleProvider.$allocate();
        ((api.com.google.android.material.progressindicator.AnimatorDurationScaleProvider) arg1).$init();
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).animatorDurationScaleProvider = arg1;
        iA1 = 1;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).isParentDoneInitializing = iA1;
        return;
    }

    /** access$000(Lcom/google/android/material/progressindicator/BaseProgressIndicator;)V */
    public static void access$000(Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).internalShow();
        return;
    }

    /** access$100(Lcom/google/android/material/progressindicator/BaseProgressIndicator;)V */
    public static void access$100(Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).internalHide();
        return;
    }

    /** access$202(Lcom/google/android/material/progressindicator/BaseProgressIndicator;J)J */
    public static long access$202(Object arg1, long arg2) throws Throwable {
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).lastShowStartTime = arg2;
        return arg2;
    }

    /** access$300(Lcom/google/android/material/progressindicator/BaseProgressIndicator;)I */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).storedProgress;
        return iA0;
    }

    /** access$400(Lcom/google/android/material/progressindicator/BaseProgressIndicator;)Z */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).storedProgressAnimated;
        return iA0;
    }

    /** access$500(Lcom/google/android/material/progressindicator/BaseProgressIndicator;)Z */
    public static int access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).isIndeterminateModeChangeRequested;
        return iA0;
    }

    /** access$600(Lcom/google/android/material/progressindicator/BaseProgressIndicator;)I */
    public static int access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).visibilityAfterHide;
        return iA0;
    }

    /** getCurrentDrawingDelegate()Lcom/google/android/material/progressindicator/DrawingDelegate; */
    public static Object getCurrentDrawingDelegate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.widget.ProgressBar) self).isIndeterminate();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    o1 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o0).getDrawingDelegate();
                case 4:
                    return o1;
                case 5:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    o1 = ((api.com.google.android.material.progressindicator.DeterminateDrawable) o0).getDrawingDelegate();
                case 8:
                    return o1;
            }
        }
    }

    /** internalHide()V */
    public static void internalHide(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawable();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.class);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o0).setVisible(i1, i1, i2);
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).isNoLongerNeedToBeVisible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    ((api.android.view.View) self).setVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** internalShow()V */
    public static void internalShow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).minHideDelay;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).lastShowStartTime = l0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).setVisibility(i0);
                    return;
            }
        }
    }

    /** isNoLongerNeedToBeVisible()Z */
    public static int isNoLongerNeedToBeVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isVisible();
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isVisible();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** registerAnimationCallbacks()V */
    public static void registerAnimationCallbacks(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o0).getAnimatorDelegate();
                    o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).switchIndeterminateModeCallback;
                    ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) o0).registerAnimatorsCompleteCallback(o1);
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).hideAnimationCallback;
                    ((api.com.google.android.material.progressindicator.DeterminateDrawable) o0).registerAnimationCallback(o1);
                case 5:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).hideAnimationCallback;
                    ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o0).registerAnimationCallback(o1);
                case 7:
                    return;
            }
        }
    }

    /** unregisterAnimationCallbacks()V */
    public static void unregisterAnimationCallbacks(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).hideAnimationCallback;
                    ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o0).unregisterAnimationCallback(o1);
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o0).getAnimatorDelegate();
                    ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) o0).unregisterAnimatorsCompleteCallback();
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).hideAnimationCallback;
                    ((api.com.google.android.material.progressindicator.DeterminateDrawable) o0).unregisterAnimationCallback(o1);
                case 4:
                    return;
            }
        }
    }

    /** applyNewVisibility(Z)V */
    public static void applyNewVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).isParentDoneInitializing;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawable();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.class);
                    i1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).visibleToUser();
                    i2 = 0;
                    o2 = null;
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o0).setVisible(i1, i2, arg1);
                    return;
            }
        }
    }

    /** getCurrentDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getCurrentDrawable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.widget.ProgressBar) self).isIndeterminate();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                case 3:
                    return o0;
            }
        }
    }

    /** getHideAnimationBehavior()I */
    public static int getHideAnimationBehavior(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).hideAnimationBehavior;
        return i0;
    }

    /** getIndeterminateDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getIndeterminateDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
        return o0;
    }

    /** getIndeterminateDrawable()Lcom/google/android/material/progressindicator/IndeterminateDrawable; */
    public static Object getIndeterminateDrawable$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.widget.ProgressBar) self).$parent$getIndeterminateDrawable();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.IndeterminateDrawable.class);
        return o0;
    }

    /** getIndicatorColor()[I */
    public static Object getIndicatorColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).indicatorColors;
        return o0;
    }

    /** getProgressDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getProgressDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
        return o0;
    }

    /** getProgressDrawable()Lcom/google/android/material/progressindicator/DeterminateDrawable; */
    public static Object getProgressDrawable$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.widget.ProgressBar) self).$parent$getProgressDrawable();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.DeterminateDrawable.class);
        return o0;
    }

    /** getShowAnimationBehavior()I */
    public static int getShowAnimationBehavior(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).showAnimationBehavior;
        return i0;
    }

    /** getTrackColor()I */
    public static int getTrackColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackColor;
        return i0;
    }

    /** getTrackCornerRadius()I */
    public static int getTrackCornerRadius(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackCornerRadius;
        return i0;
    }

    /** getTrackThickness()I */
    public static int getTrackThickness(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackThickness;
        return i0;
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getVisibility();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedShow;
                    ((api.android.view.View) self).removeCallbacks(o0);
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedHide;
                    ((api.android.view.View) self).removeCallbacks(o0);
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    l2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).lastShowStartTime;
                    l0 = l0 - l2;
                    i2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).minHideDelay;
                    l3 = (long) i2;
                    i3 = Long.compare(l0, l3);
                    if (i3 < 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedHide;
                    ((api.java.lang.Runnable) o0).run();
                    return;
                case 4:
                    o3 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedHide;
                    l4 = (long) i2;
                    l4 = l4 - l0;
                    ((api.android.view.View) self).postDelayed(o3, l4);
                    return;
            }
        }
    }

    /** invalidate()V */
    public static void invalidate(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$invalidate();
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawable();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawable();
                    ((api.android.graphics.drawable.Drawable) o0).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** isEffectivelyVisible()Z */
    public static int isEffectivelyVisible(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                case 1:
                    i1 = ((api.android.view.View) o0).getVisibility();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o0 = ((api.android.view.View) o0).getParent();
                    i1 = 1;
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    i0 = ((api.android.view.View) self).getWindowVisibility();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i2 = i1;
                case 6:
                    return i2;
                case 7:
                    i2 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 1; continue;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.ProgressBar) self).$parent$onAttachedToWindow();
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).registerAnimationCallbacks();
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).visibleToUser();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).internalShow();
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedHide;
        ((api.android.view.View) self).removeCallbacks(o0);
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedShow;
        ((api.android.view.View) self).removeCallbacks(o0);
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawable();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.class);
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o0).hideNow();
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).unregisterAnimationCallbacks();
        ((api.android.widget.ProgressBar) self).$parent$onDetachedFromWindow();
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.android.graphics.Canvas) arg1).save();
                        i1 = ((api.android.view.View) self).getPaddingLeft();
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.android.view.View) self).getPaddingTop();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i1 = ((api.android.view.View) self).getPaddingLeft();
                        i1 = Float.floatToRawIntBits((float) i1);
                        i2 = ((api.android.view.View) self).getPaddingTop();
                        i2 = Float.floatToRawIntBits((float) i2);
                        ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.android.view.View) self).getPaddingRight();
                        if (i1 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.android.view.View) self).getPaddingBottom();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i1 = ((api.android.view.View) self).getWidth();
                        i2 = ((api.android.view.View) self).getPaddingLeft();
                        i3 = ((api.android.view.View) self).getPaddingRight();
                        i2 = i2 + i3;
                        i1 = i1 - i2;
                        i2 = ((api.android.view.View) self).getHeight();
                        i3 = ((api.android.view.View) self).getPaddingTop();
                        i4 = ((api.android.view.View) self).getPaddingBottom();
                        i3 = i3 + i4;
                        i2 = i2 - i3;
                        i3 = 0;
                        o3 = null;
                        ((api.android.graphics.Canvas) arg1).clipRect(i3, i3, i1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawable();
                        ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                        ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    return;
                case 11:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawingDelegate();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        i1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) o0).getPreferredWidth();
                        if (i1 >= 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i1 = ((api.android.view.View) self).getSuggestedMinimumWidth();
                        arg1 = api.android.view.View.getDefaultSize(i1, arg1);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        oA1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) o0).getPreferredWidth();
                        i1 = ((api.android.view.View) self).getPaddingLeft();
                        arg1 = arg1 + i1;
                        i1 = ((api.android.view.View) self).getPaddingRight();
                        arg1 = arg1 + i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) o0).getPreferredHeight();
                        if (i1 >= 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i0 = ((api.android.view.View) self).getSuggestedMinimumHeight();
                        arg2 = api.android.view.View.getDefaultSize(i0, arg2);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) o0).getPreferredHeight();
                        i0 = ((api.android.view.View) self).getPaddingTop();
                        arg2 = arg2 + i0;
                        i0 = ((api.android.view.View) self).getPaddingBottom();
                        arg2 = arg2 + i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    return;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** onVisibilityChanged(Landroid/view/View;I)V */
    public static void onVisibilityChanged(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onVisibilityChanged(arg1, arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).applyNewVisibility(iA1);
                    return;
            }
        }
    }

    /** onWindowVisibilityChanged(I)V */
    public static void onWindowVisibilityChanged(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.android.view.View) self).$parent$onWindowVisibilityChanged(arg1);
        arg1 = 0;
        oA1 = null;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).applyNewVisibility(arg1);
        return;
    }

    /** setAnimatorDurationScaleProvider(Lcom/google/android/material/progressindicator/AnimatorDurationScaleProvider;)V */
    public static void setAnimatorDurationScaleProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).animatorDurationScaleProvider = arg1;
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o0).animatorDurationScaleProvider = arg1;
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o0).animatorDurationScaleProvider = arg1;
                case 4:
                    return;
            }
        }
    }

    /** setHideAnimationBehavior(I)V */
    public static void setHideAnimationBehavior(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).hideAnimationBehavior = arg1;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
        return;
    }

    /** setIndeterminate(Z)V */
    public static void setIndeterminate(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.android.widget.ProgressBar) self).isIndeterminate();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawable();
                        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.class);
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o0).hideNow();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        oA1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.android.widget.ProgressBar) self).$parent$setIndeterminate(arg1);
                        oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getCurrentDrawable();
                        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.class);
                        i0 = 0;
                        o0 = null;
                        if (oA1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).visibleToUser();
                        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) oA1).setVisible(i1, i0, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i1 = (oA1 instanceof api.com.google.android.material.progressindicator.IndeterminateDrawable ? 1 : 0);
                        if (i1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        i1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).visibleToUser();
                        if (i1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.progressindicator.IndeterminateDrawable.class);
                        oA1 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) oA1).getAnimatorDelegate();
                        ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) oA1).startAnimator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).isIndeterminateModeChangeRequested = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(self);
                    return;
                case 14:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setIndeterminateDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.widget.ProgressBar) self).$parent$setIndeterminateDrawable(arg1);
                    return;
                case 2:
                    i0 = (arg1 instanceof api.com.google.android.material.progressindicator.IndeterminateDrawable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.class);
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o0).hideNow();
                    ((api.android.widget.ProgressBar) self).$parent$setIndeterminateDrawable(arg1);
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot set framework drawable as indeterminate drawable.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setIndicatorColor([I)V */
    public static void setIndicatorColor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    arg1 = new int[iA1];
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.R$attr.colorPrimary;
                    i2 = -1;
                    i0 = api.com.google.android.material.color.MaterialColors.getColor(o0, i1, i2);
                    i1 = 0;
                    o1 = null;
                    ((int[]) arg1)[i1] = i0;
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndicatorColor();
                    i0 = api.java.util.Arrays.$equals$6(o0, arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).indicatorColors = arg1;
                    arg1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    arg1 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) arg1).getAnimatorDelegate();
                    ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) arg1).invalidateSpecValues();
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
                case 4:
                    return;
            }
        }
    }

    /** setProgress(I)V */
    public static void setProgress(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.android.widget.ProgressBar) self).isIndeterminate();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    try {
                        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).setProgressCompat(arg1, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setProgressCompat(IZ)V */
    public static void setProgressCompat(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.widget.ProgressBar) self).isIndeterminate();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (o0 == null) { block = 10; continue; }
                case 2:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).storedProgress = arg1;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).storedProgressAnimated = arg2;
                    arg1 = 1;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).isIndeterminateModeChangeRequested = arg1;
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    arg1 = ((api.android.graphics.drawable.Drawable) oA1).isVisible();
                    if (arg1 == 0) { block = 6; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).animatorDurationScaleProvider;
                    oA2 = ((api.android.view.View) self).getContext();
                    oA2 = ((api.android.content.Context) oA2).getContentResolver();
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.AnimatorDurationScaleProvider) oA1).getSystemAnimatorDurationScale(oA2));
                    arg2 = 0;
                    oA2 = null;
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    oA1 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) oA1).getAnimatorDelegate();
                    ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) oA1).requestCancelAnimatorAfterCurrentCycle();
                    block = 10; continue;
                case 6:
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).switchIndeterminateModeCallback;
                    oA2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) oA1).onAnimationEnd(oA2);
                    block = 10; continue;
                case 7:
                    ((api.android.widget.ProgressBar) self).$parent$setProgress(arg1);
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (oA1 == null) { block = 10; continue; }
                case 8:
                    if (arg2 != 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    ((api.com.google.android.material.progressindicator.DeterminateDrawable) oA1).jumpToCurrentState();
                case 10:
                    return;
            }
        }
    }

    /** setProgressDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setProgressDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.widget.ProgressBar) self).$parent$setProgressDrawable(arg1);
                    return;
                case 2:
                    i0 = (arg1 instanceof api.com.google.android.material.progressindicator.DeterminateDrawable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.progressindicator.DeterminateDrawable.class);
                    ((api.com.google.android.material.progressindicator.DeterminateDrawable) arg1).hideNow();
                    ((api.android.widget.ProgressBar) self).$parent$setProgressDrawable(arg1);
                    i0 = ((api.android.widget.ProgressBar) self).getProgress();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.widget.ProgressBar) self).getMax();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    ((api.com.google.android.material.progressindicator.DeterminateDrawable) arg1).setLevelByFraction(Float.intBitsToFloat(i0));
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot set framework drawable as progress drawable.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setShowAnimationBehavior(I)V */
    public static void setShowAnimationBehavior(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).showAnimationBehavior = arg1;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
        return;
    }

    /** setTrackColor(I)V */
    public static void setTrackColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    i1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackColor;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackColor = arg1;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** setTrackCornerRadius(I)V */
    public static void setTrackCornerRadius(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    i1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackCornerRadius;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackThickness;
                    i1 = i1 / 2;
                    arg1 = api.java.lang.Math.min(arg1, i1);
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackCornerRadius = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setTrackThickness(I)V */
    public static void setTrackThickness(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    i1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackThickness;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackThickness = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setVisibilityAfterHide(I)V */
    public static void setVisibilityAfterHide(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    i0 = 4;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 8;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The component\'s visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 5:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).visibilityAfterHide = arg1;
                    return;
            }
        }
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).showDelay;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedShow;
                    ((api.android.view.View) self).removeCallbacks(o0);
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedShow;
                    i1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).showDelay;
                    l1 = (long) i1;
                    ((api.android.view.View) self).postDelayed(o0, l1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).delayedShow;
                    ((api.java.lang.Runnable) o0).run();
                case 3:
                    return;
            }
        }
    }

    /** visibleToUser()Z */
    public static int visibleToUser(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(self);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getWindowVisibility();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).isEffectivelyVisible();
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
}
