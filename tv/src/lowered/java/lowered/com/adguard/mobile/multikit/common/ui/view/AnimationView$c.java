package lowered.com.adguard.mobile.multikit.common.ui.view;

/** com.adguard.mobile.multikit.common.ui.view.AnimationView$c */
public final class AnimationView$c {
    /** Landroid/graphics/drawable/Drawable; */
    public Object a;

    /** <init>(Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$c) self).a = arg1;
        ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$c) self).a;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.class);
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) arg1).start();
        return;
    }
}
