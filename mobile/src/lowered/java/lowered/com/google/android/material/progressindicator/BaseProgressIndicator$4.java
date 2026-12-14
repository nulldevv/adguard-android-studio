package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.BaseProgressIndicator$4 */
public final class BaseProgressIndicator$4 {
    /** Lcom/google/android/material/progressindicator/BaseProgressIndicator; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/progressindicator/BaseProgressIndicator;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator$4) self).this$0 = arg1;
        ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) self).$parent$onAnimationEnd(arg1);
                    arg1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator$4) self).this$0;
                    iA1 = api.com.google.android.material.progressindicator.BaseProgressIndicator.access$500(arg1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator$4) self).this$0;
                    i0 = api.com.google.android.material.progressindicator.BaseProgressIndicator.access$600(arg1);
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 2:
                    return;
            }
        }
    }
}
