package androidx.appcompat.widget;

/** AbsActionBarView.java */
public class AbsActionBarView$VisibilityAnimListener implements androidx.core.view.ViewPropertyAnimatorListener {
    private boolean mCanceled;
    int mFinalVisibility;
    final androidx.appcompat.widget.AbsActionBarView this$0;

    public AbsActionBarView$VisibilityAnimListener(androidx.appcompat.widget.AbsActionBarView absActionBarView) {
        this.this$0 = absActionBarView;
        this.mCanceled = false;
    }

    public void onAnimationCancel(android.view.View view) {
        this.mCanceled = true;
    }

    public void onAnimationEnd(android.view.View view) {
        boolean flag = this.mCanceled;
        if (!flag) {
            androidx.appcompat.widget.AbsActionBarView absActionBarView = this.this$0;
            absActionBarView.mVisibilityAnim = null;
            int value = this.mFinalVisibility;
            androidx.appcompat.widget.AbsActionBarView.access$101(absActionBarView, value);
            return;
        }
    }

    public void onAnimationStart(android.view.View view) {
        androidx.appcompat.widget.AbsActionBarView absActionBarView = this.this$0;
        androidx.appcompat.widget.AbsActionBarView.access$001(absActionBarView, 0);
        this.mCanceled = false;
    }

    public androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener withFinalVisibility(androidx.core.view.ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, int value) {
        androidx.appcompat.widget.AbsActionBarView absActionBarView = this.this$0;
        absActionBarView.mVisibilityAnim = viewPropertyAnimatorCompat;
        this.mFinalVisibility = value;
        return this;
    }
}
