package androidx.transition;

/** AnimatorUtils.java */
class AnimatorUtils {
    private AnimatorUtils() {}

    public static void addPauseListener(android.animation.Animator animator, android.animation.AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener((android.animation.Animator.AnimatorPauseListener) animatorListenerAdapter);
    }

    public static void pause(android.animation.Animator animator) {
        animator.pause();
    }

    public static void resume(android.animation.Animator animator) {
        animator.resume();
    }
}
