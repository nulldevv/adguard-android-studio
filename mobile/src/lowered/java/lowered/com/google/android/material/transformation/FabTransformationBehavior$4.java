package lowered.com.google.android.material.transformation;

/** com.google.android.material.transformation.FabTransformationBehavior$4 */
public final class FabTransformationBehavior$4 {
    /** Lcom/google/android/material/transformation/FabTransformationBehavior; */
    public Object this$0;
    /** Lcom/google/android/material/circularreveal/CircularRevealWidget; */
    public Object val$circularRevealChild;

    /** <init>(Lcom/google/android/material/transformation/FabTransformationBehavior;Lcom/google/android/material/circularreveal/CircularRevealWidget;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.transformation.FabTransformationBehavior$4) self).this$0 = arg1;
        ((api.com.google.android.material.transformation.FabTransformationBehavior$4) self).val$circularRevealChild = arg2;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$4) self).val$circularRevealChild;
        arg1 = ((api.com.google.android.material.circularreveal.CircularRevealWidget) arg1).getRevealInfo();
        i0 = 0x7f7fffff;
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) arg1).radius = Float.intBitsToFloat(i0);
        o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior$4) self).val$circularRevealChild;
        ((api.com.google.android.material.circularreveal.CircularRevealWidget) o0).setRevealInfo(arg1);
        return;
    }
}
