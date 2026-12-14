package com.google.android.material.ripple;

/** RippleDrawableCompat.java */
final class RippleDrawableCompat$RippleDrawableCompatState extends android.graphics.drawable.Drawable.ConstantState {
    com.google.android.material.shape.MaterialShapeDrawable delegate;
    boolean shouldDrawDelegate;

    public RippleDrawableCompat$RippleDrawableCompatState(com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState rippleDrawableCompatState) {
        super();
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = rippleDrawableCompatState.delegate;
        android.graphics.drawable.Drawable.ConstantState constantState = materialShapeDrawable.getConstantState();
        android.graphics.drawable.Drawable drawable = constantState.newDrawable();
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = (com.google.android.material.shape.MaterialShapeDrawable) drawable;
        this.delegate = materialShapeDrawable2;
        boolean flag = rippleDrawableCompatState.shouldDrawDelegate;
        this.shouldDrawDelegate = flag;
    }

    public RippleDrawableCompat$RippleDrawableCompatState(com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable) {
        super();
        this.delegate = materialShapeDrawable;
        this.shouldDrawDelegate = false;
    }

    public int getChangingConfigurations() {
        return 0;
    }

    public android.graphics.drawable.Drawable newDrawable() {
        com.google.android.material.ripple.RippleDrawableCompat rippleDrawableCompat = this.newDrawableTyped();
        return rippleDrawableCompat;
    }

    public com.google.android.material.ripple.RippleDrawableCompat newDrawableTyped() {
        com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState rippleDrawableCompatState = new com.google.android.material.ripple.RippleDrawableCompat$RippleDrawableCompatState(this);
        return new com.google.android.material.ripple.RippleDrawableCompat(rippleDrawableCompatState, (com.google.android.material.ripple.RippleDrawableCompat$1) null);
    }
}
