package lowered.com.google.android.material.snackbar;

/** com.google.android.material.snackbar.BaseTransientBottomBar$15 */
public final class BaseTransientBottomBar$15 {
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public Object this$0;
    public int val$event;

    /** <init>(Lcom/google/android/material/snackbar/BaseTransientBottomBar;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$15) self).this$0 = arg1;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$15) self).val$event = arg2;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$15) self).this$0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$15) self).val$event;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).onViewHidden(i0);
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$15) self).this$0;
        arg1 = api.com.google.android.material.snackbar.BaseTransientBottomBar.access$1600(arg1);
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$15) self).this$0;
        i0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.access$1800(o0);
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.snackbar.ContentViewCallback) arg1).animateContentOut(i1, i0);
        return;
    }
}
