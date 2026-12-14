package androidx.appcompat.app;

/** WindowDecorActionBar.java */
class WindowDecorActionBar$3 implements androidx.core.view.ViewPropertyAnimatorUpdateListener {
    final androidx.appcompat.app.WindowDecorActionBar this$0;

    public WindowDecorActionBar$3(androidx.appcompat.app.WindowDecorActionBar windowDecorActionBar) {
        this.this$0 = windowDecorActionBar;
    }

    public void onAnimationUpdate(android.view.View view) {
        androidx.appcompat.app.WindowDecorActionBar windowDecorActionBar = this.this$0;
        androidx.appcompat.widget.ActionBarContainer actionBarContainer = windowDecorActionBar.mContainerView;
        android.view.ViewParent viewParent = ((android.view.View) actionBarContainer).getParent();
        android.view.View view2 = (android.view.View) viewParent;
        view2.invalidate();
    }
}
