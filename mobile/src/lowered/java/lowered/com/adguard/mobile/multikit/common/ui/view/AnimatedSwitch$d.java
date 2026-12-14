package lowered.com.adguard.mobile.multikit.common.ui.view;

/** com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$d */
public final class AnimatedSwitch$d {
    /** Lt7/a; */
    public Object a;

    /** <init>(Lt7/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$d) self).a = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "animation";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$d) self).a;
        ((api.t7.a) arg1).invoke();
        return;
    }
}
