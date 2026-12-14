package h5;

/** Animator.kt */
public final class a$a implements android.animation.Animator.AnimatorListener {
    public final t7.a a;

    public a$a(t7.a item) {
        this.a = item;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {

    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {
        t7.a item = this.a;
        if (item == null) {
            return;
        }
        item.invoke();
    }
}
