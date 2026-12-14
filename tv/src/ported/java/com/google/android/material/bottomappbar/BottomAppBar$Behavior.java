package com.google.android.material.bottomappbar;

/** BottomAppBar.java */
public class BottomAppBar$Behavior extends com.google.android.material.behavior.HideBottomViewOnScrollBehavior {
    private final android.graphics.Rect fabContentRect;
    private final android.view.View.OnLayoutChangeListener fabLayoutListener;
    private int originalBottomMargin;
    private java.lang.ref.WeakReference viewRef;

    public BottomAppBar$Behavior() {
        super();
        com.google.android.material.bottomappbar.BottomAppBar$Behavior$1 item = new com.google.android.material.bottomappbar.BottomAppBar$Behavior$1(this);
        this.fabLayoutListener = item;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.fabContentRect = rect;
    }

    public BottomAppBar$Behavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        com.google.android.material.bottomappbar.BottomAppBar$Behavior$1 item = new com.google.android.material.bottomappbar.BottomAppBar$Behavior$1(this);
        this.fabLayoutListener = item;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.fabContentRect = rect;
    }

    public static java.lang.ref.WeakReference access$2500(com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior) {
        return behavior.viewRef;
    }

    public static android.graphics.Rect access$2600(com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior) {
        return behavior.fabContentRect;
    }

    public static int access$2700(com.google.android.material.bottomappbar.BottomAppBar$Behavior behavior) {
        return behavior.originalBottomMargin;
    }

    public boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int value) {
        com.google.android.material.bottomappbar.BottomAppBar bottomAppBar = (com.google.android.material.bottomappbar.BottomAppBar) view;
        return this.onLayoutChild(coordinatorLayout, bottomAppBar, value);
    }

    public boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, com.google.android.material.bottomappbar.BottomAppBar bottomAppBar, int value) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) bottomAppBar);
        this.viewRef = weakReference;
        android.view.View view = com.google.android.material.bottomappbar.BottomAppBar.access$3200(bottomAppBar);
        if (view == null) {
            coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
            return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
        }
        boolean flag = androidx.core.view.ViewCompat.isLaidOut(view);
        if (flag) {
            coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
            return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
        }
        com.google.android.material.bottomappbar.BottomAppBar.access$3300(bottomAppBar, view);
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams2 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) layoutParams;
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        this.originalBottomMargin = value2;
        boolean flag2 = view instanceof com.google.android.material.floatingactionbutton.FloatingActionButton;
        if (!flag2) {
            android.view.View.OnLayoutChangeListener onLayoutChangeListener = this.fabLayoutListener;
            view.addOnLayoutChangeListener(onLayoutChangeListener);
            com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
            coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
            return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
        }
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = (com.google.android.material.floatingactionbutton.FloatingActionButton) view;
        int value3 = com.google.android.material.bottomappbar.BottomAppBar.access$400(bottomAppBar);
        if (value3 != 0) {
            com.google.android.material.animation.MotionSpec motionSpec = floatingActionButton.getShowMotionSpec();
            if (motionSpec != null) {
                com.google.android.material.animation.MotionSpec motionSpec2 = floatingActionButton.getHideMotionSpec();
                if (motionSpec2 != null) {
                    com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
                    android.view.View.OnLayoutChangeListener onLayoutChangeListener2 = this.fabLayoutListener;
                    view.addOnLayoutChangeListener(onLayoutChangeListener2);
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
                    return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
                }
                int value4 = com.google.android.material.R.animator.mtrl_fab_hide_motion_spec;
                floatingActionButton.setHideMotionSpecResource(value4);
                com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
                android.view.View.OnLayoutChangeListener onLayoutChangeListener3 = this.fabLayoutListener;
                view.addOnLayoutChangeListener(onLayoutChangeListener3);
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
                return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
            }
            int value5 = com.google.android.material.R.animator.mtrl_fab_show_motion_spec;
            floatingActionButton.setShowMotionSpecResource(value5);
            com.google.android.material.animation.MotionSpec motionSpec3 = floatingActionButton.getHideMotionSpec();
            if (motionSpec3 != null) {
                com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
                android.view.View.OnLayoutChangeListener onLayoutChangeListener4 = this.fabLayoutListener;
                view.addOnLayoutChangeListener(onLayoutChangeListener4);
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
                return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
            }
            int value6 = com.google.android.material.R.animator.mtrl_fab_hide_motion_spec;
            floatingActionButton.setHideMotionSpecResource(value6);
            com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
            android.view.View.OnLayoutChangeListener onLayoutChangeListener5 = this.fabLayoutListener;
            view.addOnLayoutChangeListener(onLayoutChangeListener5);
            com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
            coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
            return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
        }
        boolean flag3 = com.google.android.material.bottomappbar.BottomAppBar.access$3400(bottomAppBar);
        if (!flag3) {
            com.google.android.material.animation.MotionSpec motionSpec4 = floatingActionButton.getShowMotionSpec();
            if (motionSpec4 != null) {
                com.google.android.material.animation.MotionSpec motionSpec5 = floatingActionButton.getHideMotionSpec();
                if (motionSpec5 != null) {
                    com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
                    android.view.View.OnLayoutChangeListener onLayoutChangeListener6 = this.fabLayoutListener;
                    view.addOnLayoutChangeListener(onLayoutChangeListener6);
                    com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                    coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
                    return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
                }
                int value7 = com.google.android.material.R.animator.mtrl_fab_hide_motion_spec;
                floatingActionButton.setHideMotionSpecResource(value7);
                com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
                android.view.View.OnLayoutChangeListener onLayoutChangeListener7 = this.fabLayoutListener;
                view.addOnLayoutChangeListener(onLayoutChangeListener7);
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
                return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
            }
            int value8 = com.google.android.material.R.animator.mtrl_fab_show_motion_spec;
            floatingActionButton.setShowMotionSpecResource(value8);
            com.google.android.material.animation.MotionSpec motionSpec6 = floatingActionButton.getHideMotionSpec();
            if (motionSpec6 != null) {
                com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
                android.view.View.OnLayoutChangeListener onLayoutChangeListener8 = this.fabLayoutListener;
                view.addOnLayoutChangeListener(onLayoutChangeListener8);
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
                return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
            }
            int value9 = com.google.android.material.R.animator.mtrl_fab_hide_motion_spec;
            floatingActionButton.setHideMotionSpecResource(value9);
            com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
            android.view.View.OnLayoutChangeListener onLayoutChangeListener9 = this.fabLayoutListener;
            view.addOnLayoutChangeListener(onLayoutChangeListener9);
            com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
            coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
            return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
        }
        androidx.core.view.ViewCompat.setElevation((android.view.View) floatingActionButton, 0.0f);
        floatingActionButton.setCompatElevation(0.0f);
        com.google.android.material.animation.MotionSpec motionSpec7 = floatingActionButton.getShowMotionSpec();
        if (motionSpec7 != null) {
            com.google.android.material.animation.MotionSpec motionSpec8 = floatingActionButton.getHideMotionSpec();
            if (motionSpec8 != null) {
                com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
                android.view.View.OnLayoutChangeListener onLayoutChangeListener10 = this.fabLayoutListener;
                view.addOnLayoutChangeListener(onLayoutChangeListener10);
                com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
                coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
                return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
            }
            int value10 = com.google.android.material.R.animator.mtrl_fab_hide_motion_spec;
            floatingActionButton.setHideMotionSpecResource(value10);
            com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
            android.view.View.OnLayoutChangeListener onLayoutChangeListener11 = this.fabLayoutListener;
            view.addOnLayoutChangeListener(onLayoutChangeListener11);
            com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
            coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
            return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
        }
        int value11 = com.google.android.material.R.animator.mtrl_fab_show_motion_spec;
        floatingActionButton.setShowMotionSpecResource(value11);
        com.google.android.material.animation.MotionSpec motionSpec9 = floatingActionButton.getHideMotionSpec();
        if (motionSpec9 != null) {
            com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
            android.view.View.OnLayoutChangeListener onLayoutChangeListener12 = this.fabLayoutListener;
            view.addOnLayoutChangeListener(onLayoutChangeListener12);
            com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
            coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
            return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
        }
        int value12 = com.google.android.material.R.animator.mtrl_fab_hide_motion_spec;
        floatingActionButton.setHideMotionSpecResource(value12);
        com.google.android.material.bottomappbar.BottomAppBar.access$3500(bottomAppBar, floatingActionButton);
        android.view.View.OnLayoutChangeListener onLayoutChangeListener13 = this.fabLayoutListener;
        view.addOnLayoutChangeListener(onLayoutChangeListener13);
        com.google.android.material.bottomappbar.BottomAppBar.access$1400(bottomAppBar);
        coordinatorLayout.onLayoutChild((android.view.View) bottomAppBar, value);
        return super.onLayoutChild(coordinatorLayout, (android.view.View) bottomAppBar, value);
    }

    public boolean onStartNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int value, int value2) {
        com.google.android.material.bottomappbar.BottomAppBar bottomAppBar = (com.google.android.material.bottomappbar.BottomAppBar) view;
        return this.onStartNestedScroll(coordinatorLayout, bottomAppBar, view2, view3, value, value2);
    }

    public boolean onStartNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, com.google.android.material.bottomappbar.BottomAppBar bottomAppBar, android.view.View view, android.view.View view2, int value, int value2) {
        boolean flag = bottomAppBar.getHideOnScroll();
        if (!flag) {
            return false;
        }
        boolean flag2 = super.onStartNestedScroll(coordinatorLayout, (android.view.View) bottomAppBar, view, view2, value, value2);
        if (!flag2) {
            return false;
        }
        return true;
    }
}
