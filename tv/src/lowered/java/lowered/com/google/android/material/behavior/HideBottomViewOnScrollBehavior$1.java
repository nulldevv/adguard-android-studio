package lowered.com.google.android.material.behavior;

/** com.google.android.material.behavior.HideBottomViewOnScrollBehavior$1 */
public final class HideBottomViewOnScrollBehavior$1 {
    /** Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior$1) self).this$0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.behavior.HideBottomViewOnScrollBehavior.access$002(arg1, o0);
        return;
    }
}
