package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
public class BaseTransientBottomBar$BehaviorDelegate {
    private com.google.android.material.snackbar.SnackbarManager$Callback managerCallback;

    public BaseTransientBottomBar$BehaviorDelegate(com.google.android.material.behavior.SwipeDismissBehavior swipeDismissBehavior) {
        swipeDismissBehavior.setStartAlphaSwipeDistance(0.10000000149011612f);
        swipeDismissBehavior.setEndAlphaSwipeDistance(0.6000000238418579f);
        swipeDismissBehavior.setSwipeDirection(0);
    }

    public boolean canSwipeDismissView(android.view.View view) {
        return view instanceof com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout;
    }

    public void onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
        int value = motionEvent.getActionMasked();
        if (value == 0) {
            float value2 = motionEvent.getX();
            int value3 = (int) value2;
            float value4 = motionEvent.getY();
            int value5 = (int) value4;
            boolean flag = coordinatorLayout.isPointInChildBounds(view, value3, value5);
            if (!flag) {
                return;
            }
            com.google.android.material.snackbar.SnackbarManager snackbarManager = com.google.android.material.snackbar.SnackbarManager.getInstance();
            com.google.android.material.snackbar.SnackbarManager$Callback callback = this.managerCallback;
            snackbarManager.pauseTimeout(callback);
            return;
        }
        if (value == 1) {
            com.google.android.material.snackbar.SnackbarManager snackbarManager2 = com.google.android.material.snackbar.SnackbarManager.getInstance();
            com.google.android.material.snackbar.SnackbarManager$Callback callback2 = this.managerCallback;
            snackbarManager2.restoreTimeoutIfPaused(callback2);
            return;
        }
        if (value == 3) {
            com.google.android.material.snackbar.SnackbarManager snackbarManager3 = com.google.android.material.snackbar.SnackbarManager.getInstance();
            com.google.android.material.snackbar.SnackbarManager$Callback callback3 = this.managerCallback;
            snackbarManager3.restoreTimeoutIfPaused(callback3);
            return;
        }
    }

    public void setBaseTransientBottomBar(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        com.google.android.material.snackbar.SnackbarManager$Callback callback = baseTransientBottomBar.managerCallback;
        this.managerCallback = callback;
    }
}
