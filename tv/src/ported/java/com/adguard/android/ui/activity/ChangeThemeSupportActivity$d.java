package com.adguard.android.ui.activity;

/** ChangeThemeSupportActivity.kt */
public final class ChangeThemeSupportActivity$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.activity.ChangeThemeSupportActivity e;
    public final android.widget.ImageView i;

    public ChangeThemeSupportActivity$d(com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity, android.widget.ImageView imageView) {
        super(1);
        this.e = changeThemeSupportActivity;
        this.i = imageView;
    }

    public final void a(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity = this.e;
        android.widget.ImageView imageView = this.i;
        int value = view.getHeight();
        int value2 = -value;
        android.animation.ObjectAnimator objectAnimator = com.adguard.android.ui.activity.ChangeThemeSupportActivity.f(changeThemeSupportActivity, (android.view.View) imageView, value2);
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity2 = this.e;
        com.adguard.android.ui.activity.ChangeThemeSupportActivity$d$a item = new com.adguard.android.ui.activity.ChangeThemeSupportActivity$d$a(changeThemeSupportActivity2, view);
        ((android.animation.Animator) objectAnimator).addListener((android.animation.Animator.AnimatorListener) item);
        com.adguard.android.ui.activity.ChangeThemeSupportActivity changeThemeSupportActivity3 = this.e;
        com.adguard.android.ui.activity.ChangeThemeSupportActivity$d$b item2 = new com.adguard.android.ui.activity.ChangeThemeSupportActivity$d$b(changeThemeSupportActivity3);
        ((android.animation.Animator) objectAnimator).addListener((android.animation.Animator.AnimatorListener) item2);
        objectAnimator.start();
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        m6.E item = m6.E.a;
        return item;
    }
}
