package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$3 implements androidx.core.view.OnApplyWindowInsetsListener {
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$3(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
        int value = windowInsetsCompat.getSystemWindowInsetBottom();
        com.google.android.material.snackbar.BaseTransientBottomBar.access$602(baseTransientBottomBar, value);
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = this.this$0;
        int value2 = windowInsetsCompat.getSystemWindowInsetLeft();
        com.google.android.material.snackbar.BaseTransientBottomBar.access$702(baseTransientBottomBar2, value2);
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar3 = this.this$0;
        int value3 = windowInsetsCompat.getSystemWindowInsetRight();
        com.google.android.material.snackbar.BaseTransientBottomBar.access$802(baseTransientBottomBar3, value3);
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar4 = this.this$0;
        com.google.android.material.snackbar.BaseTransientBottomBar.access$900(baseTransientBottomBar4);
        return windowInsetsCompat;
    }
}
