package androidx.coordinatorlayout.widget;

/** CoordinatorLayout.java */
class CoordinatorLayout$OnPreDrawListener implements android.view.ViewTreeObserver.OnPreDrawListener {
    final androidx.coordinatorlayout.widget.CoordinatorLayout this$0;

    public CoordinatorLayout$OnPreDrawListener(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout) {
        this.this$0 = coordinatorLayout;
    }

    public boolean onPreDraw() {
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = this.this$0;
        coordinatorLayout.onChildViewsChanged(0);
        return true;
    }
}
