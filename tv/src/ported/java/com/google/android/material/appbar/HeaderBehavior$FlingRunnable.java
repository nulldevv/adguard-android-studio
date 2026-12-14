package com.google.android.material.appbar;

/** HeaderBehavior.java */
class HeaderBehavior$FlingRunnable implements Runnable {
    private final android.view.View layout;
    private final androidx.coordinatorlayout.widget.CoordinatorLayout parent;
    final com.google.android.material.appbar.HeaderBehavior this$0;

    public HeaderBehavior$FlingRunnable(com.google.android.material.appbar.HeaderBehavior headerBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
        this.this$0 = headerBehavior;
        this.parent = coordinatorLayout;
        this.layout = view;
    }

    public void run() {
        android.view.View view = this.layout;
        if (view == null) {
            return;
        }
        com.google.android.material.appbar.HeaderBehavior headerBehavior = this.this$0;
        android.widget.OverScroller overScroller = headerBehavior.scroller;
        if (overScroller == null) {
            return;
        }
        boolean flag = overScroller.computeScrollOffset();
        if (!flag) {
            com.google.android.material.appbar.HeaderBehavior headerBehavior2 = this.this$0;
            androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = this.parent;
            android.view.View view2 = this.layout;
            headerBehavior2.onFlingFinished(coordinatorLayout, view2);
            return;
        }
        com.google.android.material.appbar.HeaderBehavior headerBehavior3 = this.this$0;
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout2 = this.parent;
        android.view.View view3 = this.layout;
        android.widget.OverScroller overScroller2 = headerBehavior3.scroller;
        int value = overScroller2.getCurrY();
        headerBehavior3.setHeaderTopBottomOffset(coordinatorLayout2, view3, value);
        android.view.View view4 = this.layout;
        androidx.core.view.ViewCompat.postOnAnimation(view4, (Runnable) this);
    }
}
