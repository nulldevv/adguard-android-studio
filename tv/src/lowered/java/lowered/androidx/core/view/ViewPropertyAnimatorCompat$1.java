package lowered.androidx.core.view;

/** androidx.core.view.ViewPropertyAnimatorCompat$1 */
public final class ViewPropertyAnimatorCompat$1 {
    /** Landroidx/core/view/ViewPropertyAnimatorCompat; */
    public Object this$0;
    /** Landroidx/core/view/ViewPropertyAnimatorListener; */
    public Object val$listener;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroidx/core/view/ViewPropertyAnimatorCompat;Landroidx/core/view/ViewPropertyAnimatorListener;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).this$0 = arg1;
        ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).val$listener = arg2;
        ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).val$view = arg3;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).val$listener;
        o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).val$view;
        ((api.androidx.core.view.ViewPropertyAnimatorListener) arg1).onAnimationCancel(o0);
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).val$listener;
        o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).val$view;
        ((api.androidx.core.view.ViewPropertyAnimatorListener) arg1).onAnimationEnd(o0);
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).val$listener;
        o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat$1) self).val$view;
        ((api.androidx.core.view.ViewPropertyAnimatorListener) arg1).onAnimationStart(o0);
        return;
    }
}
