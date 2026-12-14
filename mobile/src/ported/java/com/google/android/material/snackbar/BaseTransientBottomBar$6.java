package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$6 implements Runnable {
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$6(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void run() {
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
        baseTransientBottomBar.onViewHidden(3);
    }
}
