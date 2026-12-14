package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.ExpandCollapseAnimationHelper$1 */
public final class ExpandCollapseAnimationHelper$1 {
    /** Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/internal/ExpandCollapseAnimationHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper$1) self).this$0;
        arg1 = api.com.google.android.material.internal.ExpandCollapseAnimationHelper.access$000(arg1);
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setVisibility(i0);
        return;
    }
}
