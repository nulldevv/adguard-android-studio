package androidx.transition;

/** Visibility.java */
class Visibility$DisappearListener extends android.animation.AnimatorListenerAdapter implements androidx.transition.Transition$TransitionListener, androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat {
    boolean mCanceled;
    private final int mFinalVisibility;
    private boolean mLayoutSuppressed;
    private final android.view.ViewGroup mParent;
    private final boolean mSuppressLayout;
    private final android.view.View mView;

    public Visibility$DisappearListener(android.view.View view, int value, boolean flag) {
        super();
        this.mCanceled = false;
        this.mView = view;
        this.mFinalVisibility = value;
        android.view.ViewParent viewParent = view.getParent();
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) viewParent;
        this.mParent = viewGroup;
        this.mSuppressLayout = flag;
        this.suppressLayout(true);
    }

    private void hideViewWhenNotCanceled() {
        boolean flag = this.mCanceled;
        if (flag) {
            this.suppressLayout(false);
            return;
        }
        android.view.View view = this.mView;
        int value = this.mFinalVisibility;
        androidx.transition.ViewUtils.setTransitionVisibility(view, value);
        android.view.ViewGroup viewGroup = this.mParent;
        if (viewGroup == null) {
            this.suppressLayout(false);
            return;
        }
        ((android.view.View) viewGroup).invalidate();
        this.suppressLayout(false);
    }

    private void suppressLayout(boolean flag) {
        boolean flag2 = this.mSuppressLayout;
        if (!flag2) {
            return;
        }
        boolean flag3 = this.mLayoutSuppressed;
        if (flag3 == flag) {
            return;
        }
        android.view.ViewGroup viewGroup = this.mParent;
        if (viewGroup == null) {
            return;
        }
        this.mLayoutSuppressed = flag;
        androidx.transition.ViewGroupUtils.suppressLayout(viewGroup, flag);
    }

    public void onAnimationCancel(android.animation.Animator animator) {
        this.mCanceled = true;
    }

    public void onAnimationEnd(android.animation.Animator animator) {
        this.hideViewWhenNotCanceled();
    }

    public void onAnimationPause(android.animation.Animator animator) {
        boolean flag = this.mCanceled;
        if (flag) {
            return;
        }
        android.view.View view = this.mView;
        int value = this.mFinalVisibility;
        androidx.transition.ViewUtils.setTransitionVisibility(view, value);
    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationResume(android.animation.Animator animator) {
        boolean flag = this.mCanceled;
        if (flag) {
            return;
        }
        android.view.View view = this.mView;
        androidx.transition.ViewUtils.setTransitionVisibility(view, 0);
    }

    public void onAnimationStart(android.animation.Animator animator) {

    }

    public void onTransitionCancel(androidx.transition.Transition transition) {

    }

    public void onTransitionEnd(androidx.transition.Transition transition) {
        this.hideViewWhenNotCanceled();
        transition.removeListener((androidx.transition.Transition$TransitionListener) this);
    }

    public void onTransitionPause(androidx.transition.Transition transition) {
        this.suppressLayout(false);
    }

    public void onTransitionResume(androidx.transition.Transition transition) {
        this.suppressLayout(true);
    }

    public void onTransitionStart(androidx.transition.Transition transition) {

    }
}
