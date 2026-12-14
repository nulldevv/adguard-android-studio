package com.adguard.mobile.multikit.common.ui.view.animation;

/** LottieAnimationView.kt */
public final class LottieAnimationView$a implements android.animation.Animator.AnimatorListener {
    public final com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView a;

    public LottieAnimationView$a(com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView) {
        this.a = lottieAnimationView;
    }

    public void onAnimationCancel(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }

    public void onAnimationEnd(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView = this.a;
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c item = com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.C(lottieAnimationView);
        boolean flag = item instanceof com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a;
        if (!flag) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView2 = this.a;
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.D(lottieAnimationView2);
    }

    public void onAnimationRepeat(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }

    public void onAnimationStart(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }
}
