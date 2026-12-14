package lowered.androidx.transition;

/** androidx.transition.ChangeClipBounds$1 */
public final class ChangeClipBounds$1 {
    /** Landroidx/transition/ChangeClipBounds; */
    public Object this$0;
    /** Landroid/view/View; */
    public Object val$endView;

    /** <init>(Landroidx/transition/ChangeClipBounds;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.ChangeClipBounds$1) self).this$0 = arg1;
        ((api.androidx.transition.ChangeClipBounds$1) self).val$endView = arg2;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.transition.ChangeClipBounds$1) self).val$endView;
        i0 = 0;
        o0 = null;
        api.androidx.core.view.ViewCompat.setClipBounds(arg1, o0);
        return;
    }
}
