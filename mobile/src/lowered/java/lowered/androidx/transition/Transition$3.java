package lowered.androidx.transition;

/** androidx.transition.Transition$3 */
public final class Transition$3 {
    /** Landroidx/transition/Transition; */
    public Object this$0;

    /** <init>(Landroidx/transition/Transition;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.Transition$3) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition$3) self).this$0;
        ((api.androidx.transition.Transition) o0).end();
        ((api.android.animation.Animator) arg1).removeListener(self);
        return;
    }
}
