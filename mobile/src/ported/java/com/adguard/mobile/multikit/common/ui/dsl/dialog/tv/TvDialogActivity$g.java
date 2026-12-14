package com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** Animator.kt */
public final class TvDialogActivity$g implements android.animation.Animator.AnimatorListener {
    public final t7.a a;

    public TvDialogActivity$g(t7.a item) {
        this.a = item;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {
        t7.a item = this.a;
        if (item == null) {
            return;
        }
        item.invoke();
    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {

    }
}
