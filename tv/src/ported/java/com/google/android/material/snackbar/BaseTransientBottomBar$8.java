package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$8 implements Runnable {
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$8(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void run() {
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout = baseTransientBottomBar.view;
        if (snackbarBaseLayout != null) {
            android.view.ViewParent viewParent = ((android.view.View) snackbarBaseLayout).getParent();
            if (viewParent == null) {
                com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = this.this$0;
                com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout2 = baseTransientBottomBar2.view;
                int value = snackbarBaseLayout2.getAnimationMode();
                if (value != 1) {
                    com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar3 = this.this$0;
                    com.google.android.material.snackbar.BaseTransientBottomBar.access$1300(baseTransientBottomBar3);
                    return;
                }
                com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar4 = this.this$0;
                com.google.android.material.snackbar.BaseTransientBottomBar.access$1200(baseTransientBottomBar4);
                return;
            }
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar5 = this.this$0;
            com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout3 = baseTransientBottomBar5.view;
            ((android.view.View) snackbarBaseLayout3).setVisibility(0);
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar6 = this.this$0;
            com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout snackbarBaseLayout4 = baseTransientBottomBar6.view;
            int value2 = snackbarBaseLayout4.getAnimationMode();
            if (value2 != 1) {
                com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar7 = this.this$0;
                com.google.android.material.snackbar.BaseTransientBottomBar.access$1300(baseTransientBottomBar7);
                return;
            }
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar8 = this.this$0;
            com.google.android.material.snackbar.BaseTransientBottomBar.access$1200(baseTransientBottomBar8);
            return;
        }
    }
}
