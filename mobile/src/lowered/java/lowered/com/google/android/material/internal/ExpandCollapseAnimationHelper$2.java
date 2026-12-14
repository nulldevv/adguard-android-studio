package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.ExpandCollapseAnimationHelper$2 */
public final class ExpandCollapseAnimationHelper$2 {
    /** Lcom/google/android/material/internal/ExpandCollapseAnimationHelper; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/internal/ExpandCollapseAnimationHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper$2) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.com.google.android.material.internal.ExpandCollapseAnimationHelper$2) self).this$0;
        arg1 = api.com.google.android.material.internal.ExpandCollapseAnimationHelper.access$000(arg1);
        i0 = 8;
        ((api.android.view.View) arg1).setVisibility(i0);
        return;
    }
}
