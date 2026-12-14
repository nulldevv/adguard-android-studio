package com.google.android.material.appbar;

/** AppBarLayout.java */
class AppBarLayout$1 implements androidx.core.view.OnApplyWindowInsetsListener {
    final com.google.android.material.appbar.AppBarLayout this$0;

    public AppBarLayout$1(com.google.android.material.appbar.AppBarLayout appBarLayout) {
        this.this$0 = appBarLayout;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.google.android.material.appbar.AppBarLayout appBarLayout = this.this$0;
        return appBarLayout.onWindowInsetChanged(windowInsetsCompat);
    }
}
