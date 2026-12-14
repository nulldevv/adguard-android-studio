package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.FastScroller$AnimatorListener */
public final class FastScroller$AnimatorListener {
    public boolean mCanceled;
    /** Landroidx/recyclerview/widget/FastScroller; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/FastScroller;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) self).mCanceled = iA1;
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) self).mCanceled = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) self).mCanceled;
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) self).mCanceled = i0;
                    return;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.FastScroller) arg1).mShowHideAnimator;
                    arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    i1 = 0;
                    o1 = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) self).this$0;
                    ((api.androidx.recyclerview.widget.FastScroller) arg1).mAnimationState = i0;
                    ((api.androidx.recyclerview.widget.FastScroller) arg1).setState(i0);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) self).this$0;
                    i0 = 2;
                    ((api.androidx.recyclerview.widget.FastScroller) arg1).mAnimationState = i0;
                    ((api.androidx.recyclerview.widget.FastScroller) arg1).requestRedraw();
                case 5:
                    return;
            }
        }
    }
}
