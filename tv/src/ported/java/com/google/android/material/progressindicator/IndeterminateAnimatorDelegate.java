package com.google.android.material.progressindicator;

/** IndeterminateAnimatorDelegate.java */
abstract class IndeterminateAnimatorDelegate {
    protected com.google.android.material.progressindicator.IndeterminateDrawable drawable;
    protected final int[] segmentColors;
    protected final float[] segmentPositions;

    public IndeterminateAnimatorDelegate(int value) {
        int value2 = (value * 2);
        float[] array = new float[value2];
        this.segmentPositions = array;
        int[] array2 = new int[value];
        this.segmentColors = array2;
    }

    public abstract void cancelAnimatorImmediately();

    public float getFractionInRange(int value, int value2, int value3) {
        int value4 = (value - value2);
        float value5 = (float) value4;
        float value6 = (float) value3;
        return (value5 / value6);
    }

    public abstract void invalidateSpecValues();

    public abstract void registerAnimatorsCompleteCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback animationCallback);

    public void registerDrawable(com.google.android.material.progressindicator.IndeterminateDrawable indeterminateDrawable) {
        this.drawable = indeterminateDrawable;
    }

    public abstract void requestCancelAnimatorAfterCurrentCycle();

    public abstract void startAnimator();

    public abstract void unregisterAnimatorsCompleteCallback();
}
