package N1;

/** BaseSplashActivity.kt */
public final class c$d implements android.animation.Animator.AnimatorListener {
    public final kotlin.jvm.internal.G a;

    public c$d(kotlin.jvm.internal.G item) {
        this.a = item;
    }

    public void onAnimationCancel(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
    }

    public void onAnimationEnd(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
    }

    public void onAnimationRepeat(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
    }

    public void onAnimationStart(android.animation.Animator animation) {
        kotlin.jvm.internal.p.g((Object) animation, "animation");
        kotlin.jvm.internal.G item = this.a;
        Object object = item.e;
        android.view.View view = (android.view.View) object;
        if (view != null) {
            view.setAlpha(0.0f);
            return;
        }
    }
}
