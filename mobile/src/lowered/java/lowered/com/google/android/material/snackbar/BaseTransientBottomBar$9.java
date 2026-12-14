package lowered.com.google.android.material.snackbar;

/** com.google.android.material.snackbar.BaseTransientBottomBar$9 */
public final class BaseTransientBottomBar$9 {
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$9) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$9) self).this$0;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).onViewShown();
        return;
    }
}
