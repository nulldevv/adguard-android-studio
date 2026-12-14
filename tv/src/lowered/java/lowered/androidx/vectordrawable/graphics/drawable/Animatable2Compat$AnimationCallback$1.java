package lowered.androidx.vectordrawable.graphics.drawable;

/** androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1 */
public final class Animatable2Compat$AnimationCallback$1 {
    /** Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback; */
    public Object this$0;

    /** <init>(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1) self).this$0 = arg1;
        ((api.android.graphics.drawable.Animatable2$AnimationCallback) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1) self).this$0;
        ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o0).onAnimationEnd(arg1);
        return;
    }

    /** onAnimationStart(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1) self).this$0;
        ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) o0).onAnimationStart(arg1);
        return;
    }
}
