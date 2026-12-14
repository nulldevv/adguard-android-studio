package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$1 */
public final class DrawableWithAnimatedVisibilityChange$1 {
    /** Lcom/google/android/material/progressindicator/DrawableWithAnimatedVisibilityChange; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/progressindicator/DrawableWithAnimatedVisibilityChange;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        ((api.android.animation.AnimatorListenerAdapter) self).$parent$onAnimationStart(arg1);
        arg1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$1) self).this$0;
        api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.access$000(arg1);
        return;
    }
}
