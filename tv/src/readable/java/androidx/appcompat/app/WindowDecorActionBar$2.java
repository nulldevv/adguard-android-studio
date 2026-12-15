package androidx.appcompat.app;

import android.view.View;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/** WindowDecorActionBar.java */
class WindowDecorActionBar$2 extends ViewPropertyAnimatorListenerAdapter {
    final WindowDecorActionBar this$0;

    public WindowDecorActionBar$2(WindowDecorActionBar this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(View view) {
        WindowDecorActionBar windowDecorActionBar = this.this$0;
        windowDecorActionBar.mCurrentShowAnim = null;
        windowDecorActionBar.mContainerView.requestLayout();
    }
}
