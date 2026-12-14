package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActionBarOverlayLayout$1 */
public final class ActionBarOverlayLayout$1 {
    /** Landroidx/appcompat/widget/ActionBarOverlayLayout; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActionBarOverlayLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout$1) self).this$0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) arg1).mCurrentActionBarTopAnimator = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) arg1).mAnimatingForFling = i0;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout$1) self).this$0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) arg1).mCurrentActionBarTopAnimator = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) arg1).mAnimatingForFling = i0;
        return;
    }
}
