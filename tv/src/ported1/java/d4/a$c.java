package d4;

/** Animator.kt */
public final class a$c implements android.animation.Animator.AnimatorListener {
    public final B6.a a;

    public a$c(B6.a item) {
        this.a = item;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {
        B6.a item = this.a;
        if (item == null) {
            return;
        }
        item.invoke();
    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {

    }
}
