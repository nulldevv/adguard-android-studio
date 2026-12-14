package com.google.android.material.transformation;

/** ExpandableBehavior.java */
class ExpandableBehavior$1 implements android.view.ViewTreeObserver.OnPreDrawListener {
    final com.google.android.material.transformation.ExpandableBehavior this$0;
    final android.view.View val$child;
    final com.google.android.material.expandable.ExpandableWidget val$dep;
    final int val$expectedState;

    public ExpandableBehavior$1(com.google.android.material.transformation.ExpandableBehavior expandableBehavior, android.view.View view, int value, com.google.android.material.expandable.ExpandableWidget expandableWidget) {
        this.this$0 = expandableBehavior;
        this.val$child = view;
        this.val$expectedState = value;
        this.val$dep = expandableWidget;
    }

    public boolean onPreDraw() {
        android.view.View view = this.val$child;
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.removeOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) this);
        com.google.android.material.transformation.ExpandableBehavior expandableBehavior = this.this$0;
        int value = com.google.android.material.transformation.ExpandableBehavior.access$000(expandableBehavior);
        int value2 = this.val$expectedState;
        if (value != value2) {
            return false;
        }
        com.google.android.material.transformation.ExpandableBehavior expandableBehavior2 = this.this$0;
        com.google.android.material.expandable.ExpandableWidget expandableWidget = this.val$dep;
        android.view.View view2 = (android.view.View) expandableWidget;
        android.view.View view3 = this.val$child;
        boolean flag = expandableWidget.isExpanded();
        expandableBehavior2.onExpandedStateChange(view2, view3, flag, false);
        return false;
    }
}
