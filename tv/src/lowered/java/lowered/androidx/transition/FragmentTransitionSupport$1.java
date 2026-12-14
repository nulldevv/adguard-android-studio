package lowered.androidx.transition;

/** androidx.transition.FragmentTransitionSupport$1 */
public final class FragmentTransitionSupport$1 {
    /** Landroidx/transition/FragmentTransitionSupport; */
    public Object this$0;
    /** Landroid/graphics/Rect; */
    public Object val$epicenter;

    /** <init>(Landroidx/transition/FragmentTransitionSupport;Landroid/graphics/Rect;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.FragmentTransitionSupport$1) self).this$0 = arg1;
        ((api.androidx.transition.FragmentTransitionSupport$1) self).val$epicenter = arg2;
        ((api.androidx.transition.Transition$EpicenterCallback) self).$init();
        return;
    }

    /** onGetEpicenter(Landroidx/transition/Transition;)Landroid/graphics/Rect; */
    public static Object onGetEpicenter(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.FragmentTransitionSupport$1) self).val$epicenter;
        return arg1;
    }
}
