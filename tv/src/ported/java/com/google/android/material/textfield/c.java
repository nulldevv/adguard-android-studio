package com.google.android.material.textfield;

/** R8$$SyntheticClass */
public final class c implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.textfield.ClearTextEndIconDelegate a;

    public c(com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate) {
        this.a = clearTextEndIconDelegate;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate = this.a;
        com.google.android.material.textfield.ClearTextEndIconDelegate.c(clearTextEndIconDelegate, valueAnimator);
    }
}
