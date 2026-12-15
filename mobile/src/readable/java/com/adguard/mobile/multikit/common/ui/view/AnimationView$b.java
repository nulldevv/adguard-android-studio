package com.adguard.mobile.multikit.common.ui.view;

import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Animatable2.AnimationCallback;
import k3.a;
import k5.d;
import kotlin.jvm.internal.p;

/** AnimationView.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"},
    d2 = {"com/adguard/mobile/multikit/common/ui/view/AnimationView$b", "Landroid/graphics/drawable/Animatable2$AnimationCallback;", "Landroid/graphics/drawable/Drawable;", "drawable", "Le7/E;", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class AnimationView$b extends AnimationCallback {
    public final Drawable a;
    public final AnimationView b;

    public AnimationView$b(Drawable drawable, AnimationView animationView) {
        this.a = drawable;
        this.b = animationView;
    }

    public static void a(AnimationView animationView, Drawable drawable) {
        b(animationView, drawable);
    }

    public static final void b(AnimationView animationView, Drawable drawable) {
        p.g(animationView, "this$0");
        p.g(drawable, "$animatedDrawable");
        if (AnimationView.a(animationView)) {
            ((AnimatedVectorDrawable)drawable).start();
        }
    }

    public void onAnimationEnd(Drawable drawable) {
        if (k3.a.a.e()) {
            ((AnimatedVectorDrawable)this.a).start();
        } else {
            AnimationView animationView = this.b;
            animationView.post(new d(animationView, this.a));
        }
    }
}
