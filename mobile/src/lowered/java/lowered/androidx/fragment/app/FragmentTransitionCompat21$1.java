package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentTransitionCompat21$1 */
public final class FragmentTransitionCompat21$1 {
    /** Landroidx/fragment/app/FragmentTransitionCompat21; */
    public Object this$0;
    /** Landroid/graphics/Rect; */
    public Object val$epicenter;

    /** <init>(Landroidx/fragment/app/FragmentTransitionCompat21;Landroid/graphics/Rect;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentTransitionCompat21$1) self).this$0 = arg1;
        ((api.androidx.fragment.app.FragmentTransitionCompat21$1) self).val$epicenter = arg2;
        ((api.android.transition.Transition$EpicenterCallback) self).$init();
        return;
    }

    /** onGetEpicenter(Landroid/transition/Transition;)Landroid/graphics/Rect; */
    public static Object onGetEpicenter(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.FragmentTransitionCompat21$1) self).val$epicenter;
        return arg1;
    }
}
