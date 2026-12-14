package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** Animator.kt */
public final class TvDialogActivity$h implements android.animation.Animator.AnimatorListener {
    public final B6.a a;

    public TvDialogActivity$h(B6.a item) {
        this.a = item;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {

    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {
        B6.a item = this.a;
        if (item == null) {
            return;
        }
        item.invoke();
    }
}
