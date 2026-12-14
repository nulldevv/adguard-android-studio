package d4;

/** Animator.kt */
public final class a$d implements android.animation.Animator.AnimatorListener {
    public final B6.a a;

    public a$d(B6.a item) {
        this.a = item;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {

    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {
        B6.a item = this.a;
        if (item == null) {
            return;
        }
        item.invoke();
    }
}
