package lowered.com.skydoves.balloon;

/** com.skydoves.balloon.Balloon$e$a */
public final class Balloon$e$a {
    /** Lcom/skydoves/balloon/Balloon$e; */
    public Object a;

    /** <init>(Lcom/skydoves/balloon/Balloon$e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.Balloon$e$a) self).a = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        ((api.android.animation.AnimatorListenerAdapter) self).$parent$onAnimationEnd(arg1);
        arg1 = ((api.com.skydoves.balloon.Balloon$e$a) self).a;
        arg1 = ((api.com.skydoves.balloon.Balloon$e) arg1).j;
        ((api.t7.a) arg1).invoke();
        return;
    }
}
