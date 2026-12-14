package com.adguard.android.ui.activity;

/** Animator.kt */
public final class ChangeThemeSupportActivity$e$a implements android.animation.Animator.AnimatorListener {
    public final com.adguard.android.ui.activity.ChangeThemeSupportActivity a;
    public final android.view.View b;

    public ChangeThemeSupportActivity$e$a(com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity, android.view.View view) {
        this.a = changeThemeSupportActivity;
        this.b = view;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {

    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity = this.a;
        android.view.View view = this.b;
        int value = view.getHeight();
        android.animation.ObjectAnimator objectAnimator = com.adguard.android.ui.activity.ChangeThemeSupportActivity.f(changeThemeSupportActivity, view, value);
        objectAnimator.start();
    }
}
