package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$6 implements Runnable {
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$6(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.this$0 = appCompatDelegateImpl;
    }

    public void run() {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        android.widget.PopupWindow popupWindow = appCompatDelegateImpl.mActionModePopup;
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = appCompatDelegateImpl.mActionModeView;
        popupWindow.showAtLocation((android.view.View) actionBarContextView, 55, 0, 0);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl2 = this.this$0;
        appCompatDelegateImpl2.endOnGoingFadeAnimation();
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl3 = this.this$0;
        boolean flag = appCompatDelegateImpl3.shouldAnimateActionModeView();
        if (!flag) {
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl4 = this.this$0;
            androidx.appcompat.widget.ActionBarContextView actionBarContextView2 = appCompatDelegateImpl4.mActionModeView;
            ((android.view.View) actionBarContextView2).setAlpha(1.0f);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl5 = this.this$0;
            androidx.appcompat.widget.ActionBarContextView actionBarContextView3 = appCompatDelegateImpl5.mActionModeView;
            actionBarContextView3.setVisibility(0);
            return;
        }
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl6 = this.this$0;
        androidx.appcompat.widget.ActionBarContextView actionBarContextView4 = appCompatDelegateImpl6.mActionModeView;
        ((android.view.View) actionBarContextView4).setAlpha(0.0f);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl7 = this.this$0;
        androidx.appcompat.widget.ActionBarContextView actionBarContextView5 = appCompatDelegateImpl7.mActionModeView;
        androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = androidx.core.view.ViewCompat.animate((android.view.View) actionBarContextView5);
        androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = viewPropertyAnimatorCompat.alpha(1.0f);
        appCompatDelegateImpl7.mFadeAnim = viewPropertyAnimatorCompat2;
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl8 = this.this$0;
        androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat3 = appCompatDelegateImpl8.mFadeAnim;
        androidx.appcompat.app.AppCompatDelegateImpl$6$1 item = new androidx.appcompat.app.AppCompatDelegateImpl$6$1(this);
        viewPropertyAnimatorCompat3.setListener((androidx.core.view.ViewPropertyAnimatorListener) item);
    }
}
