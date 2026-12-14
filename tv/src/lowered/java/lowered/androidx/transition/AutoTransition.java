package lowered.androidx.transition;

/** androidx.transition.AutoTransition */
public final class AutoTransition {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.transition.TransitionSet) self).$init();
        ((api.androidx.transition.AutoTransition) self).init();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.TransitionSet) self).$init(arg1, arg2);
        ((api.androidx.transition.AutoTransition) self).init();
        return;
    }

    /** init()V */
    public static void init(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 1;
        ((api.androidx.transition.TransitionSet) self).setOrdering(i0);
        o1 = api.androidx.transition.Fade.$allocate();
        i2 = 2;
        ((api.androidx.transition.Fade) o1).$init(i2);
        o1 = ((api.androidx.transition.TransitionSet) self).addTransition(o1);
        o2 = api.androidx.transition.ChangeBounds.$allocate();
        ((api.androidx.transition.ChangeBounds) o2).$init();
        o1 = ((api.androidx.transition.TransitionSet) o1).addTransition(o2);
        o2 = api.androidx.transition.Fade.$allocate();
        ((api.androidx.transition.Fade) o2).$init(i0);
        ((api.androidx.transition.TransitionSet) o1).addTransition(o2);
        return;
    }
}
