package lowered.androidx.transition;

/** androidx.transition.Transition$2 */
public final class Transition$2 {
    /** Landroidx/transition/Transition; */
    public Object this$0;
    /** Landroidx/collection/ArrayMap; */
    public Object val$runningAnimators;

    /** <init>(Landroidx/transition/Transition;Landroidx/collection/ArrayMap;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.Transition$2) self).this$0 = arg1;
        ((api.androidx.transition.Transition$2) self).val$runningAnimators = arg2;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition$2) self).val$runningAnimators;
        ((api.androidx.collection.SimpleArrayMap) o0).remove(arg1);
        o0 = ((api.androidx.transition.Transition$2) self).this$0;
        o0 = ((api.androidx.transition.Transition) o0).mCurrentAnimators;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.Transition$2) self).this$0;
        o0 = ((api.androidx.transition.Transition) o0).mCurrentAnimators;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }
}
