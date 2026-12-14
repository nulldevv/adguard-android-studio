package lowered.androidx.transition;

/** androidx.transition.ChangeBounds$7 */
public final class ChangeBounds$7 {
    /** Landroidx/transition/ChangeBounds$ViewBounds; */
    public Object mViewBounds;
    /** Landroidx/transition/ChangeBounds; */
    public Object this$0;
    /** Landroidx/transition/ChangeBounds$ViewBounds; */
    public Object val$viewBounds;

    /** <init>(Landroidx/transition/ChangeBounds;Landroidx/transition/ChangeBounds$ViewBounds;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.ChangeBounds$7) self).this$0 = arg1;
        ((api.androidx.transition.ChangeBounds$7) self).val$viewBounds = arg2;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        ((api.androidx.transition.ChangeBounds$7) self).mViewBounds = arg2;
        return;
    }
}
