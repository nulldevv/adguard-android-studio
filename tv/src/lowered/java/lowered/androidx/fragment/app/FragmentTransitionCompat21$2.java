package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentTransitionCompat21$2 */
public final class FragmentTransitionCompat21$2 {
    /** Landroidx/fragment/app/FragmentTransitionCompat21; */
    public Object this$0;
    /** Ljava/util/ArrayList; */
    public Object val$exitingViews;
    /** Landroid/view/View; */
    public Object val$fragmentView;

    /** <init>(Landroidx/fragment/app/FragmentTransitionCompat21;Landroid/view/View;Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.fragment.app.FragmentTransitionCompat21$2) self).this$0 = arg1;
        ((api.androidx.fragment.app.FragmentTransitionCompat21$2) self).val$fragmentView = arg2;
        ((api.androidx.fragment.app.FragmentTransitionCompat21$2) self).val$exitingViews = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onTransitionCancel(Landroid/transition/Transition;)V */
    public static void onTransitionCancel(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onTransitionEnd(Landroid/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.transition.Transition) arg1).removeListener(self);
                    arg1 = ((api.androidx.fragment.app.FragmentTransitionCompat21$2) self).val$fragmentView;
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    arg1 = ((api.androidx.fragment.app.FragmentTransitionCompat21$2) self).val$exitingViews;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= iA1) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.fragment.app.FragmentTransitionCompat21$2) self).val$exitingViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    ((api.android.view.View) o2).setVisibility(i0);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onTransitionPause(Landroid/transition/Transition;)V */
    public static void onTransitionPause(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onTransitionResume(Landroid/transition/Transition;)V */
    public static void onTransitionResume(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onTransitionStart(Landroid/transition/Transition;)V */
    public static void onTransitionStart(Object self, Object arg1) throws Throwable {
        ((api.android.transition.Transition) arg1).removeListener(self);
        ((api.android.transition.Transition) arg1).addListener(self);
        return;
    }
}
