package lowered.androidx.transition;

/** androidx.transition.TransitionSet$1 */
public final class TransitionSet$1 {
    /** Landroidx/transition/TransitionSet; */
    public Object this$0;
    /** Landroidx/transition/Transition; */
    public Object val$nextTransition;

    /** <init>(Landroidx/transition/TransitionSet;Landroidx/transition/Transition;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.TransitionSet$1) self).this$0 = arg1;
        ((api.androidx.transition.TransitionSet$1) self).val$nextTransition = arg2;
        ((api.androidx.transition.TransitionListenerAdapter) self).$init();
        return;
    }

    /** onTransitionEnd(Landroidx/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.TransitionSet$1) self).val$nextTransition;
        ((api.androidx.transition.Transition) o0).runAnimators();
        ((api.androidx.transition.Transition) arg1).removeListener(self);
        return;
    }
}
