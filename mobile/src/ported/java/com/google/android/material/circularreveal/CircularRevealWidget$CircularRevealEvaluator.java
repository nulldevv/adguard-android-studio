package com.google.android.material.circularreveal;

/** CircularRevealWidget.java */
public class CircularRevealWidget$CircularRevealEvaluator implements android.animation.TypeEvaluator {
    public static final android.animation.TypeEvaluator CIRCULAR_REVEAL;
    private final com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo;

    static {
        com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator circularRevealEvaluator = new com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator();
        CIRCULAR_REVEAL = circularRevealEvaluator;
    }

    public CircularRevealWidget$CircularRevealEvaluator() {
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo((com.google.android.material.circularreveal.CircularRevealWidget$1) null);
        this.revealInfo = revealInfo;
    }

    public com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo evaluate(float value, com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo, com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2) {
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo3 = this.revealInfo;
        float value2 = revealInfo.centerX;
        float value3 = revealInfo2.centerX;
        float value4 = com.google.android.material.math.MathUtils.lerp(value2, value3, value);
        float value5 = revealInfo.centerY;
        float value6 = revealInfo2.centerY;
        float value7 = com.google.android.material.math.MathUtils.lerp(value5, value6, value);
        float value8 = revealInfo.radius;
        float value9 = revealInfo2.radius;
        float value10 = com.google.android.material.math.MathUtils.lerp(value8, value9, value);
        revealInfo3.set(value4, value7, value10);
        return this.revealInfo;
    }

    public Object evaluate(float value, Object object, Object object2) {
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo = (com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) object;
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo2 = (com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) object2;
        com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo revealInfo3 = this.evaluate(value, revealInfo, revealInfo2);
        return revealInfo3;
    }
}
