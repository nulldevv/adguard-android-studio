package com.google.android.material.transition.platform;

/** TransitionUtils.java */
class TransitionUtils$1 implements com.google.android.material.transition.platform.TransitionUtils$CornerSizeBinaryOperator {
    final android.graphics.RectF val$endBounds;
    final float val$endFraction;
    final float val$fraction;
    final android.graphics.RectF val$startBounds;
    final float val$startFraction;

    public TransitionUtils$1(android.graphics.RectF rectF, android.graphics.RectF rectF2, float value, float value2, float value3) {
        this.val$startBounds = rectF;
        this.val$endBounds = rectF2;
        this.val$startFraction = value;
        this.val$endFraction = value2;
        this.val$fraction = value3;
    }

    public com.google.android.material.shape.CornerSize apply(com.google.android.material.shape.CornerSize cornerSize, com.google.android.material.shape.CornerSize cornerSize2) {
        android.graphics.RectF rectF = this.val$startBounds;
        float value = cornerSize.getCornerSize(rectF);
        android.graphics.RectF rectF2 = this.val$endBounds;
        float value2 = cornerSize2.getCornerSize(rectF2);
        float value3 = this.val$startFraction;
        float value4 = this.val$endFraction;
        float value5 = this.val$fraction;
        float value6 = com.google.android.material.transition.platform.TransitionUtils.lerp(value, value2, value3, value4, value5);
        com.google.android.material.shape.AbsoluteCornerSize absoluteCornerSize = new com.google.android.material.shape.AbsoluteCornerSize(value6);
        return absoluteCornerSize;
    }
}
