package lowered.com.google.android.material.textfield;

/** com.google.android.material.textfield.ClearTextEndIconDelegate$1 */
public final class ClearTextEndIconDelegate$1 {
    /** Lcom/google/android/material/textfield/ClearTextEndIconDelegate; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/textfield/ClearTextEndIconDelegate;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.ClearTextEndIconDelegate$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.com.google.android.material.textfield.ClearTextEndIconDelegate$1) self).this$0;
        arg1 = ((api.com.google.android.material.textfield.EndIconDelegate) arg1).endLayout;
        i0 = 1;
        ((api.com.google.android.material.textfield.EndCompoundLayout) arg1).setEndIconVisible(i0);
        return;
    }
}
