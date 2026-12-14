package androidx.appcompat.view.menu;

/** StandardMenuPopup.java */
class StandardMenuPopup$2 implements android.view.View.OnAttachStateChangeListener {
    final androidx.appcompat.view.menu.StandardMenuPopup this$0;

    public StandardMenuPopup$2(androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup) {
        this.this$0 = standardMenuPopup;
    }

    public void onViewAttachedToWindow(android.view.View view) {

    }

    public void onViewDetachedFromWindow(android.view.View view) {
        androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup = this.this$0;
        android.view.ViewTreeObserver viewTreeObserver = standardMenuPopup.mTreeObserver;
        if (viewTreeObserver == null) {
            view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            return;
        }
        boolean flag = viewTreeObserver.isAlive();
        if (flag) {
            androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup2 = this.this$0;
            android.view.ViewTreeObserver viewTreeObserver2 = standardMenuPopup2.mTreeObserver;
            android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = standardMenuPopup2.mGlobalLayoutListener;
            viewTreeObserver2.removeGlobalOnLayoutListener(onGlobalLayoutListener);
            view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            return;
        }
        androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup3 = this.this$0;
        android.view.ViewTreeObserver viewTreeObserver3 = view.getViewTreeObserver();
        standardMenuPopup3.mTreeObserver = viewTreeObserver3;
        androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup4 = this.this$0;
        android.view.ViewTreeObserver viewTreeObserver4 = standardMenuPopup4.mTreeObserver;
        android.view.ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = standardMenuPopup4.mGlobalLayoutListener;
        viewTreeObserver4.removeGlobalOnLayoutListener(onGlobalLayoutListener2);
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
    }
}
