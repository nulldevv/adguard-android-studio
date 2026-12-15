package androidx.appcompat.widget;

import android.view.View;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/** ToolbarWidgetWrapper.java */
class ToolbarWidgetWrapper$2 extends ViewPropertyAnimatorListenerAdapter {
    private boolean mCanceled;
    final ToolbarWidgetWrapper this$0;
    final int val$visibility;

    public ToolbarWidgetWrapper$2(ToolbarWidgetWrapper this$0, int val$visibility) {
        this.this$0 = this$0;
        this.val$visibility = val$visibility;
        this.mCanceled = false;
    }

    public void onAnimationCancel(View view) {
        this.mCanceled = true;
    }

    public void onAnimationEnd(View view) {
        if (!this.mCanceled) {
            this.this$0.mToolbar.setVisibility(this.val$visibility);
        }
    }

    public void onAnimationStart(View view) {
        this.this$0.mToolbar.setVisibility(0);
    }
}
