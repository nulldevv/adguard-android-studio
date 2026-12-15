package androidx.appcompat.view;

import android.view.View;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/** ViewPropertyAnimatorCompatSet.java */
class ViewPropertyAnimatorCompatSet$1 extends ViewPropertyAnimatorListenerAdapter {
    private int mProxyEndCount;
    private boolean mProxyStarted;
    final ViewPropertyAnimatorCompatSet this$0;

    public ViewPropertyAnimatorCompatSet$1(ViewPropertyAnimatorCompatSet this$0) {
        this.this$0 = this$0;
        this.mProxyStarted = false;
        this.mProxyEndCount = 0;
    }

    public void onAnimationEnd(View view) {
        int number = this.mProxyEndCount + 1;
        this.mProxyEndCount = number;
        if (number == this.this$0.mAnimators.size()) {
            ViewPropertyAnimatorListener viewPropertyAnimatorListener = this.this$0.mListener;
            if (viewPropertyAnimatorListener != null) {
                viewPropertyAnimatorListener.onAnimationEnd(null);
            }

            this.onEnd();
        }
    }

    public void onAnimationStart(View view) {
        if (!this.mProxyStarted) {
            this.mProxyStarted = true;
            ViewPropertyAnimatorListener viewPropertyAnimatorListener = this.this$0.mListener;
            if (viewPropertyAnimatorListener != null) {
                viewPropertyAnimatorListener.onAnimationStart(null);
            }
        }
    }

    public void onEnd() {
        this.mProxyEndCount = 0;
        this.mProxyStarted = false;
        this.this$0.onAnimationsEnded();
    }
}
