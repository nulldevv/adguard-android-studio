package com.google.android.material.timepicker;

/** R8$$SyntheticClass */
public final class a implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.timepicker.ClockHandView a;

    public a(com.google.android.material.timepicker.ClockHandView clockHandView) {
        this.a = clockHandView;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.timepicker.ClockHandView clockHandView = this.a;
        com.google.android.material.timepicker.ClockHandView.a(clockHandView, valueAnimator);
    }
}
