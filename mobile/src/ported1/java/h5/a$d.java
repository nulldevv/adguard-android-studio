package h5;

/** Animator.kt */
public final class a$d implements android.animation.Animator.AnimatorListener {
    public final t7.a a;

    public a$d(t7.a item) {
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
