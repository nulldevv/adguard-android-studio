package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** com.adguard.mobile.multikit.common.ui.extension.g$b */
public final class g$b {
    /** Landroid/graphics/drawable/Drawable; */
    public Object a;

    /** <init>(Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.extension.g$b) self).a = arg1;
        ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.extension.g$b) self).a;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.class);
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) arg1).start();
        return;
    }
}
