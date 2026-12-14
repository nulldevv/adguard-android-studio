package com.google.android.material.appbar;

/** AppBarLayout.java */
class AppBarLayout$BaseBehavior$3 implements androidx.core.view.accessibility.AccessibilityViewCommand {
    final com.google.android.material.appbar.AppBarLayout$BaseBehavior this$0;
    final com.google.android.material.appbar.AppBarLayout val$appBarLayout;
    final androidx.coordinatorlayout.widget.CoordinatorLayout val$coordinatorLayout;
    final int val$dy;
    final android.view.View val$scrollingView;

    public AppBarLayout$BaseBehavior$3(com.google.android.material.appbar.AppBarLayout$BaseBehavior baseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, com.google.android.material.appbar.AppBarLayout appBarLayout, android.view.View view, int value) {
        this.this$0 = baseBehavior;
        this.val$coordinatorLayout = coordinatorLayout;
        this.val$appBarLayout = appBarLayout;
        this.val$scrollingView = view;
        this.val$dy = value;
    }

    public boolean perform(android.view.View view, androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments commandArguments) {
        com.google.android.material.appbar.AppBarLayout$BaseBehavior baseBehavior = this.this$0;
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = this.val$coordinatorLayout;
        com.google.android.material.appbar.AppBarLayout appBarLayout = this.val$appBarLayout;
        android.view.View view2 = this.val$scrollingView;
        int value = this.val$dy;
        int[] array = new int[] {0, 0};
        baseBehavior.onNestedPreScroll(coordinatorLayout, appBarLayout, view2, 0, value, array, 1);
        return true;
    }
}
