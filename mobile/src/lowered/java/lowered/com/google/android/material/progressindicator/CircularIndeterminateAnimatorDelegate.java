package lowered.com.google.android.material.progressindicator;

/** CircularIndeterminateAnimatorDelegate.java (com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) */
public final class CircularIndeterminateAnimatorDelegate {
    /** Landroid/util/Property; */
    public static Object ANIMATION_FRACTION;
    /** Landroid/util/Property; */
    public static Object COMPLETE_END_FRACTION;
    public static final int CONSTANT_ROTATION_DEGREES = 1520;
    /** [I */
    public static int[] DELAY_TO_COLLAPSE_IN_MS;
    /** [I */
    public static int[] DELAY_TO_EXPAND_IN_MS;
    /** [I */
    public static int[] DELAY_TO_FADE_IN_MS;
    public static final int DURATION_TO_COLLAPSE_IN_MS = 667;
    public static final int DURATION_TO_COMPLETE_END_IN_MS = 333;
    public static final int DURATION_TO_EXPAND_IN_MS = 667;
    public static final int DURATION_TO_FADE_IN_MS = 333;
    public static final int EXTRA_DEGREES_PER_CYCLE = 250;
    public static final int TAIL_DEGREES_OFFSET = -20;
    public static final int TOTAL_CYCLES = 4;
    public static final int TOTAL_DURATION_IN_MS = 5400;
    public float animationFraction;
    /** Landroid/animation/ObjectAnimator; */
    public Object animator;
    /** Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback; */
    public Object animatorCompleteCallback;
    /** Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public Object baseSpec;
    /** Landroid/animation/ObjectAnimator; */
    public Object completeEndAnimator;
    public float completeEndFraction;
    public int indicatorColorIndexOffset;
    /** Landroidx/interpolator/view/animation/FastOutSlowInInterpolator; */
    public Object interpolator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = 2700;
        i1 = 4050;
        i2 = 0;
        o2 = null;
        i3 = 1350;
        o0 = new int[] {i2, i3, i0, i1};
        api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_EXPAND_IN_MS = o0;
        i0 = 3367;
        i1 = 4717;
        i2 = 667;
        i3 = 2017;
        o0 = new int[] {i2, i3, i0, i1};
        api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_COLLAPSE_IN_MS = o0;
        i0 = 3700;
        i1 = 5050;
        i2 = 1000;
        i3 = 2350;
        o0 = new int[] {i2, i3, i0, i1};
        api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_FADE_IN_MS = o0;
        o0 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$3.$allocate();
        o1 = "animationFraction";
        o2 = api.java.lang.Float.class;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$3) o0).$init(o2, o1);
        api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.ANIMATION_FRACTION = o0;
        o0 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$4.$allocate();
        o1 = "completeEndFraction";
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$4) o0).$init(o2, o1);
        api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.COMPLETE_END_FRACTION = o0;
        return;
    }

    /** <init>(Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).$init(i0);
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).indicatorColorIndexOffset = i0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animatorCompleteCallback = o0;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).baseSpec = arg1;
        arg1 = api.androidx.interpolator.view.animation.FastOutSlowInInterpolator.$allocate();
        ((api.androidx.interpolator.view.animation.FastOutSlowInInterpolator) arg1).$init();
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).interpolator = arg1;
        return;
    }

    /** access$000(Lcom/google/android/material/progressindicator/CircularIndeterminateAnimatorDelegate;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) arg1).indicatorColorIndexOffset;
        return iA0;
    }

    /** access$002(Lcom/google/android/material/progressindicator/CircularIndeterminateAnimatorDelegate;I)I */
    public static int access$002(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) arg1).indicatorColorIndexOffset = arg2;
        return arg2;
    }

    /** access$100(Lcom/google/android/material/progressindicator/CircularIndeterminateAnimatorDelegate;)Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) arg1).baseSpec;
        return arg1;
    }

    /** access$200(Lcom/google/android/material/progressindicator/CircularIndeterminateAnimatorDelegate;)F */
    public static float access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) arg1).getAnimationFraction());
        return Float.intBitsToFloat(iA0);
    }

    /** access$300(Lcom/google/android/material/progressindicator/CircularIndeterminateAnimatorDelegate;)F */
    public static float access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) arg1).getCompleteEndFraction());
        return Float.intBitsToFloat(iA0);
    }

    /** access$400(Lcom/google/android/material/progressindicator/CircularIndeterminateAnimatorDelegate;F)V */
    public static void access$400(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) arg1).setCompleteEndFraction(Float.intBitsToFloat(bits1));
        return;
    }

    /** getAnimationFraction()F */
    public static float getAnimationFraction(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animationFraction);
        return Float.intBitsToFloat(i0);
    }

    /** getCompleteEndFraction()F */
    public static float getCompleteEndFraction(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndFraction);
        return Float.intBitsToFloat(i0);
    }

    /** maybeInitializeAnimators()V */
    public static void maybeInitializeAnimators(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animator;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.ANIMATION_FRACTION;
                    o2 = new float[i0];
                    ((float[]) o2)[0] = Float.intBitsToFloat(0);
                    ((float[]) o2)[1] = Float.intBitsToFloat(1065353216);
                    o1 = api.android.animation.ObjectAnimator.ofFloat(self, o1, o2);
                    ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animator = o1;
                    l2 = 5400L;
                    ((api.android.animation.ObjectAnimator) o1).setDuration(l2);
                    o1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animator;
                    i2 = 0;
                    o2 = null;
                    ((api.android.animation.Animator) o1).setInterpolator(o2);
                    o1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animator;
                    i2 = -1;
                    ((api.android.animation.ValueAnimator) o1).setRepeatCount(i2);
                    o1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animator;
                    o2 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$1.$allocate();
                    ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$1) o2).$init(self);
                    ((api.android.animation.Animator) o1).addListener(o2);
                case 2:
                    o1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndAnimator;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.COMPLETE_END_FRACTION;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o0 = api.android.animation.ObjectAnimator.ofFloat(self, o1, o0);
                    ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndAnimator = o0;
                    l1 = 333L;
                    ((api.android.animation.ObjectAnimator) o0).setDuration(l1);
                    o0 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndAnimator;
                    o1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).interpolator;
                    ((api.android.animation.Animator) o0).setInterpolator(o1);
                    o0 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndAnimator;
                    o1 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$2.$allocate();
                    ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$2) o1).$init(self);
                    ((api.android.animation.Animator) o0).addListener(o1);
                case 4:
                    return;
            }
        }
    }

    /** maybeUpdateSegmentColors(I)V */
    public static void maybeUpdateSegmentColors(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 4;
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o2 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_FADE_IN_MS;
                    i2 = ((int[]) o2)[i1];
                    i3 = 333;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).getFractionInRange(arg1, i2, i3));
                    i3 = 0;
                    o3 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i3 < 0) { block = 5; continue; }
                case 3:
                    i3 = 0x3f800000;
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i3 > 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).indicatorColorIndexOffset;
                    i1 = i1 + arg1;
                    oA1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).baseSpec;
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) oA1).indicatorColors;
                    i3 = java.lang.reflect.Array.getLength(oA1);
                    i1 = i1 % i3;
                    i3 = i1 + 1;
                    i4 = java.lang.reflect.Array.getLength(oA1);
                    i3 = i3 % i4;
                    arg1 = ((int[]) oA1)[i1];
                    o1 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
                    i1 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o1).getAlpha();
                    arg1 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(arg1, i1);
                    o1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).baseSpec;
                    o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o1).indicatorColors;
                    i1 = ((int[]) o1)[i3];
                    o3 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
                    i3 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o3).getAlpha();
                    i1 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(i1, i3);
                    o3 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).interpolator;
                    i2 = Float.floatToRawIntBits(((api.androidx.interpolator.view.animation.FastOutSlowInInterpolator) o3).getInterpolation(Float.intBitsToFloat(i2)));
                    o3 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentColors;
                    o4 = api.com.google.android.material.animation.ArgbEvaluatorCompat.getInstance();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    oA1 = ((api.com.google.android.material.animation.ArgbEvaluatorCompat) o4).evaluate(Float.intBitsToFloat(i2), oA1, o1);
                    arg1 = ((api.java.lang.Integer) oA1).intValue();
                    ((int[]) o3)[i0] = arg1;
                    block = 6; continue;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** setCompleteEndFraction(F)V */
    public static void setCompleteEndFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndFraction = Float.intBitsToFloat(bits1);
        return;
    }

    /** updateSegmentPositions(I)V */
    public static void updateSegmentPositions(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentPositions;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animationFraction);
                    i2 = 0x44be0000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i4 = -1046478848;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    i4 = 0;
                    o4 = null;
                    ((float[]) o0)[i4] = Float.intBitsToFloat(i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i2 = 1;
                    ((float[]) o0)[i2] = Float.intBitsToFloat(i1);
                    i0 = i4;
                case 1:
                    i1 = 4;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_EXPAND_IN_MS;
                    i1 = ((int[]) o1)[i0];
                    i3 = 667;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).getFractionInRange(arg1, i1, i3));
                    o5 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentPositions;
                    i6 = Float.floatToRawIntBits(((float[]) o5)[i2]);
                    o7 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).interpolator;
                    i1 = Float.floatToRawIntBits(((api.androidx.interpolator.view.animation.FastOutSlowInInterpolator) o7).getInterpolation(Float.intBitsToFloat(i1)));
                    i7 = 0x437a0000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i1));
                    ((float[]) o5)[i2] = Float.intBitsToFloat(i6);
                    o1 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.DELAY_TO_COLLAPSE_IN_MS;
                    i1 = ((int[]) o1)[i0];
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).getFractionInRange(arg1, i1, i3));
                    o3 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentPositions;
                    i5 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    o6 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).interpolator;
                    i1 = Float.floatToRawIntBits(((api.androidx.interpolator.view.animation.FastOutSlowInInterpolator) o6).getInterpolation(Float.intBitsToFloat(i1)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i7));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i1));
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i5);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentPositions;
                    i0 = Float.floatToRawIntBits(((float[]) oA1)[i4]);
                    i1 = Float.floatToRawIntBits(((float[]) oA1)[i2]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndFraction);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                    ((float[]) oA1)[i4] = Float.intBitsToFloat(i0);
                    i3 = 0x43b40000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    ((float[]) oA1)[i4] = Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    ((float[]) oA1)[i2] = Float.intBitsToFloat(i1);
                    return;
            }
        }
    }

    /** cancelAnimatorImmediately()V */
    public static void cancelAnimatorImmediately(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.Animator) o0).cancel();
                case 2:
                    return;
            }
        }
    }

    /** invalidateSpecValues()V */
    public static void invalidateSpecValues(Object self) throws Throwable {
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).resetPropertiesForNewStart();
        return;
    }

    /** registerAnimatorsCompleteCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void registerAnimatorsCompleteCallback(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animatorCompleteCallback = arg1;
        return;
    }

    /** requestCancelAnimatorAfterCurrentCycle()V */
    public static void requestCancelAnimatorAfterCurrentCycle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndAnimator;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.android.animation.Animator) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isVisible();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndAnimator;
                    ((api.android.animation.ObjectAnimator) o0).start();
                    block = 6; continue;
                case 5:
                    ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).cancelAnimatorImmediately();
                case 6:
                    return;
            }
        }
    }

    /** resetPropertiesForNewStart()V */
    public static void resetPropertiesForNewStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).indicatorColorIndexOffset = i0;
        o1 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentColors;
        o2 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).baseSpec;
        o2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o2).indicatorColors;
        i2 = ((int[]) o2)[i0];
        o3 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
        i3 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o3).getAlpha();
        i2 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(i2, i3);
        ((int[]) o1)[i0] = i2;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).completeEndFraction = Float.intBitsToFloat(i0);
        return;
    }

    /** setAnimationFraction(F)V */
    public static void setAnimationFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        int i0 = 0;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animationFraction = Float.intBitsToFloat(bits1);
        i0 = 0x45a8c000;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        bits1 = (int) Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).updateSegmentPositions(bits1);
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).maybeUpdateSegmentColors(bits1);
        oA1 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
        ((api.android.graphics.drawable.Drawable) oA1).invalidateSelf();
        return;
    }

    /** startAnimator()V */
    public static void startAnimator(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).maybeInitializeAnimators();
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).resetPropertiesForNewStart();
        o0 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animator;
        ((api.android.animation.ObjectAnimator) o0).start();
        return;
    }

    /** unregisterAnimatorsCompleteCallback()V */
    public static void unregisterAnimatorsCompleteCallback(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate) self).animatorCompleteCallback = o0;
        return;
    }
}
