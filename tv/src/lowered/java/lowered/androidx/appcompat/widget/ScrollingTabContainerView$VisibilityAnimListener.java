package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener */
public final class ScrollingTabContainerView$VisibilityAnimListener {
    public boolean mCanceled;
    public int mFinalVisibility;
    /** Landroidx/appcompat/widget/ScrollingTabContainerView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ScrollingTabContainerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).mCanceled = iA1;
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).mCanceled = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).mCanceled;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).this$0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) arg1).mVisibilityAnim = o0;
                    i0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).mFinalVisibility;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).this$0;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setVisibility(i0);
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).mCanceled = i0;
        return;
    }

    /** withFinalVisibility(Landroid/view/ViewPropertyAnimator;I)Landroidx/appcompat/widget/ScrollingTabContainerView$VisibilityAnimListener; */
    public static Object withFinalVisibility(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).mFinalVisibility = arg2;
        oA2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) self).this$0;
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) oA2).mVisibilityAnim = arg1;
        return self;
    }
}
