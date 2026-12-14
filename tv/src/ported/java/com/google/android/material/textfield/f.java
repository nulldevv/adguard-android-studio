package com.google.android.material.textfield;

/** R8$$SyntheticClass */
public final class f implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.textfield.DropdownMenuEndIconDelegate a;

    public f(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        this.a = dropdownMenuEndIconDelegate;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = this.a;
        com.google.android.material.textfield.DropdownMenuEndIconDelegate.c(dropdownMenuEndIconDelegate, valueAnimator);
    }
}
