package lowered.androidx.transition;

/** androidx.transition.Fade$1 */
public final class Fade$1 {
    /** Landroidx/transition/Fade; */
    public Object this$0;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroidx/transition/Fade;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.Fade$1) self).this$0 = arg1;
        ((api.androidx.transition.Fade$1) self).val$view = arg2;
        ((api.androidx.transition.TransitionListenerAdapter) self).$init();
        return;
    }

    /** onTransitionEnd(Landroidx/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.transition.Fade$1) self).val$view;
        i1 = 0x3f800000;
        api.androidx.transition.ViewUtils.setTransitionAlpha(o0, Float.intBitsToFloat(i1));
        o0 = ((api.androidx.transition.Fade$1) self).val$view;
        api.androidx.transition.ViewUtils.clearNonTransitionAlpha(o0);
        ((api.androidx.transition.Transition) arg1).removeListener(self);
        return;
    }
}
