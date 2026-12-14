package com.google.android.material.transition.platform;

/** R8$$SyntheticClass */
public final class a implements com.google.android.material.shape.ShapeAppearanceModel$CornerSizeUnaryOperator {
    public final android.graphics.RectF a;

    public a(android.graphics.RectF rectF) {
        this.a = rectF;
    }

    public final com.google.android.material.shape.CornerSize apply(com.google.android.material.shape.CornerSize cornerSize) {
        android.graphics.RectF rectF = this.a;
        return com.google.android.material.transition.platform.TransitionUtils.a(rectF, cornerSize);
    }
}
