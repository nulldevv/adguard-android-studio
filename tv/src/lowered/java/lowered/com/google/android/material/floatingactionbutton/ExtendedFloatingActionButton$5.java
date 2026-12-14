package lowered.com.google.android.material.floatingactionbutton;

/** com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5 */
public final class ExtendedFloatingActionButton$5 {
    public boolean cancelled;
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton; */
    public Object this$0;
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback; */
    public Object val$callback;
    /** Lcom/google/android/material/floatingactionbutton/MotionStrategy; */
    public Object val$strategy;

    /** <init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/MotionStrategy;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).this$0 = arg1;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).val$strategy = arg2;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).val$callback = arg3;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).cancelled = iA1;
        arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).val$strategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) arg1).onAnimationCancel();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).val$strategy;
                    ((api.com.google.android.material.floatingactionbutton.MotionStrategy) arg1).onAnimationEnd();
                    iA1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).cancelled;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).val$strategy;
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).val$callback;
                    ((api.com.google.android.material.floatingactionbutton.MotionStrategy) arg1).onChange(o0);
                case 2:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).val$strategy;
        ((api.com.google.android.material.floatingactionbutton.MotionStrategy) o0).onAnimationStart(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$5) self).cancelled = iA1;
        return;
    }
}
