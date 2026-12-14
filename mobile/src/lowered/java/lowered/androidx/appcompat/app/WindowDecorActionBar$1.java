package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.WindowDecorActionBar$1 */
public final class WindowDecorActionBar$1 {
    /** Landroidx/appcompat/app/WindowDecorActionBar; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/WindowDecorActionBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.WindowDecorActionBar$1) self).this$0 = arg1;
        ((api.androidx.core.view.ViewPropertyAnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/view/View;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$1) self).this$0;
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mContentAnimations;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mContentView;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$1) self).this$0;
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mContainerView;
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
                case 3:
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$1) self).this$0;
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mContainerView;
                    i0 = 8;
                    ((api.androidx.appcompat.widget.ActionBarContainer) arg1).setVisibility(i0);
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$1) self).this$0;
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mContainerView;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ActionBarContainer) arg1).setTransitioning(i0);
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$1) self).this$0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mCurrentShowAnim = o0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).completeDeferredDestroyActionMode();
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$1) self).this$0;
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mOverlayLayout;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(arg1);
                case 5:
                    return;
            }
        }
    }
}
