package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.DefaultItemAnimator$5 */
public final class DefaultItemAnimator$5 {
    /** Landroidx/recyclerview/widget/DefaultItemAnimator; */
    public Object this$0;
    /** Landroid/view/ViewPropertyAnimator; */
    public Object val$animation;
    /** Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public Object val$holder;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroidx/recyclerview/widget/DefaultItemAnimator;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroid/view/View;Landroid/view/ViewPropertyAnimator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).val$holder = arg2;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).val$view = arg3;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).val$animation = arg4;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).val$view;
        i0 = 0x3f800000;
        ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).val$animation;
        i0 = 0;
        o0 = null;
        ((api.android.view.ViewPropertyAnimator) arg1).setListener(o0);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).val$holder;
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) arg1).dispatchAddFinished(o0);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).this$0;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) arg1).mAddAnimations;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).val$holder;
        ((api.java.util.ArrayList) arg1).remove(o0);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).this$0;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) arg1).dispatchFinishedWhenDone();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$5) self).val$holder;
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) arg1).dispatchAddStarting(o0);
        return;
    }
}
