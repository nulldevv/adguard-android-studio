package androidx.fragment.app;

/** FragmentTransitionCompat21.java */
class FragmentTransitionCompat21$4 implements android.transition.Transition.TransitionListener {
    final androidx.fragment.app.FragmentTransitionCompat21 this$0;
    final Runnable val$transitionCompleteRunnable;

    public FragmentTransitionCompat21$4(androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat21, Runnable runnable) {
        this.this$0 = fragmentTransitionCompat21;
        this.val$transitionCompleteRunnable = runnable;
    }

    public void onTransitionCancel(android.transition.Transition transition) {

    }

    public void onTransitionEnd(android.transition.Transition transition) {
        Runnable runnable = this.val$transitionCompleteRunnable;
        runnable.run();
    }

    public void onTransitionPause(android.transition.Transition transition) {

    }

    public void onTransitionResume(android.transition.Transition transition) {

    }

    public void onTransitionStart(android.transition.Transition transition) {

    }
}
