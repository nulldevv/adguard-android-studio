package com.google.android.material.appbar;

/** AppBarLayout.java */
class AppBarLayout$BaseBehavior$4 implements androidx.core.view.accessibility.AccessibilityViewCommand {
    final com.google.android.material.appbar.AppBarLayout$BaseBehavior this$0;
    final com.google.android.material.appbar.AppBarLayout val$appBarLayout;
    final boolean val$expand;

    public AppBarLayout$BaseBehavior$4(com.google.android.material.appbar.AppBarLayout$BaseBehavior baseBehavior, com.google.android.material.appbar.AppBarLayout appBarLayout, boolean flag) {
        this.this$0 = baseBehavior;
        this.val$appBarLayout = appBarLayout;
        this.val$expand = flag;
    }

    public boolean perform(android.view.View view, androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments commandArguments) {
        com.google.android.material.appbar.AppBarLayout appBarLayout = this.val$appBarLayout;
        boolean flag = this.val$expand;
        appBarLayout.setExpanded(flag);
        return true;
    }
}
