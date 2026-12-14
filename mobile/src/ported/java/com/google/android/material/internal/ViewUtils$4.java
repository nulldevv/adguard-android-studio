package com.google.android.material.internal;

/** ViewUtils.java */
class ViewUtils$4 implements android.view.View.OnAttachStateChangeListener {
    public ViewUtils$4() {}

    public void onViewAttachedToWindow(android.view.View view) {
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
        androidx.core.view.ViewCompat.requestApplyInsets(view);
    }

    public void onViewDetachedFromWindow(android.view.View view) {

    }
}
