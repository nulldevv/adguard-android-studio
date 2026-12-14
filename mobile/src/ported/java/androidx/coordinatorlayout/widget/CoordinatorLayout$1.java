package androidx.coordinatorlayout.widget;

/** CoordinatorLayout.java */
class CoordinatorLayout$1 implements androidx.core.view.OnApplyWindowInsetsListener {
    final androidx.coordinatorlayout.widget.CoordinatorLayout this$0;

    public CoordinatorLayout$1(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout) {
        this.this$0 = coordinatorLayout;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = this.this$0;
        return coordinatorLayout.setWindowInsets(windowInsetsCompat);
    }
}
