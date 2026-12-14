package lowered.androidx.transition;

/** androidx.transition.TransitionManager$MultiListener$1 */
public final class TransitionManager$MultiListener$1 {
    /** Landroidx/transition/TransitionManager$MultiListener; */
    public Object this$0;
    /** Landroidx/collection/ArrayMap; */
    public Object val$runningTransitions;

    /** <init>(Landroidx/transition/TransitionManager$MultiListener;Landroidx/collection/ArrayMap;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.TransitionManager$MultiListener$1) self).this$0 = arg1;
        ((api.androidx.transition.TransitionManager$MultiListener$1) self).val$runningTransitions = arg2;
        ((api.androidx.transition.TransitionListenerAdapter) self).$init();
        return;
    }

    /** onTransitionEnd(Landroidx/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.transition.TransitionManager$MultiListener$1) self).val$runningTransitions;
        o1 = ((api.androidx.transition.TransitionManager$MultiListener$1) self).this$0;
        o1 = ((api.androidx.transition.TransitionManager$MultiListener) o1).mSceneRoot;
        o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
        ((api.java.util.ArrayList) o0).remove(arg1);
        ((api.androidx.transition.Transition) arg1).removeListener(self);
        return;
    }
}
