package lowered.androidx.core.view;

/** androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 */
public final class WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 {
    /** Landroidx/core/view/WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener; */
    public Object this$0;
    /** Landroidx/core/view/WindowInsetsAnimationCompat; */
    public Object val$anim;
    /** Landroid/view/View; */
    public Object val$v;

    /** <init>(Landroidx/core/view/WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener;Landroidx/core/view/WindowInsetsAnimationCompat;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2) self).this$0 = arg1;
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2) self).val$anim = arg2;
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2) self).val$v = arg3;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2) self).val$anim;
        i0 = 0x3f800000;
        ((api.androidx.core.view.WindowInsetsAnimationCompat) arg1).setFraction(Float.intBitsToFloat(i0));
        arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2) self).val$v;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2) self).val$anim;
        api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnEnd(arg1, o0);
        return;
    }
}
