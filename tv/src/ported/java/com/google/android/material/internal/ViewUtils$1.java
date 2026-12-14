package com.google.android.material.internal;

/** ViewUtils.java */
class ViewUtils$1 implements Runnable {
    final android.view.View val$view;

    public ViewUtils$1(android.view.View view) {
        this.val$view = view;
    }

    public void run() {
        android.view.View view = this.val$view;
        android.content.Context context = view.getContext();
        Object object = context.getSystemService("input_method");
        android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) object;
        android.view.View view2 = this.val$view;
        inputMethodManager.showSoftInput(view2, 1);
    }
}
