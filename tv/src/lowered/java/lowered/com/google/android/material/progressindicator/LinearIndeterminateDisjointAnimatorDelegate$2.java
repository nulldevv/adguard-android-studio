package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$2 */
public final class LinearIndeterminateDisjointAnimatorDelegate$2 {
    /** Lcom/google/android/material/progressindicator/LinearIndeterminateDisjointAnimatorDelegate; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/progressindicator/LinearIndeterminateDisjointAnimatorDelegate;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$2) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.animation.AnimatorListenerAdapter) self).$parent$onAnimationEnd(arg1);
                    arg1 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$2) self).this$0;
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) arg1).cancelAnimatorImmediately();
                    arg1 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate$2) self).this$0;
                    o0 = ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) arg1).animatorCompleteCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.progressindicator.IndeterminateAnimatorDelegate) arg1).drawable;
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o0).onAnimationEnd(arg1);
                case 2:
                    return;
            }
        }
    }
}
