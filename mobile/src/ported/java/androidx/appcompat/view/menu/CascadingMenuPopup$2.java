package androidx.appcompat.view.menu;

/** CascadingMenuPopup.java */
class CascadingMenuPopup$2 implements android.view.View.OnAttachStateChangeListener {
    final androidx.appcompat.view.menu.CascadingMenuPopup this$0;

    public CascadingMenuPopup$2(androidx.appcompat.view.menu.CascadingMenuPopup cascadingMenuPopup) {
        this.this$0 = cascadingMenuPopup;
    }

    public void onViewAttachedToWindow(android.view.View view) {

    }

    public void onViewDetachedFromWindow(android.view.View view) {
        androidx.appcompat.view.menu.CascadingMenuPopup cascadingMenuPopup = this.this$0;
        android.view.ViewTreeObserver viewTreeObserver = cascadingMenuPopup.mTreeObserver;
        if (viewTreeObserver == null) {
            view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            return;
        }
        boolean flag = viewTreeObserver.isAlive();
        if (flag) {
            androidx.appcompat.view.menu.CascadingMenuPopup cascadingMenuPopup2 = this.this$0;
            android.view.ViewTreeObserver viewTreeObserver2 = cascadingMenuPopup2.mTreeObserver;
            android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = cascadingMenuPopup2.mGlobalLayoutListener;
            viewTreeObserver2.removeGlobalOnLayoutListener(onGlobalLayoutListener);
            view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            return;
        }
        androidx.appcompat.view.menu.CascadingMenuPopup cascadingMenuPopup3 = this.this$0;
        android.view.ViewTreeObserver viewTreeObserver3 = view.getViewTreeObserver();
        cascadingMenuPopup3.mTreeObserver = viewTreeObserver3;
        androidx.appcompat.view.menu.CascadingMenuPopup cascadingMenuPopup4 = this.this$0;
        android.view.ViewTreeObserver viewTreeObserver4 = cascadingMenuPopup4.mTreeObserver;
        android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = cascadingMenuPopup4.mGlobalLayoutListener;
        viewTreeObserver4.removeGlobalOnLayoutListener(onGlobalLayoutListener2);
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
    }
}
