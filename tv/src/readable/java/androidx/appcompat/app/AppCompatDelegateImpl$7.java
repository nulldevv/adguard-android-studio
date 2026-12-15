package androidx.appcompat.app;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$7 extends ViewPropertyAnimatorListenerAdapter {
    final AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$7(AppCompatDelegateImpl this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(View view) {
        this.this$0.mActionModeView.setAlpha(1.0F);
        this.this$0.mFadeAnim.setListener(null);
        this.this$0.mFadeAnim = null;
    }

    public void onAnimationStart(View view) {
        this.this$0.mActionModeView.setVisibility(0);
        if (this.this$0.mActionModeView.getParent() instanceof View) {
            ViewCompat.requestApplyInsets((View)this.this$0.mActionModeView.getParent());
        }
    }
}
