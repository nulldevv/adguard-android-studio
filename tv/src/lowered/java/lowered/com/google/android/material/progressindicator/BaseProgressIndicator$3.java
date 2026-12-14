package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.BaseProgressIndicator$3 */
public final class BaseProgressIndicator$3 {
    /** Lcom/google/android/material/progressindicator/BaseProgressIndicator; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/progressindicator/BaseProgressIndicator;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator$3) self).this$0 = arg1;
        ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator$3) self).this$0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).setIndeterminate(i0);
        arg1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator$3) self).this$0;
        i0 = api.com.google.android.material.progressindicator.BaseProgressIndicator.access$300(arg1);
        o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator$3) self).this$0;
        i1 = api.com.google.android.material.progressindicator.BaseProgressIndicator.access$400(o1);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) arg1).setProgressCompat(i0, i1);
        return;
    }
}
