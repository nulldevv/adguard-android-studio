package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$2 */
public final class DrawableWithAnimatedVisibilityChange$2 {
    /** Lcom/google/android/material/progressindicator/DrawableWithAnimatedVisibilityChange; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/progressindicator/DrawableWithAnimatedVisibilityChange;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$2) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.animation.AnimatorListenerAdapter) self).$parent$onAnimationEnd(arg1);
        arg1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$2) self).this$0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.access$101(arg1, i0, i0);
        arg1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$2) self).this$0;
        api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.access$200(arg1);
        return;
    }
}
