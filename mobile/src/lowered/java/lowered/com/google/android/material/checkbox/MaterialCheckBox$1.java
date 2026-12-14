package lowered.com.google.android.material.checkbox;

/** com.google.android.material.checkbox.MaterialCheckBox$1 */
public final class MaterialCheckBox$1 {
    /** Lcom/google/android/material/checkbox/MaterialCheckBox; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/checkbox/MaterialCheckBox;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.checkbox.MaterialCheckBox$1) self).this$0 = arg1;
        ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) self).$parent$onAnimationEnd(arg1);
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox$1) self).this$0;
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) o0).buttonTintList;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o0);
                case 2:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) self).$parent$onAnimationStart(arg1);
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox$1) self).this$0;
                    o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) o0).buttonTintList;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.checkbox.MaterialCheckBox.access$000(o0);
                    o2 = ((api.com.google.android.material.checkbox.MaterialCheckBox$1) self).this$0;
                    o2 = ((api.com.google.android.material.checkbox.MaterialCheckBox) o2).buttonTintList;
                    i2 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
                    i0 = ((api.android.content.res.ColorStateList) o1).getColorForState(o0, i2);
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(arg1, i0);
                case 2:
                    return;
            }
        }
    }
}
