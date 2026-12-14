package com.google.android.material.expandable;

/** ExpandableWidgetHelper.java */
public final class ExpandableWidgetHelper {
    private boolean expanded;
    private int expandedComponentIdHint;
    private final android.view.View widget;

    public ExpandableWidgetHelper(com.google.android.material.expandable.ExpandableWidget expandableWidget) {
        this.expanded = false;
        this.expandedComponentIdHint = 0;
        android.view.View view = (android.view.View) expandableWidget;
        this.widget = view;
    }

    private void dispatchExpandedStateChanged() {
        android.view.View view = this.widget;
        android.view.ViewParent viewParent = view.getParent();
        boolean flag = viewParent instanceof androidx.coordinatorlayout.widget.CoordinatorLayout;
        if (!flag) {
            return;
        }
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = (androidx.coordinatorlayout.widget.CoordinatorLayout) viewParent;
        android.view.View view2 = this.widget;
        coordinatorLayout.dispatchDependentViewsChanged(view2);
    }

    public int getExpandedComponentIdHint() {
        return this.expandedComponentIdHint;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public void onRestoreInstanceState(android.os.Bundle bundle) {
        boolean flag = ((android.os.BaseBundle) bundle).getBoolean("expanded", false);
        this.expanded = flag;
        int value = ((android.os.BaseBundle) bundle).getInt("expandedComponentIdHint", 0);
        this.expandedComponentIdHint = value;
        boolean flag2 = this.expanded;
        if (!flag2) {
            return;
        }
        this.dispatchExpandedStateChanged();
    }

    public android.os.Bundle onSaveInstanceState() {
        android.os.Bundle bundle = new android.os.Bundle();
        boolean flag = this.expanded;
        ((android.os.BaseBundle) bundle).putBoolean("expanded", flag);
        int value = this.expandedComponentIdHint;
        ((android.os.BaseBundle) bundle).putInt("expandedComponentIdHint", value);
        return bundle;
    }

    public boolean setExpanded(boolean flag) {
        boolean flag2 = this.expanded;
        if (flag2 == flag) {
            return false;
        }
        this.expanded = flag;
        this.dispatchExpandedStateChanged();
        return true;
    }

    public void setExpandedComponentIdHint(int value) {
        this.expandedComponentIdHint = value;
    }
}
