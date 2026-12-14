package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.WindowDecorActionBar$2 */
public final class WindowDecorActionBar$2 {
    /** Landroidx/appcompat/app/WindowDecorActionBar; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/app/WindowDecorActionBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.WindowDecorActionBar$2) self).this$0 = arg1;
        ((api.androidx.core.view.ViewPropertyAnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/view/View;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$2) self).this$0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mCurrentShowAnim = o0;
        arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) arg1).mContainerView;
        ((api.android.view.View) arg1).requestLayout();
        return;
    }
}
