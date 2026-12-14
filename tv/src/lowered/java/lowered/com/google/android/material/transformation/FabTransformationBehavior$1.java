package lowered.com.google.android.material.transformation;

/** com.google.android.material.transformation.FabTransformationBehavior$1 */
public final class FabTransformationBehavior$1 {
    /** Lcom/google/android/material/transformation/FabTransformationBehavior; */
    public Object this$0;
    /** Landroid/view/View; */
    public Object val$child;
    /** Landroid/view/View; */
    public Object val$dependency;
    public boolean val$expanded;

    /** <init>(Lcom/google/android/material/transformation/FabTransformationBehavior;ZLandroid/view/View;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).this$0 = arg1;
        ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$expanded = arg2;
        ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$child = arg3;
        ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$dependency = arg4;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$expanded;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$child;
                    i0 = 4;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$dependency;
                    i0 = 0x3f800000;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$dependency;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$expanded;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$child;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$dependency;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$1) self).val$dependency;
                    i0 = 4;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 2:
                    return;
            }
        }
    }
}
