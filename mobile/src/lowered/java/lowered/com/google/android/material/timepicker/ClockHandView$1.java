package lowered.com.google.android.material.timepicker;

/** com.google.android.material.timepicker.ClockHandView$1 */
public final class ClockHandView$1 {
    /** Lcom/google/android/material/timepicker/ClockHandView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/timepicker/ClockHandView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.ClockHandView$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        ((api.android.animation.Animator) arg1).end();
        return;
    }
}
