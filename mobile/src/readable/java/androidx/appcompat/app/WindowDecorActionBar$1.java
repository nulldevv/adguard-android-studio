package androidx.appcompat.app;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/** WindowDecorActionBar.java */
class WindowDecorActionBar$1 extends ViewPropertyAnimatorListenerAdapter {
    final WindowDecorActionBar this$0;

    public WindowDecorActionBar$1(WindowDecorActionBar this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(View view) {
        WindowDecorActionBar windowDecorActionBar = this.this$0;
        if (windowDecorActionBar.mContentAnimations) {
            view = windowDecorActionBar.mContentView;
            if (view != null) {
                view.setTranslationY(0.0F);
                this.this$0.mContainerView.setTranslationY(0.0F);
            }
        }

        this.this$0.mContainerView.setVisibility(8);
        this.this$0.mContainerView.setTransitioning(false);
        WindowDecorActionBar windowDecorActionBar2 = this.this$0;
        windowDecorActionBar2.mCurrentShowAnim = null;
        windowDecorActionBar2.completeDeferredDestroyActionMode();
        ActionBarOverlayLayout actionBarOverlayLayout = this.this$0.mOverlayLayout;
        if (actionBarOverlayLayout != null) {
            ViewCompat.requestApplyInsets(actionBarOverlayLayout);
        }
    }
}
