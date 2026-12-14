package com.adguard.android.ui.activity;

/** Animator.kt */
public final class ChangeThemeSupportActivity$d$b implements android.animation.Animator.AnimatorListener {
    public final com.adguard.android.ui.activity.ChangeThemeSupportActivity a;

    public ChangeThemeSupportActivity$d$b(com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity) {
        this.a = changeThemeSupportActivity;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity = this.a;
        changeThemeSupportActivity.finish();
    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {

    }
}
