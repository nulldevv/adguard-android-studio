package lowered.com.google.android.material.transformation;

/** com.google.android.material.transformation.ExpandableTransformationBehavior$1 */
public final class ExpandableTransformationBehavior$1 {
    /** Lcom/google/android/material/transformation/ExpandableTransformationBehavior; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/transformation/ExpandableTransformationBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transformation.ExpandableTransformationBehavior$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.transformation.ExpandableTransformationBehavior$1) self).this$0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.transformation.ExpandableTransformationBehavior.access$002(arg1, o0);
        return;
    }
}
