package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$1 */
public final class CircularIndeterminateAnimatorDelegate$1 {
    /** Lcom/google/android/material/progressindicator/CircularIndeterminateAnimatorDelegate; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/progressindicator/CircularIndeterminateAnimatorDelegate;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationRepeat(Landroid/animation/Animator;)V */
    public static void onAnimationRepeat(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        ((api.android.animation.AnimatorListenerAdapter) self).$parent$onAnimationRepeat(arg1);
        arg1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$1) self).this$0;
        i0 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$000(arg1);
        i0 = i0 + 4;
        o1 = ((api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate$1) self).this$0;
        o1 = api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$100(o1);
        o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o1).indicatorColors;
        i1 = java.lang.reflect.Array.getLength(o1);
        i0 = i0 % i1;
        api.com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.access$002(arg1, i0);
        return;
    }
}
