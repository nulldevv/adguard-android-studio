package com.adguard.mobile.multikit.common.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.p;
import t7.a;

/** AnimatedSwitch.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"},
    d2 = {"com/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class AnimatedSwitch$d extends AnimatorListenerAdapter {
    public final a a;

    public AnimatedSwitch$d(a value) {
        this.a = value;
    }

    public void onAnimationEnd(Animator animation) {
        p.g(animation, "animation");
        this.a.invoke();
    }
}
