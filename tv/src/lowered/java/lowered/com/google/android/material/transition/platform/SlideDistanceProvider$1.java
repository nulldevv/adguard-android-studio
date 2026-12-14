package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.SlideDistanceProvider$1 */
public final class SlideDistanceProvider$1 {
    public float val$originalTranslation;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroid/view/View;F)V */
    public static void initialize(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.transition.platform.SlideDistanceProvider$1) self).val$view = arg1;
        ((api.com.google.android.material.transition.platform.SlideDistanceProvider$1) self).val$originalTranslation = Float.intBitsToFloat(bits2);
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.com.google.android.material.transition.platform.SlideDistanceProvider$1) self).val$view;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.SlideDistanceProvider$1) self).val$originalTranslation);
        ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(i0));
        return;
    }
}
