package lowered.com.google.android.material.circularreveal;

/** com.google.android.material.circularreveal.CircularRevealCompat$1 */
public final class CircularRevealCompat$1 {
    /** Lcom/google/android/material/circularreveal/CircularRevealWidget; */
    public Object val$view;

    /** <init>(Lcom/google/android/material/circularreveal/CircularRevealWidget;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.circularreveal.CircularRevealCompat$1) self).val$view = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.circularreveal.CircularRevealCompat$1) self).val$view;
        ((api.com.google.android.material.circularreveal.CircularRevealWidget) arg1).destroyCircularRevealCache();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.circularreveal.CircularRevealCompat$1) self).val$view;
        ((api.com.google.android.material.circularreveal.CircularRevealWidget) arg1).buildCircularRevealCache();
        return;
    }
}
