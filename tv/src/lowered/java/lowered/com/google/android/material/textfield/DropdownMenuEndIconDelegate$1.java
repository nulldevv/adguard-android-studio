package lowered.com.google.android.material.textfield;

/** com.google.android.material.textfield.DropdownMenuEndIconDelegate$1 */
public final class DropdownMenuEndIconDelegate$1 {
    /** Lcom/google/android/material/textfield/DropdownMenuEndIconDelegate; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/textfield/DropdownMenuEndIconDelegate;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.DropdownMenuEndIconDelegate$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.DropdownMenuEndIconDelegate$1) self).this$0;
        ((api.com.google.android.material.textfield.EndIconDelegate) arg1).refreshIconState();
        arg1 = ((api.com.google.android.material.textfield.DropdownMenuEndIconDelegate$1) self).this$0;
        arg1 = api.com.google.android.material.textfield.DropdownMenuEndIconDelegate.access$000(arg1);
        ((api.android.animation.ValueAnimator) arg1).start();
        return;
    }
}
