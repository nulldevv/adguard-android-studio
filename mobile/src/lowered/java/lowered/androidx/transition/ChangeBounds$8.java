package lowered.androidx.transition;

/** androidx.transition.ChangeBounds$8 */
public final class ChangeBounds$8 {
    public boolean mIsCanceled;
    /** Landroidx/transition/ChangeBounds; */
    public Object this$0;
    public int val$endBottom;
    public int val$endLeft;
    public int val$endRight;
    public int val$endTop;
    /** Landroid/graphics/Rect; */
    public Object val$finalClip;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroidx/transition/ChangeBounds;Landroid/view/View;Landroid/graphics/Rect;IIII)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, int arg7) throws Throwable {
        ((api.androidx.transition.ChangeBounds$8) self).this$0 = arg1;
        ((api.androidx.transition.ChangeBounds$8) self).val$view = arg2;
        ((api.androidx.transition.ChangeBounds$8) self).val$finalClip = arg3;
        ((api.androidx.transition.ChangeBounds$8) self).val$endLeft = arg4;
        ((api.androidx.transition.ChangeBounds$8) self).val$endTop = arg5;
        ((api.androidx.transition.ChangeBounds$8) self).val$endRight = arg6;
        ((api.androidx.transition.ChangeBounds$8) self).val$endBottom = arg7;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.transition.ChangeBounds$8) self).mIsCanceled = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.transition.ChangeBounds$8) self).mIsCanceled;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.transition.ChangeBounds$8) self).val$view;
                    o0 = ((api.androidx.transition.ChangeBounds$8) self).val$finalClip;
                    api.androidx.core.view.ViewCompat.setClipBounds(arg1, o0);
                    arg1 = ((api.androidx.transition.ChangeBounds$8) self).val$view;
                    i0 = ((api.androidx.transition.ChangeBounds$8) self).val$endLeft;
                    i1 = ((api.androidx.transition.ChangeBounds$8) self).val$endTop;
                    i2 = ((api.androidx.transition.ChangeBounds$8) self).val$endRight;
                    i3 = ((api.androidx.transition.ChangeBounds$8) self).val$endBottom;
                    api.androidx.transition.ViewUtils.setLeftTopRightBottom(arg1, i0, i1, i2, i3);
                case 2:
                    return;
            }
        }
    }
}
