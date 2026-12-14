package com.google.android.material.progressindicator;

/** LinearIndeterminateContiguousAnimatorDelegate.java */
final class LinearIndeterminateContiguousAnimatorDelegate extends com.google.android.material.progressindicator.IndeterminateAnimatorDelegate {
    private static final android.util.Property ANIMATION_FRACTION;
    private static final int DURATION_PER_CYCLE_IN_MS = 333;
    private static final int TOTAL_DURATION_IN_MS = 667;
    private float animationFraction;
    private android.animation.ObjectAnimator animator;
    private final com.google.android.material.progressindicator.BaseProgressIndicatorSpec baseSpec;
    private boolean dirtyColors;
    private androidx.interpolator.view.animation.FastOutSlowInInterpolator interpolator;
    private int newIndicatorColorIndex;

    static {
        Class type = Float.class;
        com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$2 item = new com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$2(type, "animationFraction");
        ANIMATION_FRACTION = item;
    }

    public LinearIndeterminateContiguousAnimatorDelegate(com.google.android.material.progressindicator.LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.newIndicatorColorIndex = 1;
        this.baseSpec = linearProgressIndicatorSpec;
        androidx.interpolator.view.animation.FastOutSlowInInterpolator fastOutSlowInInterpolator = new androidx.interpolator.view.animation.FastOutSlowInInterpolator();
        this.interpolator = fastOutSlowInInterpolator;
    }

    public static int access$000(com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate) {
        return linearIndeterminateContiguousAnimatorDelegate.newIndicatorColorIndex;
    }

    public static int access$002(com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate, int value) {
        linearIndeterminateContiguousAnimatorDelegate.newIndicatorColorIndex = value;
        return value;
    }

    public static com.google.android.material.progressindicator.BaseProgressIndicatorSpec access$100(com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate) {
        return linearIndeterminateContiguousAnimatorDelegate.baseSpec;
    }

    public static boolean access$202(com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate, boolean flag) {
        linearIndeterminateContiguousAnimatorDelegate.dirtyColors = flag;
        return flag;
    }

    public static float access$300(com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate) {
        return linearIndeterminateContiguousAnimatorDelegate.getAnimationFraction();
    }

    private float getAnimationFraction() {
        return this.animationFraction;
    }

    private void maybeInitializeAnimators() {
        android.animation.ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            return;
        }
        android.util.Property property = com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.ANIMATION_FRACTION;
        float[] array = new float[2];
        array[0] = 0.0f;
        array[1] = 1.0f;
        android.animation.ObjectAnimator objectAnimator2 = android.animation.ObjectAnimator.ofFloat((Object) this, property, array);
        this.animator = objectAnimator2;
        objectAnimator2.setDuration(333L);
        android.animation.ObjectAnimator objectAnimator3 = this.animator;
        ((android.animation.Animator) objectAnimator3).setInterpolator((android.animation.TimeInterpolator) null);
        android.animation.ObjectAnimator objectAnimator4 = this.animator;
        ((android.animation.ValueAnimator) objectAnimator4).setRepeatCount(-1);
        android.animation.ObjectAnimator objectAnimator5 = this.animator;
        com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$1 item = new com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$1(this);
        ((android.animation.Animator) objectAnimator5).addListener((android.animation.Animator.AnimatorListener) item);
    }

    private void maybeUpdateSegmentColors() {
        boolean flag = this.dirtyColors;
        if (!flag) {
            return;
        }
        float[] array = this.segmentPositions;
        float value = array[3];
        int value2 = (value == 1.0f ? 0 : value < 1.0f ? -1 : 1);
        if (value2 >= 0) {
            return;
        }
        int[] array2 = this.segmentColors;
        int value3 = array2[1];
        array2[2] = value3;
        int value4 = array2[0];
        array2[1] = value4;
        com.google.android.material.progressindicator.BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
        int[] array3 = baseProgressIndicatorSpec.indicatorColors;
        int value5 = this.newIndicatorColorIndex;
        int value6 = array3[value5];
        com.google.android.material.progressindicator.IndeterminateDrawable indeterminateDrawable = this.drawable;
        int value7 = indeterminateDrawable.getAlpha();
        int value8 = com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(value6, value7);
        array2[0] = value8;
        this.dirtyColors = false;
    }

    private void updateSegmentPositions(int value) {
        float[] array = this.segmentPositions;
        array[0] = 0.0f;
        float value2 = this.getFractionInRange(value, 0, 667);
        float[] array2 = this.segmentPositions;
        androidx.interpolator.view.animation.FastOutSlowInInterpolator fastOutSlowInInterpolator = this.interpolator;
        float value3 = fastOutSlowInInterpolator.getInterpolation(value2);
        array2[2] = value3;
        array2[1] = value3;
        float value4 = (value2 + 0.4992503821849823f);
        float[] array3 = this.segmentPositions;
        androidx.interpolator.view.animation.FastOutSlowInInterpolator fastOutSlowInInterpolator2 = this.interpolator;
        float value5 = fastOutSlowInInterpolator2.getInterpolation(value4);
        array3[4] = value5;
        array3[3] = value5;
        float[] array4 = this.segmentPositions;
        array4[5] = 1.0f;
    }

    public void cancelAnimatorImmediately() {
        android.animation.ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator == null) {
            return;
        }
        ((android.animation.Animator) objectAnimator).cancel();
    }

    public void invalidateSpecValues() {
        this.resetPropertiesForNewStart();
    }

    public void registerAnimatorsCompleteCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback animationCallback) {

    }

    public void requestCancelAnimatorAfterCurrentCycle() {

    }

    public void resetPropertiesForNewStart() {
        this.dirtyColors = true;
        this.newIndicatorColorIndex = 1;
        int[] array = this.segmentColors;
        com.google.android.material.progressindicator.BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
        int[] array2 = baseProgressIndicatorSpec.indicatorColors;
        int value = array2[0];
        com.google.android.material.progressindicator.IndeterminateDrawable indeterminateDrawable = this.drawable;
        int value2 = indeterminateDrawable.getAlpha();
        int value3 = com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(value, value2);
        java.util.Arrays.fill(array, value3);
    }

    public void setAnimationFraction(float value) {
        this.animationFraction = value;
        float value2 = (value * 333.0f);
        int value3 = (int) value2;
        this.updateSegmentPositions(value3);
        this.maybeUpdateSegmentColors();
        com.google.android.material.progressindicator.IndeterminateDrawable indeterminateDrawable = this.drawable;
        ((android.graphics.drawable.Drawable) indeterminateDrawable).invalidateSelf();
    }

    public void startAnimator() {
        this.maybeInitializeAnimators();
        this.resetPropertiesForNewStart();
        android.animation.ObjectAnimator objectAnimator = this.animator;
        objectAnimator.start();
    }

    public void unregisterAnimatorsCompleteCallback() {

    }
}
