package M4;

/** Animator.kt */
public final class e$a$b implements android.animation.Animator.AnimatorListener {
    public final M4.e$a a;

    public e$a$b(M4.e$a item) {
        this.a = item;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {
        M4.e$a item = this.a;
        t7.a item2 = M4.e$a.a(item);
        if (item2 == null) {
            return;
        }
        item2.invoke();
    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {

    }
}
