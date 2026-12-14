package com.google.android.material.behavior;

/** SwipeDismissBehavior.java */
class SwipeDismissBehavior$SettleRunnable implements Runnable {
    private final boolean dismiss;
    final com.google.android.material.behavior.SwipeDismissBehavior this$0;
    private final android.view.View view;

    public SwipeDismissBehavior$SettleRunnable(com.google.android.material.behavior.SwipeDismissBehavior swipeDismissBehavior, android.view.View view, boolean flag) {
        this.this$0 = swipeDismissBehavior;
        this.view = view;
        this.dismiss = flag;
    }

    public void run() {
        com.google.android.material.behavior.SwipeDismissBehavior swipeDismissBehavior = this.this$0;
        androidx.customview.widget.ViewDragHelper viewDragHelper = swipeDismissBehavior.viewDragHelper;
        if (viewDragHelper == null) {
            boolean flag = this.dismiss;
            if (!flag) {
                return;
            }
            com.google.android.material.behavior.SwipeDismissBehavior swipeDismissBehavior2 = this.this$0;
            com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener onDismissListener = swipeDismissBehavior2.listener;
            if (onDismissListener == null) {
                return;
            }
            android.view.View view2 = this.view;
            onDismissListener.onDismiss(view2);
            return;
        }
        boolean flag2 = viewDragHelper.continueSettling(true);
        if (!flag2) {
            boolean flag3 = this.dismiss;
            if (!flag3) {
                return;
            }
            com.google.android.material.behavior.SwipeDismissBehavior swipeDismissBehavior3 = this.this$0;
            com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener onDismissListener2 = swipeDismissBehavior3.listener;
            if (onDismissListener2 == null) {
                return;
            }
            android.view.View view3 = this.view;
            onDismissListener2.onDismiss(view3);
            return;
        }
        android.view.View view4 = this.view;
        androidx.core.view.ViewCompat.postOnAnimation(view4, (Runnable) this);
    }
}
