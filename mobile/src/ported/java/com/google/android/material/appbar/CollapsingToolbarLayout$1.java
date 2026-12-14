package com.google.android.material.appbar;

/** CollapsingToolbarLayout.java */
class CollapsingToolbarLayout$1 implements androidx.core.view.OnApplyWindowInsetsListener {
    final com.google.android.material.appbar.CollapsingToolbarLayout this$0;

    public CollapsingToolbarLayout$1(com.google.android.material.appbar.CollapsingToolbarLayout collapsingToolbarLayout) {
        this.this$0 = collapsingToolbarLayout;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.google.android.material.appbar.CollapsingToolbarLayout collapsingToolbarLayout = this.this$0;
        return collapsingToolbarLayout.onWindowInsetChanged(windowInsetsCompat);
    }
}
