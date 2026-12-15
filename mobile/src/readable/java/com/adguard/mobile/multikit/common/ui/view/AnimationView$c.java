package com.adguard.mobile.multikit.common.ui.view;

import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;

/** AnimationView.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"},
    d2 = {"com/adguard/mobile/multikit/common/ui/view/AnimationView$c", "Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;", "Landroid/graphics/drawable/Drawable;", "drawable1", "Le7/E;", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class AnimationView$c extends Animatable2Compat$AnimationCallback {
    public final Drawable a;

    public AnimationView$c(Drawable drawable) {
        this.a = drawable;
    }

    public void onAnimationEnd(Drawable drawable1) {
        ((AnimatedVectorDrawableCompat)this.a).start();
    }
}
