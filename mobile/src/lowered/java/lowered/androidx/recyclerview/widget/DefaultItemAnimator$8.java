package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.DefaultItemAnimator$8 */
public final class DefaultItemAnimator$8 {
    /** Landroidx/recyclerview/widget/DefaultItemAnimator; */
    public Object this$0;
    /** Landroidx/recyclerview/widget/DefaultItemAnimator$ChangeInfo; */
    public Object val$changeInfo;
    /** Landroid/view/View; */
    public Object val$newView;
    /** Landroid/view/ViewPropertyAnimator; */
    public Object val$newViewAnimation;

    /** <init>(Landroidx/recyclerview/widget/DefaultItemAnimator;Landroidx/recyclerview/widget/DefaultItemAnimator$ChangeInfo;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$changeInfo = arg2;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$newViewAnimation = arg3;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$newView = arg4;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$newViewAnimation;
        i0 = 0;
        o0 = null;
        ((api.android.view.ViewPropertyAnimator) arg1).setListener(o0);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$newView;
        i0 = 0x3f800000;
        ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$newView;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(i0));
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$newView;
        ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$changeInfo;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) o0).newHolder;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) arg1).dispatchChangeFinished(o0, i1);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).this$0;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) arg1).mChangeAnimations;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$changeInfo;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) o0).newHolder;
        ((api.java.util.ArrayList) arg1).remove(o0);
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).this$0;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator) arg1).dispatchFinishedWhenDone();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        arg1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$8) self).val$changeInfo;
        o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) o0).newHolder;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.SimpleItemAnimator) arg1).dispatchChangeStarting(o0, i1);
        return;
    }
}
