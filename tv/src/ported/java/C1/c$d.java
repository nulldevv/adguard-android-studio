package C1;

/** BaseSplashActivity.kt */
public final class c$d implements android.animation.Animator.AnimatorListener {
    public final kotlin.jvm.internal.F a;

    public c$d(kotlin.jvm.internal.F item) {
        this.a = item;
    }

    public void onAnimationCancel(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }

    public void onAnimationEnd(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }

    public void onAnimationRepeat(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }

    public void onAnimationStart(android.animation.Animator animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
        kotlin.jvm.internal.F item = this.a;
        Object object = item.e;
        android.view.View view = (android.view.View) object;
        if (view != null) {
            view.setAlpha(0.0f);
            return;
        }
    }
}
