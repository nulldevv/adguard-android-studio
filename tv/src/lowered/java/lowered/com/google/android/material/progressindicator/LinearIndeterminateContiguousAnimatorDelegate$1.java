package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$1 */
public final class LinearIndeterminateContiguousAnimatorDelegate$1 {
    /** Lcom/google/android/material/progressindicator/LinearIndeterminateContiguousAnimatorDelegate; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/progressindicator/LinearIndeterminateContiguousAnimatorDelegate;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationRepeat(Landroid/animation/Animator;)V */
    public static void onAnimationRepeat(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.animation.AnimatorListenerAdapter) self).$parent$onAnimationRepeat(arg1);
        arg1 = ((api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$1) self).this$0;
        i0 = api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.access$000(arg1);
        i1 = 1;
        i0 = i0 + i1;
        o2 = ((api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$1) self).this$0;
        o2 = api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.access$100(o2);
        o2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o2).indicatorColors;
        i2 = java.lang.reflect.Array.getLength(o2);
        i0 = i0 % i2;
        api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.access$002(arg1, i0);
        arg1 = ((api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate$1) self).this$0;
        api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.access$202(arg1, i1);
        return;
    }
}
