package androidx.appcompat.app;

import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1 extends ViewPropertyAnimatorListenerAdapter {
    final AppCompatDelegateImpl$ActionModeCallbackWrapperV9 this$1;

    public AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1(AppCompatDelegateImpl$ActionModeCallbackWrapperV9 this$1) {
        this.this$1 = this$1;
    }

    public void onAnimationEnd(View view) {
        this.this$1.this$0.mActionModeView.setVisibility(8);
        AppCompatDelegateImpl appCompatDelegateImpl = this.this$1.this$0;
        PopupWindow popupWindow = appCompatDelegateImpl.mActionModePopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        } else if (appCompatDelegateImpl.mActionModeView.getParent() instanceof View) {
            ViewCompat.requestApplyInsets((View)this.this$1.this$0.mActionModeView.getParent());
        }

        this.this$1.this$0.mActionModeView.killMode();
        this.this$1.this$0.mFadeAnim.setListener(null);
        AppCompatDelegateImpl appCompatDelegateImpl2 = this.this$1.this$0;
        appCompatDelegateImpl2.mFadeAnim = null;
        ViewCompat.requestApplyInsets(appCompatDelegateImpl2.mSubDecor);
    }
}
