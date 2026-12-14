package com.adguard.mobile.multikit.common.ui.extension;

/** DrawableExtensions.kt */
public final class g {
    private g() {}

    public static final android.graphics.drawable.Drawable a(android.graphics.drawable.Drawable drawable) {
        kotlin.jvm.internal.p.g((Object) drawable, "<this>");
        android.graphics.drawable.Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return null;
        }
        android.graphics.drawable.Drawable drawable2 = constantState.newDrawable();
        if (drawable2 == null) {
            return null;
        }
        android.graphics.Rect rect = drawable.getBounds();
        drawable2.setBounds(rect);
        return drawable2;
    }

    public static final void b(android.graphics.drawable.Drawable drawable) {
        boolean flag = drawable instanceof android.graphics.drawable.AnimatedVectorDrawable;
        if (!flag) {
            boolean flag2 = drawable instanceof androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
            if (!flag2) {
                return;
            }
            androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) drawable;
            com.adguard.mobile.multikit.common.ui.extension.g$b item = new com.adguard.mobile.multikit.common.ui.extension.g$b(drawable);
            animatedVectorDrawableCompat.registerAnimationCallback((androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) item);
            animatedVectorDrawableCompat.start();
            return;
        }
        android.graphics.drawable.AnimatedVectorDrawable animatedVectorDrawable = (android.graphics.drawable.AnimatedVectorDrawable) drawable;
        com.adguard.mobile.multikit.common.ui.extension.g$a item2 = new com.adguard.mobile.multikit.common.ui.extension.g$a(drawable);
        animatedVectorDrawable.registerAnimationCallback((android.graphics.drawable.Animatable2.AnimationCallback) item2);
        animatedVectorDrawable.start();
    }
}
