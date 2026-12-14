package androidx.fragment.app;

/** FragmentAnim.java */
class FragmentAnim$AnimationOrAnimator {
    public final android.view.animation.Animation animation;
    public final android.animation.Animator animator;

    public FragmentAnim$AnimationOrAnimator(android.animation.Animator animator) {
        this.animation = null;
        this.animator = animator;
        if (animator == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Animator cannot be null");
            throw illegalStateException;
        }
    }

    public FragmentAnim$AnimationOrAnimator(android.view.animation.Animation animation) {
        this.animation = animation;
        this.animator = null;
        if (animation == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Animation cannot be null");
            throw illegalStateException;
        }
    }
}
