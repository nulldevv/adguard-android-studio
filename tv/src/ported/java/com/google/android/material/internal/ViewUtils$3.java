package com.google.android.material.internal;

/** ViewUtils.java */
class ViewUtils$3 implements androidx.core.view.OnApplyWindowInsetsListener {
    final com.google.android.material.internal.ViewUtils$RelativePadding val$initialPadding;
    final com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener val$listener;

    public ViewUtils$3(com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener, com.google.android.material.internal.ViewUtils$RelativePadding relativePadding) {
        this.val$listener = onApplyWindowInsetsListener;
        this.val$initialPadding = relativePadding;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.val$listener;
        com.google.android.material.internal.ViewUtils$RelativePadding relativePadding = this.val$initialPadding;
        com.google.android.material.internal.ViewUtils$RelativePadding relativePadding2 = new com.google.android.material.internal.ViewUtils$RelativePadding(relativePadding);
        return onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsetsCompat, relativePadding2);
    }
}
