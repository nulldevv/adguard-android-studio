package com.adguard.mobile.multikit.common.ui.behavior.dialog;

/** BottomDialogBehavior.kt */
public final class BottomDialogBehavior$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;

    public BottomDialogBehavior$d(android.view.View view) {
        super(1);
        this.e = view;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        android.view.View view = this.e;
        int value = view.getMeasuredHeight();
        float value2 = (float) value;
        view.setTranslationY(value2);
        android.view.View view2 = this.e;
        android.view.ViewPropertyAnimator viewPropertyAnimator = view2.animate();
        android.view.ViewPropertyAnimator viewPropertyAnimator2 = viewPropertyAnimator.setStartDelay(200L);
        android.view.ViewPropertyAnimator viewPropertyAnimator3 = viewPropertyAnimator2.setDuration(300L);
        android.view.ViewPropertyAnimator viewPropertyAnimator4 = viewPropertyAnimator3.translationY(0.0f);
        viewPropertyAnimator4.start();
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
