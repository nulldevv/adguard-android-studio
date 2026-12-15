package lowered.com.google.android.material.progressindicator;

/** LinearIndeterminateDisjointAnimatorDelegate.java (com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) */
public final class LinearIndeterminateDisjointAnimatorDelegate {
    /** Landroid/util/Property; */
    public static Object ANIMATION_FRACTION;
    /** [I */
    public static int[] DELAY_TO_MOVE_SEGMENT_ENDS;
    /** [I */
    public static int[] DURATION_TO_MOVE_SEGMENT_ENDS;
    public static final int TOTAL_DURATION_IN_MS = 1800;
    public float animationFraction;
    /** Landroid/animation/ObjectAnimator; */
    public Object animator;
    /** Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback; */
    public Object animatorCompleteCallback;
    /** Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public Object baseSpec;
    /** Landroid/animation/ObjectAnimator; */
    public Object completeEndAnimator;
    public boolean dirtyColors;
    public int indicatorColorIndex;
    /** [Landroid/view/animation/Interpolator; */
    public Object[] interpolatorArray;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = 850;
        i1 = 750;
        i2 = 533;
        i3 = 567;
        o0 = new int[] {i2, i3, i0, i1};
        api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.DURATION_TO_MOVE_SEGMENT_ENDS = o0;
        i0 = 333;
        i1 = 0;
        o1 = null;
        i2 = 1267;
        i3 = 1000;
        o0 = new int[] {i2, i3, i0, i1};
        api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.DELAY_TO_MOVE_SEGMENT_ENDS = o0;
        o0 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$3.$allocate();
        o1 = api.java.lang.Float.class;
        o2 = "animationFraction";
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$3) o0).$init(o1, o2);
        api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.ANIMATION_FRACTION = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        i0 = 2;
        ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).$init(i0);
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).indicatorColorIndex = i1;
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animatorCompleteCallback = o2;
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).baseSpec = arg2;
        iA2 = api.com.google.android.material.R$anim.linear_indeterminate_line1_head_interpolator;
        arg2 = api.androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator(arg1, iA2);
        i2 = api.com.google.android.material.R$anim.linear_indeterminate_line1_tail_interpolator;
        o2 = api.androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator(arg1, i2);
        i3 = api.com.google.android.material.R$anim.linear_indeterminate_line2_head_interpolator;
        o3 = api.androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator(arg1, i3);
        i4 = api.com.google.android.material.R$anim.linear_indeterminate_line2_tail_interpolator;
        arg1 = api.androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator(arg1, i4);
        i4 = 4;
        o4 = new api.android.view.animation.Interpolator[i4];
        ((Object[]) o4)[i1] = arg2;
        iA2 = 1;
        ((Object[]) o4)[iA2] = o2;
        ((Object[]) o4)[i0] = o3;
        iA2 = 3;
        ((Object[]) o4)[iA2] = arg1;
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).interpolatorArray = o4;
        return;
    }

    /** access$000(Lcom/google/android/material/progressindicator/LinearIndeterminateDisjointAnimatorDelegate;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) arg1).indicatorColorIndex;
        return iA0;
    }

    /** access$002(Lcom/google/android/material/progressindicator/LinearIndeterminateDisjointAnimatorDelegate;I)I */
    public static int access$002(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) arg1).indicatorColorIndex = arg2;
        return arg2;
    }

    /** access$100(Lcom/google/android/material/progressindicator/LinearIndeterminateDisjointAnimatorDelegate;)Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) arg1).baseSpec;
        return arg1;
    }

    /** access$202(Lcom/google/android/material/progressindicator/LinearIndeterminateDisjointAnimatorDelegate;Z)Z */
    public static int access$202(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) arg1).dirtyColors = arg2;
        return arg2;
    }

    /** access$300(Lcom/google/android/material/progressindicator/LinearIndeterminateDisjointAnimatorDelegate;)F */
    public static float access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) arg1).getAnimationFraction());
        return Float.intBitsToFloat(iA0);
    }

    /** getAnimationFraction()F */
    public static float getAnimationFraction(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animationFraction);
        return Float.intBitsToFloat(i0);
    }

    /** maybeInitializeAnimators()V */
    public static void maybeInitializeAnimators(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animator;
                    i1 = 0;
                    o1 = null;
                    l2 = 1800L;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.ANIMATION_FRACTION;
                    i4 = 2;
                    o4 = new float[i4];
                    ((float[]) o4)[0] = Float.intBitsToFloat(0);
                    ((float[]) o4)[1] = Float.intBitsToFloat(1065353216);
                    o0 = api.android.animation.ObjectAnimator.ofFloat(self, o0, o4);
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animator = o0;
                    ((api.android.animation.ObjectAnimator) o0).setDuration(l2);
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animator;
                    ((api.android.animation.Animator) o0).setInterpolator(o1);
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animator;
                    i4 = -1;
                    ((api.android.animation.ValueAnimator) o0).setRepeatCount(i4);
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animator;
                    o4 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$1.$allocate();
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$1) o4).$init(self);
                    ((api.android.animation.Animator) o0).addListener(o4);
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).completeEndAnimator;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.ANIMATION_FRACTION;
                    i4 = 1;
                    o4 = new float[i4];
                    i5 = 0x3f800000;
                    i6 = 0;
                    o6 = null;
                    ((float[]) o4)[i6] = Float.intBitsToFloat(i5);
                    o0 = api.android.animation.ObjectAnimator.ofFloat(self, o0, o4);
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).completeEndAnimator = o0;
                    ((api.android.animation.ObjectAnimator) o0).setDuration(l2);
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).completeEndAnimator;
                    ((api.android.animation.Animator) o0).setInterpolator(o1);
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).completeEndAnimator;
                    o1 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$2.$allocate();
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$2) o1).$init(self);
                    ((api.android.animation.Animator) o0).addListener(o1);
                case 4:
                    return;
            }
        }
    }

    /** maybeUpdateSegmentColors()V */
    public static void maybeUpdateSegmentColors(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).dirtyColors;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentColors;
                    o1 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).baseSpec;
                    o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o1).indicatorColors;
                    i2 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).indicatorColorIndex;
                    i1 = ((int[]) o1)[i2];
                    o2 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
                    i2 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o2).getAlpha();
                    i1 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(i1, i2);
                    api.java.util.Arrays.fill$2(o0, i1);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).dirtyColors = i0;
                case 2:
                    return;
            }
        }
    }

    /** updateSegmentPositions(I)V */
    public static void updateSegmentPositions(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 4;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.DELAY_TO_MOVE_SEGMENT_ENDS;
                    i1 = ((int[]) o1)[i0];
                    o2 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.DURATION_TO_MOVE_SEGMENT_ENDS;
                    i2 = ((int[]) o2)[i0];
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).getFractionInRange(arg1, i1, i2));
                    o2 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).interpolatorArray;
                    o2 = ((Object[]) o2)[i0];
                    i1 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o2).getInterpolation(Float.intBitsToFloat(i1)));
                    o2 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentPositions;
                    i3 = 0x3f800000;
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1)));
                    i3 = 0;
                    o3 = null;
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1)));
                    ((float[]) o2)[i0] = Float.intBitsToFloat(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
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
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animator;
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
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).resetPropertiesForNewStart();
        return;
    }

    /** registerAnimatorsCompleteCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void registerAnimatorsCompleteCallback(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animatorCompleteCallback = arg1;
        return;
    }

    /** requestCancelAnimatorAfterCurrentCycle()V */
    public static void requestCancelAnimatorAfterCurrentCycle(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).completeEndAnimator;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.animation.Animator) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).cancelAnimatorImmediately();
                    o0 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isVisible();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).completeEndAnimator;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animationFraction);
                    i2 = 0x3f800000;
                    i3 = 2;
                    o3 = new float[i3];
                    i4 = 0;
                    o4 = null;
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i1);
                    i1 = 1;
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i2);
                    ((api.android.animation.ObjectAnimator) o0).setFloatValues(o3);
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).completeEndAnimator;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animationFraction);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    i1 = 0x44e10000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
                    l1 = (long) Float.intBitsToFloat(i2);
                    ((api.android.animation.ObjectAnimator) o0).setDuration(l1);
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).completeEndAnimator;
                    ((api.android.animation.ObjectAnimator) o0).start();
                case 5:
                    return;
            }
        }
    }

    /** resetPropertiesForNewStart()V */
    public static void resetPropertiesForNewStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).indicatorColorIndex = i0;
        o1 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).baseSpec;
        o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o1).indicatorColors;
        i1 = ((int[]) o1)[i0];
        o2 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
        i2 = ((api.com.google.android.material.progressindicator.IndeterminateDrawable) o2).getAlpha();
        i1 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(i1, i2);
        o2 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).segmentColors;
        ((int[]) o2)[i0] = i1;
        i0 = 1;
        ((int[]) o2)[i0] = i1;
        return;
    }

    /** setAnimationFraction(F)V */
    public static void setAnimationFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        int i0 = 0;
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animationFraction = Float.intBitsToFloat(bits1);
        i0 = 0x44e10000;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        bits1 = (int) Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).updateSegmentPositions(bits1);
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).maybeUpdateSegmentColors();
        oA1 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) self).drawable;
        ((api.android.graphics.drawable.Drawable) oA1).invalidateSelf();
        return;
    }

    /** startAnimator()V */
    public static void startAnimator(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).maybeInitializeAnimators();
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).resetPropertiesForNewStart();
        o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animator;
        ((api.android.animation.ObjectAnimator) o0).start();
        return;
    }

    /** unregisterAnimatorsCompleteCallback()V */
    public static void unregisterAnimatorsCompleteCallback(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) self).animatorCompleteCallback = o0;
        return;
    }
}
