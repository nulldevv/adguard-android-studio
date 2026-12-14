package lowered.com.google.android.material.transformation;

/** com.google.android.material.transformation.FabTransformationBehavior$3 */
public final class FabTransformationBehavior$3 {
    /** Lcom/google/android/material/transformation/FabTransformationBehavior; */
    public Object this$0;
    /** Lcom/google/android/material/circularreveal/CircularRevealWidget; */
    public Object val$circularRevealChild;
    /** Landroid/graphics/drawable/Drawable; */
    public Object val$icon;

    /** <init>(Lcom/google/android/material/transformation/FabTransformationBehavior;Lcom/google/android/material/circularreveal/CircularRevealWidget;Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.transformation.FabTransformationBehavior$3) self).this$0 = arg1;
        ((api.com.google.android.material.transformation.FabTransformationBehavior$3) self).val$circularRevealChild = arg2;
        ((api.com.google.android.material.transformation.FabTransformationBehavior$3) self).val$icon = arg3;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$3) self).val$circularRevealChild;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.circularreveal.CircularRevealWidget) arg1).setCircularRevealOverlayDrawable(o0);
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$3) self).val$circularRevealChild;
        o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior$3) self).val$icon;
        ((api.com.google.android.material.circularreveal.CircularRevealWidget) arg1).setCircularRevealOverlayDrawable(o0);
        return;
    }
}
