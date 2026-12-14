package com.google.android.material.card;

/** R8$$SyntheticClass */
public final class a implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final com.google.android.material.card.MaterialCardViewHelper a;

    public a(com.google.android.material.card.MaterialCardViewHelper materialCardViewHelper) {
        this.a = materialCardViewHelper;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        com.google.android.material.card.MaterialCardViewHelper materialCardViewHelper = this.a;
        com.google.android.material.card.MaterialCardViewHelper.a(materialCardViewHelper, valueAnimator);
    }
}
