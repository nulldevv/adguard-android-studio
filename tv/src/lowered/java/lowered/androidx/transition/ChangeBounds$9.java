package lowered.androidx.transition;

/** androidx.transition.ChangeBounds$9 */
public final class ChangeBounds$9 {
    public boolean mCanceled;
    /** Landroidx/transition/ChangeBounds; */
    public Object this$0;
    /** Landroid/view/ViewGroup; */
    public Object val$parent;

    /** <init>(Landroidx/transition/ChangeBounds;Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.transition.ChangeBounds$9) self).this$0 = arg1;
        ((api.androidx.transition.ChangeBounds$9) self).val$parent = arg2;
        ((api.androidx.transition.TransitionListenerAdapter) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.transition.ChangeBounds$9) self).mCanceled = iA1;
        return;
    }

    /** onTransitionCancel(Landroidx/transition/Transition;)V */
    public static void onTransitionCancel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        arg1 = ((api.androidx.transition.ChangeBounds$9) self).val$parent;
        i0 = 0;
        o0 = null;
        api.androidx.transition.ViewGroupUtils.suppressLayout(arg1, i0);
        iA1 = 1;
        ((api.androidx.transition.ChangeBounds$9) self).mCanceled = iA1;
        return;
    }

    /** onTransitionEnd(Landroidx/transition/Transition;)V */
    public static void onTransitionEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.ChangeBounds$9) self).mCanceled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.transition.ChangeBounds$9) self).val$parent;
                    i1 = 0;
                    o1 = null;
                    api.androidx.transition.ViewGroupUtils.suppressLayout(o0, i1);
                case 2:
                    ((api.androidx.transition.Transition) arg1).removeListener(self);
                    return;
            }
        }
    }

    /** onTransitionPause(Landroidx/transition/Transition;)V */
    public static void onTransitionPause(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.transition.ChangeBounds$9) self).val$parent;
        i0 = 0;
        o0 = null;
        api.androidx.transition.ViewGroupUtils.suppressLayout(arg1, i0);
        return;
    }

    /** onTransitionResume(Landroidx/transition/Transition;)V */
    public static void onTransitionResume(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.androidx.transition.ChangeBounds$9) self).val$parent;
        i0 = 1;
        api.androidx.transition.ViewGroupUtils.suppressLayout(arg1, i0);
        return;
    }
}
