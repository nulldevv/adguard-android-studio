package androidx.transition;

/** FragmentTransitionSupport.java */
class FragmentTransitionSupport$5 implements androidx.transition.Transition$TransitionListener {
    final androidx.transition.FragmentTransitionSupport this$0;
    final Runnable val$transitionCompleteRunnable;

    public FragmentTransitionSupport$5(androidx.transition.FragmentTransitionSupport fragmentTransitionSupport, Runnable runnable) {
        this.this$0 = fragmentTransitionSupport;
        this.val$transitionCompleteRunnable = runnable;
    }

    public void onTransitionCancel(androidx.transition.Transition transition) {

    }

    public void onTransitionEnd(androidx.transition.Transition transition) {
        Runnable runnable = this.val$transitionCompleteRunnable;
        runnable.run();
    }

    public void onTransitionPause(androidx.transition.Transition transition) {

    }

    public void onTransitionResume(androidx.transition.Transition transition) {

    }

    public void onTransitionStart(androidx.transition.Transition transition) {

    }
}
