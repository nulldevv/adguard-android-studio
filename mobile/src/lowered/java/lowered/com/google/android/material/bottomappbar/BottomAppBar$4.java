package lowered.com.google.android.material.bottomappbar;

/** com.google.android.material.bottomappbar.BottomAppBar$4 */
public final class BottomAppBar$4 {
    /** Lcom/google/android/material/bottomappbar/BottomAppBar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.bottomappbar.BottomAppBar$4) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$4) self).this$0;
        api.com.google.android.material.bottomappbar.BottomAppBar.access$1700(arg1);
        arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$4) self).this$0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.bottomappbar.BottomAppBar.access$1802(arg1, o0);
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomappbar.BottomAppBar$4) self).this$0;
        api.com.google.android.material.bottomappbar.BottomAppBar.access$1600(arg1);
        return;
    }
}
