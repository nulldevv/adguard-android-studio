package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentTransitionCompat21$5 */
public final class FragmentTransitionCompat21$5 {
    /** Landroidx/fragment/app/FragmentTransitionCompat21; */
    public Object this$0;
    /** Landroid/graphics/Rect; */
    public Object val$epicenter;

    /** <init>(Landroidx/fragment/app/FragmentTransitionCompat21;Landroid/graphics/Rect;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentTransitionCompat21$5) self).this$0 = arg1;
        ((api.androidx.fragment.app.FragmentTransitionCompat21$5) self).val$epicenter = arg2;
        ((api.android.transition.Transition$EpicenterCallback) self).$init();
        return;
    }

    /** onGetEpicenter(Landroid/transition/Transition;)Landroid/graphics/Rect; */
    public static Object onGetEpicenter(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.FragmentTransitionCompat21$5) self).val$epicenter;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.android.graphics.Rect) arg1).isEmpty();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.androidx.fragment.app.FragmentTransitionCompat21$5) self).val$epicenter;
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
