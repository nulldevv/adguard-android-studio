package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.DefaultItemAnimator$6 */
public final class DefaultItemAnimator$6 {
    /** Landroidx/recyclerview/widget/DefaultItemAnimator; */
    public Object this$0;
    /** Landroid/view/ViewPropertyAnimator; */
    public Object val$animation;
    public int val$deltaX;
    public int val$deltaY;
    /** Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public Object val$holder;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroidx/recyclerview/widget/DefaultItemAnimator;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/view/View;ILandroid/view/ViewPropertyAnimator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$holder = arg2;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$deltaX = arg3;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$view = arg4;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$deltaY = arg5;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$animation = arg6;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$deltaX;
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$view;
                    ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(i0));
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$deltaY;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$view;
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
                case 4:
                    return;
            }
        }
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$animation;
        i0 = 0;
        o0 = null;
        ((api.android.view.ViewPropertyAnimator) arg1).setListener(o0);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$holder;
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) arg1).dispatchMoveFinished(o0);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).this$0;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) arg1).mMoveAnimations;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$holder;
        ((api.java.util.ArrayList) arg1).remove(o0);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).this$0;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) arg1).dispatchFinishedWhenDone();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$6) self).val$holder;
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) arg1).dispatchMoveStarting(o0);
        return;
    }
}
