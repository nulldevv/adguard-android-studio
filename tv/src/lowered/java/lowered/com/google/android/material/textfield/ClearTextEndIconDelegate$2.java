package lowered.com.google.android.material.textfield;

/** com.google.android.material.textfield.ClearTextEndIconDelegate$2 */
public final class ClearTextEndIconDelegate$2 {
    /** Lcom/google/android/material/textfield/ClearTextEndIconDelegate; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/textfield/ClearTextEndIconDelegate;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.ClearTextEndIconDelegate$2) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.textfield.ClearTextEndIconDelegate$2) self).this$0;
        arg1 = ((api.com.google.android.material.textfield.EndIconDelegate) arg1).endLayout;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.textfield.EndCompoundLayout) arg1).setEndIconVisible(i0);
        return;
    }
}
