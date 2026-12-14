package lowered.com.google.android.material.snackbar;

/** com.google.android.material.snackbar.BaseTransientBottomBar$13 */
public final class BaseTransientBottomBar$13 {
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/snackbar/BaseTransientBottomBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$13) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$13) self).this$0;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).onViewShown();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$13) self).this$0;
        arg1 = api.com.google.android.material.snackbar.BaseTransientBottomBar.access$1600(arg1);
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$13) self).this$0;
        i0 = api.com.google.android.material.snackbar.BaseTransientBottomBar.access$1400(o0);
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$13) self).this$0;
        i1 = api.com.google.android.material.snackbar.BaseTransientBottomBar.access$1500(o1);
        i0 = i0 - i1;
        o1 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar$13) self).this$0;
        i1 = api.com.google.android.material.snackbar.BaseTransientBottomBar.access$1500(o1);
        ((api.com.google.android.material.snackbar.ContentViewCallback) arg1).animateContentIn(i0, i1);
        return;
    }
}
