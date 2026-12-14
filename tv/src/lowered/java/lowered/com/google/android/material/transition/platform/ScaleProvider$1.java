package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.ScaleProvider$1 */
public final class ScaleProvider$1 {
    public float val$originalScaleX;
    public float val$originalScaleY;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroid/view/View;FF)V */
    public static void initialize(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        ((api.com.google.android.material.transition.platform.ScaleProvider$1) self).val$view = arg1;
        ((api.com.google.android.material.transition.platform.ScaleProvider$1) self).val$originalScaleX = Float.intBitsToFloat(bits2);
        ((api.com.google.android.material.transition.platform.ScaleProvider$1) self).val$originalScaleY = Float.intBitsToFloat(bits3);
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.com.google.android.material.transition.platform.ScaleProvider$1) self).val$view;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.ScaleProvider$1) self).val$originalScaleX);
        ((api.android.view.View) arg1).setScaleX(Float.intBitsToFloat(i0));
        arg1 = ((api.com.google.android.material.transition.platform.ScaleProvider$1) self).val$view;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.ScaleProvider$1) self).val$originalScaleY);
        ((api.android.view.View) arg1).setScaleY(Float.intBitsToFloat(i0));
        return;
    }
}
