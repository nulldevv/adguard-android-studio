package lowered.androidx.transition;

/** androidx.transition.ChangeBounds$10 */
public final class ChangeBounds$10 {
    /** Landroidx/transition/ChangeBounds; */
    public Object this$0;
    /** Landroid/graphics/drawable/BitmapDrawable; */
    public Object val$drawable;
    /** Landroid/view/ViewGroup; */
    public Object val$sceneRoot;
    public float val$transitionAlpha;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroidx/transition/ChangeBounds;Landroid/view/ViewGroup;Landroid/graphics/drawable/BitmapDrawable;Landroid/view/View;F)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        ((api.androidx.transition.ChangeBounds$10) self).this$0 = arg1;
        ((api.androidx.transition.ChangeBounds$10) self).val$sceneRoot = arg2;
        ((api.androidx.transition.ChangeBounds$10) self).val$drawable = arg3;
        ((api.androidx.transition.ChangeBounds$10) self).val$view = arg4;
        ((api.androidx.transition.ChangeBounds$10) self).val$transitionAlpha = Float.intBitsToFloat(bits5);
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.transition.ChangeBounds$10) self).val$sceneRoot;
        arg1 = api.androidx.transition.ViewUtils.getOverlay(arg1);
        o0 = ((api.androidx.transition.ChangeBounds$10) self).val$drawable;
        ((api.androidx.transition.ViewOverlayImpl) arg1).remove(o0);
        arg1 = ((api.androidx.transition.ChangeBounds$10) self).val$view;
        i0 = Float.floatToRawIntBits(((api.androidx.transition.ChangeBounds$10) self).val$transitionAlpha);
        api.androidx.transition.ViewUtils.setTransitionAlpha(arg1, Float.intBitsToFloat(i0));
        return;
    }
}
