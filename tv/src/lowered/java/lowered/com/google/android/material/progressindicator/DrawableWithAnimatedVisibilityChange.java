package lowered.com.google.android.material.progressindicator;

/** DrawableWithAnimatedVisibilityChange.java (com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) */
public final class DrawableWithAnimatedVisibilityChange {
    public static final boolean DEFAULT_DRAWABLE_RESTART = false;
    public static final int GROW_DURATION = 500;
    /** Landroid/util/Property; */
    public static Object GROW_FRACTION;
    /** Ljava/util/List; */
    public Object animationCallbacks;
    /** Lcom/google/android/material/progressindicator/AnimatorDurationScaleProvider; */
    public Object animatorDurationScaleProvider;
    /** Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public Object baseSpec;
    /** Landroid/content/Context; */
    public Object context;
    public float growFraction;
    /** Landroid/animation/ValueAnimator; */
    public Object hideAnimator;
    public boolean ignoreCallbacks;
    /** Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback; */
    public Object internalAnimationCallback;
    public float mockGrowFraction;
    public boolean mockHideAnimationRunning;
    public boolean mockShowAnimationRunning;
    /** Landroid/graphics/Paint; */
    public Object paint;
    /** Landroid/animation/ValueAnimator; */
    public Object showAnimator;
    public int totalAlpha;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$3.$allocate();
        o1 = api.java.lang.Float.class;
        o2 = "growFraction";
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$3) o0).$init(o1, o2);
        api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.GROW_FRACTION = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.android.graphics.drawable.Drawable) self).$init();
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).paint = o0;
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).context = arg1;
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).baseSpec = arg2;
        arg1 = api.com.google.android.material.progressindicator.AnimatorDurationScaleProvider.$allocate();
        ((api.com.google.android.material.progressindicator.AnimatorDurationScaleProvider) arg1).$init();
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animatorDurationScaleProvider = arg1;
        iA1 = 255;
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).setAlpha(iA1);
        return;
    }

    /** access$000(Lcom/google/android/material/progressindicator/DrawableWithAnimatedVisibilityChange;)V */
    public static void access$000(Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg1).dispatchAnimationStart();
        return;
    }

    /** access$101(Lcom/google/android/material/progressindicator/DrawableWithAnimatedVisibilityChange;ZZ)Z */
    public static int access$101(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.graphics.drawable.Drawable) arg1).$parent$setVisible(arg2, arg3);
        return iA0;
    }

    /** access$200(Lcom/google/android/material/progressindicator/DrawableWithAnimatedVisibilityChange;)V */
    public static void access$200(Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg1).dispatchAnimationEnd();
        return;
    }

    /** cancelAnimatorsWithoutCallbacks([Landroid/animation/ValueAnimator;)V */
    public static void cancelAnimatorsWithoutCallbacks(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).ignoreCallbacks;
                    i1 = 1;
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).ignoreCallbacks = i1;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    ((api.android.animation.ValueAnimator) o3).cancel();
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).ignoreCallbacks = i0;
                    return;
            }
        }
    }

    /** dispatchAnimationEnd()V */
    public static void dispatchAnimationEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).internalAnimationCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o0).onAnimationEnd(self);
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).ignoreCallbacks;
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.java.util.List) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback.class);
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o1).onAnimationEnd(self);
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchAnimationStart()V */
    public static void dispatchAnimationStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).internalAnimationCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o0).onAnimationStart(self);
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).ignoreCallbacks;
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.java.util.List) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback.class);
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o1).onAnimationStart(self);
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** endAnimatorsWithoutCallbacks([Landroid/animation/ValueAnimator;)V */
    public static void endAnimatorsWithoutCallbacks(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).ignoreCallbacks;
                    i1 = 1;
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).ignoreCallbacks = i1;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    ((api.android.animation.ValueAnimator) o3).end();
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).ignoreCallbacks = i0;
                    return;
            }
        }
    }

    /** maybeInitializeAnimators()V */
    public static void maybeInitializeAnimators(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator;
                    l2 = 500L;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.GROW_FRACTION;
                    o4 = new float[i0];
                    ((float[]) o4)[0] = Float.intBitsToFloat(0);
                    ((float[]) o4)[1] = Float.intBitsToFloat(1065353216);
                    o1 = api.android.animation.ObjectAnimator.ofFloat(self, o1, o4);
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator = o1;
                    ((api.android.animation.ValueAnimator) o1).setDuration(l2);
                    o1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator;
                    o4 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    ((api.android.animation.ValueAnimator) o1).setInterpolator(o4);
                    o1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator;
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).setShowAnimator(o1);
                case 2:
                    o1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.GROW_FRACTION;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(1065353216);
                    ((float[]) o0)[1] = Float.intBitsToFloat(0);
                    o0 = api.android.animation.ObjectAnimator.ofFloat(self, o1, o0);
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator = o0;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l2);
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator;
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(o1);
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator;
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).setHideAnimator(o0);
                case 4:
                    return;
            }
        }
    }

    /** setHideAnimator(Landroid/animation/ValueAnimator;)V */
    public static void setHideAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot set hideAnimator while the current hideAnimator is running.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator = arg1;
                    o0 = api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$2.$allocate();
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$2) o0).$init(self);
                    ((api.android.animation.Animator) arg1).addListener(o0);
                    return;
            }
        }
    }

    /** setShowAnimator(Landroid/animation/ValueAnimator;)V */
    public static void setShowAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot set showAnimator while the current showAnimator is running.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator = arg1;
                    o0 = api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$1.$allocate();
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$1) o0).$init(self);
                    ((api.android.animation.Animator) arg1).addListener(o0);
                    return;
            }
        }
    }

    /** clearAnimationCallbacks()V */
    public static void clearAnimationCallbacks(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
        ((api.java.util.List) o0).clear();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks = o0;
        return;
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).totalAlpha;
        return i0;
    }

    /** getGrowFraction()F */
    public static float getGrowFraction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).baseSpec;
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).isShowAnimationEnabled();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).baseSpec;
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).isHideAnimationEnabled();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0x3f800000;
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockHideAnimationRunning;
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockShowAnimationRunning;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).growFraction);
                    return Float.intBitsToFloat(i0);
                case 7:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockGrowFraction);
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getHideAnimator()Landroid/animation/ValueAnimator; */
    public static Object getHideAnimator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator;
        return o0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** hideNow()Z */
    public static int hideNow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).setVisible(i0, i0, i0);
        return i0;
    }

    /** isHiding()Z */
    public static int isHiding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockHideAnimationRunning;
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

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).isShowing();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).isHiding();
                    if (i0 == 0) { block = 3; continue; }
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

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockShowAnimationRunning;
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

    /** registerAnimationCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void registerAnimationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks = o0;
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
                    ((api.java.util.List) o0).add(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).totalAlpha = arg1;
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).paint;
        ((api.android.graphics.Paint) o0).setColorFilter(arg1);
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** setGrowFraction(F)V */
    public static void setGrowFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).growFraction);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).growFraction = Float.intBitsToFloat(bits1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setInternalAnimationCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void setInternalAnimationCallback(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).internalAnimationCallback = arg1;
        return;
    }

    /** setMockHideAnimationRunning(ZF)V */
    public static void setMockHideAnimationRunning(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockHideAnimationRunning = arg1;
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockGrowFraction = Float.intBitsToFloat(bits2);
        return;
    }

    /** setMockShowAnimationRunning(ZF)V */
    public static void setMockShowAnimationRunning(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockShowAnimationRunning = arg1;
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).mockGrowFraction = Float.intBitsToFloat(bits2);
        return;
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).setVisible(arg1, arg2, i0);
        return arg1;
    }

    /** setVisible(ZZZ)Z */
    public static int setVisible$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animatorDurationScaleProvider;
                    o1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).context;
                    o1 = ((api.android.content.Context) o1).getContentResolver();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.AnimatorDurationScaleProvider) o0).getSystemAnimatorDurationScale(o1));
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                    arg3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg3));
                    if (arg3 <= 0) { block = 3; continue; }
                case 2:
                    arg3 = 1;
                    block = 4; continue;
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    arg1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).setVisibleInternal(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** setVisibleInternal(ZZZ)Z */
    public static int setVisibleInternal(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).maybeInitializeAnimators();
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator;
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator;
                case 6:
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).hideAnimator;
                    block = 9; continue;
                case 8:
                    o2 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).showAnimator;
                case 9:
                    if (arg3 != 0) { block = 16; continue; }
                case 10:
                    arg2 = ((api.android.animation.ValueAnimator) o2).isRunning();
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    oA2 = new api.android.animation.ValueAnimator[] {(api.android.animation.ValueAnimator) o2};
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).cancelAnimatorsWithoutCallbacks(oA2);
                case 12:
                    arg2 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (arg2 == 0) { block = 14; continue; }
                case 13:
                    ((api.android.animation.ValueAnimator) o0).end();
                    block = 15; continue;
                case 14:
                    oA2 = new api.android.animation.ValueAnimator[] {(api.android.animation.ValueAnimator) o0};
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).endAnimatorsWithoutCallbacks(oA2);
                case 15:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).$parent$setVisible(arg1, i1);
                    return arg1;
                case 16:
                    if (arg3 == 0) { block = 19; continue; }
                case 17:
                    arg3 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (arg3 == 0) { block = 19; continue; }
                case 18:
                    return i1;
                case 19:
                    if (arg1 == 0) { block = 21; continue; }
                case 20:
                    arg3 = ((api.android.graphics.drawable.Drawable) self).$parent$setVisible(arg1, i1);
                    if (arg3 == 0) { block = 22; continue; }
                case 21:
                    i1 = 1;
                case 22:
                    if (arg1 == 0) { block = 24; continue; }
                case 23:
                    oA1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).baseSpec;
                    arg1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) oA1).isShowAnimationEnabled();
                    block = 25; continue;
                case 24:
                    oA1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).baseSpec;
                    arg1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) oA1).isHideAnimationEnabled();
                case 25:
                    if (arg1 != 0) { block = 27; continue; }
                case 26:
                    oA1 = new api.android.animation.ValueAnimator[] {(api.android.animation.ValueAnimator) o0};
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).endAnimatorsWithoutCallbacks(oA1);
                    return i1;
                case 27:
                    if (arg2 != 0) { block = 31; continue; }
                case 28:
                    arg1 = ((api.android.animation.Animator) o0).isPaused();
                    if (arg1 != 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    ((api.android.animation.ValueAnimator) o0).resume();
                    block = 32; continue;
                case 31:
                    ((api.android.animation.ValueAnimator) o0).start();
                case 32:
                    return i1;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).setVisibleInternal(i0, i0, i1);
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).setVisibleInternal(i0, i1, i0);
        return;
    }

    /** unregisterAnimationCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)Z */
    public static int unregisterAnimationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
                    ((api.java.util.List) o0).remove(arg1);
                    arg1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks;
                    iA1 = ((api.java.util.List) arg1).isEmpty();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) self).animationCallbacks = arg1;
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
