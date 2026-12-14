package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
public class BaseTransientBottomBar$Behavior extends com.google.android.material.behavior.SwipeDismissBehavior {
    private final com.google.android.material.snackbar.BaseTransientBottomBar$BehaviorDelegate delegate;

    public BaseTransientBottomBar$Behavior() {
        super();
        com.google.android.material.snackbar.BaseTransientBottomBar$BehaviorDelegate behaviorDelegate = new com.google.android.material.snackbar.BaseTransientBottomBar$BehaviorDelegate((com.google.android.material.behavior.SwipeDismissBehavior) this);
        this.delegate = behaviorDelegate;
    }

    public static void access$1100(com.google.android.material.snackbar.BaseTransientBottomBar$Behavior behavior, com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        behavior.setBaseTransientBottomBar(baseTransientBottomBar);
    }

    private void setBaseTransientBottomBar(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        com.google.android.material.snackbar.BaseTransientBottomBar$BehaviorDelegate behaviorDelegate = this.delegate;
        behaviorDelegate.setBaseTransientBottomBar(baseTransientBottomBar);
    }

    public boolean canSwipeDismissView(android.view.View view) {
        com.google.android.material.snackbar.BaseTransientBottomBar$BehaviorDelegate behaviorDelegate = this.delegate;
        return behaviorDelegate.canSwipeDismissView(view);
    }

    public boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
        com.google.android.material.snackbar.BaseTransientBottomBar$BehaviorDelegate behaviorDelegate = this.delegate;
        behaviorDelegate.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
    }
}
