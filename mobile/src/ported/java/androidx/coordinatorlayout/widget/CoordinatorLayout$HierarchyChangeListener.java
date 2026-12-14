package androidx.coordinatorlayout.widget;

/** CoordinatorLayout.java */
class CoordinatorLayout$HierarchyChangeListener implements android.view.ViewGroup.OnHierarchyChangeListener {
    final androidx.coordinatorlayout.widget.CoordinatorLayout this$0;

    public CoordinatorLayout$HierarchyChangeListener(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout) {
        this.this$0 = coordinatorLayout;
    }

    public void onChildViewAdded(android.view.View view, android.view.View view2) {
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = this.this$0;
        android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.mOnHierarchyChangeListener;
        if (onHierarchyChangeListener == null) {
            return;
        }
        onHierarchyChangeListener.onChildViewAdded(view, view2);
    }

    public void onChildViewRemoved(android.view.View view, android.view.View view2) {
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = this.this$0;
        coordinatorLayout.onChildViewsChanged(2);
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout2 = this.this$0;
        android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout2.mOnHierarchyChangeListener;
        if (onHierarchyChangeListener == null) {
            return;
        }
        onHierarchyChangeListener.onChildViewRemoved(view, view2);
    }
}
