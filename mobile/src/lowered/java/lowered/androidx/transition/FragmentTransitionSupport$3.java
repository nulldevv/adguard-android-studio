package lowered.androidx.transition;

/** androidx.transition.FragmentTransitionSupport$3 */
public final class FragmentTransitionSupport$3 {
    /** Landroidx/transition/FragmentTransitionSupport; */
    public Object this$0;
    /** Ljava/lang/Object; */
    public Object val$enterTransition;
    /** Ljava/util/ArrayList; */
    public Object val$enteringViews;
    /** Ljava/lang/Object; */
    public Object val$exitTransition;
    /** Ljava/util/ArrayList; */
    public Object val$exitingViews;
    /** Ljava/lang/Object; */
    public Object val$sharedElementTransition;
    /** Ljava/util/ArrayList; */
    public Object val$sharedElementsIn;

    /** <init>(Landroidx/transition/FragmentTransitionSupport;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.androidx.transition.FragmentTransitionSupport$3) self).this$0 = arg1;
        ((api.androidx.transition.FragmentTransitionSupport$3) self).val$enterTransition = arg2;
        ((api.androidx.transition.FragmentTransitionSupport$3) self).val$enteringViews = arg3;
        ((api.androidx.transition.FragmentTransitionSupport$3) self).val$exitTransition = arg4;
        ((api.androidx.transition.FragmentTransitionSupport$3) self).val$exitingViews = arg5;
        ((api.androidx.transition.FragmentTransitionSupport$3) self).val$sharedElementTransition = arg6;
        ((api.androidx.transition.FragmentTransitionSupport$3) self).val$sharedElementsIn = arg7;
        ((api.androidx.transition.TransitionListenerAdapter) self).$init();
        return;
    }

    /** onTransitionEnd(Landroidx/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.Transition) arg1).removeListener(self);
        return;
    }

    /** onTransitionStart(Landroidx/transition/Transition;)V */
    public static void onTransitionStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.transition.FragmentTransitionSupport$3) self).val$enterTransition;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.transition.FragmentTransitionSupport$3) self).this$0;
                    o2 = ((api.androidx.transition.FragmentTransitionSupport$3) self).val$enteringViews;
                    ((api.androidx.transition.FragmentTransitionSupport) o1).replaceTargets(arg1, o2, o0);
                case 2:
                    arg1 = ((api.androidx.transition.FragmentTransitionSupport$3) self).val$exitTransition;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.transition.FragmentTransitionSupport$3) self).this$0;
                    o2 = ((api.androidx.transition.FragmentTransitionSupport$3) self).val$exitingViews;
                    ((api.androidx.transition.FragmentTransitionSupport) o1).replaceTargets(arg1, o2, o0);
                case 4:
                    arg1 = ((api.androidx.transition.FragmentTransitionSupport$3) self).val$sharedElementTransition;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.transition.FragmentTransitionSupport$3) self).this$0;
                    o2 = ((api.androidx.transition.FragmentTransitionSupport$3) self).val$sharedElementsIn;
                    ((api.androidx.transition.FragmentTransitionSupport) o1).replaceTargets(arg1, o2, o0);
                case 6:
                    return;
            }
        }
    }
}
