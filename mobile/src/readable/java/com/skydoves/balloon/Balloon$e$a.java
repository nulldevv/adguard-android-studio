package com.skydoves.balloon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.skydoves.balloon.Balloon$e;

/** ViewExtension.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"},
    d2 = {"com/skydoves/balloon/extensions/ViewExtensionKt$circularUnRevealed$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "balloon_release"},
    k = 1,
    mv = {1, 4, 2}
)
public final class Balloon$e$a extends AnimatorListenerAdapter {
    public final Balloon$e a;

    public Balloon$e$a(Balloon$e value) {
        this.a = value;
    }

    public void onAnimationEnd(Animator animation) {
        super.onAnimationEnd(animation);
        this.a.j.invoke();
    }
}
