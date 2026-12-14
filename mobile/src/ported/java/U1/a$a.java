package U1;

/** AnimationOnboardingFragment.kt */
public final class a$a implements android.animation.Animator.AnimatorListener {
    public final t7.a a;
    public final U1.a b;

    public a$a(U1.a item, t7.a payload) {
        kotlin.jvm.internal.p.g((Object) payload, "payload");
        this.b = item;
        this.a = payload;
    }

    public void onAnimationCancel(android.animation.Animator animator) {
        kotlin.jvm.internal.p.g((Object) animator, "animator");
    }

    public void onAnimationEnd(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
        t7.a item = this.a;
        item.invoke();
        U1.a item2 = this.b;
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView = U1.a.B(item2);
        if (lottieAnimationView == null) {
            return;
        }
        ((com.airbnb.lottie.LottieAnimationView) lottieAnimationView).v((android.animation.Animator.AnimatorListener) this);
    }

    public void onAnimationRepeat(android.animation.Animator animator) {
        kotlin.jvm.internal.p.g((Object) animator, "animator");
    }

    public void onAnimationStart(android.animation.Animator animator) {
        kotlin.jvm.internal.p.g((Object) animator, "animator");
    }
}
