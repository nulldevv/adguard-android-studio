package androidx.fragment.app;

/** FragmentStateManager.java */
class FragmentStateManager$1 implements android.view.View.OnAttachStateChangeListener {
    final androidx.fragment.app.FragmentStateManager this$0;
    final android.view.View val$fragmentView;

    public FragmentStateManager$1(androidx.fragment.app.FragmentStateManager fragmentStateManager, android.view.View view) {
        this.this$0 = fragmentStateManager;
        this.val$fragmentView = view;
    }

    public void onViewAttachedToWindow(android.view.View view) {
        android.view.View view2 = this.val$fragmentView;
        view2.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
        android.view.View view3 = this.val$fragmentView;
        androidx.core.view.ViewCompat.requestApplyInsets(view3);
    }

    public void onViewDetachedFromWindow(android.view.View view) {

    }
}
