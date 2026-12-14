package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.StateListAnimator$1 */
public final class StateListAnimator$1 {
    /** Lcom/google/android/material/internal/StateListAnimator; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/internal/StateListAnimator;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.StateListAnimator$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.StateListAnimator$1) self).this$0;
                    o1 = ((api.com.google.android.material.internal.StateListAnimator) o0).runningAnimator;
                    if (o1 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.internal.StateListAnimator) o0).runningAnimator = arg1;
                case 2:
                    return;
            }
        }
    }
}
