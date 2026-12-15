package androidx.browser.browseractions;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/** BrowserActionsFallbackMenuDialog.java */
class BrowserActionsFallbackMenuDialog$1 extends AnimatorListenerAdapter {
    final BrowserActionsFallbackMenuDialog this$0;
    final boolean val$isEnterAnimation;

    public BrowserActionsFallbackMenuDialog$1(BrowserActionsFallbackMenuDialog this$0, boolean val$isEnterAnimation) {
        this.this$0 = this$0;
        this.val$isEnterAnimation = val$isEnterAnimation;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.val$isEnterAnimation) {
            BrowserActionsFallbackMenuDialog.access$001(this.this$0);
        }
    }
}
