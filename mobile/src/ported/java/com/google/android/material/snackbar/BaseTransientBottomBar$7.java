package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$7 implements com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener {
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$7(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void onDismiss(android.view.View view) {
        android.view.ViewParent viewParent = view.getParent();
        if (viewParent == null) {
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
            baseTransientBottomBar.dispatchDismiss(0);
            return;
        }
        view.setVisibility(8);
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = this.this$0;
        baseTransientBottomBar2.dispatchDismiss(0);
    }

    public void onDragStateChanged(int value) {
        if (value == 0) {
            com.google.android.material.snackbar.SnackbarManager snackbarManager = com.google.android.material.snackbar.SnackbarManager.getInstance();
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
            com.google.android.material.snackbar.SnackbarManager$Callback callback = baseTransientBottomBar.managerCallback;
            snackbarManager.restoreTimeoutIfPaused(callback);
            return;
        }
        if (value == 1) {
            com.google.android.material.snackbar.SnackbarManager snackbarManager2 = com.google.android.material.snackbar.SnackbarManager.getInstance();
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = this.this$0;
            com.google.android.material.snackbar.SnackbarManager$Callback callback2 = baseTransientBottomBar2.managerCallback;
            snackbarManager2.pauseTimeout(callback2);
            return;
        }
        if (value == 2) {
            com.google.android.material.snackbar.SnackbarManager snackbarManager3 = com.google.android.material.snackbar.SnackbarManager.getInstance();
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar3 = this.this$0;
            com.google.android.material.snackbar.SnackbarManager$Callback callback3 = baseTransientBottomBar3.managerCallback;
            snackbarManager3.pauseTimeout(callback3);
            return;
        }
    }
}
