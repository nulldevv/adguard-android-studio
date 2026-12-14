package androidx.transition;

/** FragmentTransitionSupport.java */
class FragmentTransitionSupport$4 implements androidx.core.os.CancellationSignal$OnCancelListener {
    final androidx.transition.FragmentTransitionSupport this$0;
    final androidx.transition.Transition val$realTransition;

    public FragmentTransitionSupport$4(androidx.transition.FragmentTransitionSupport fragmentTransitionSupport, androidx.transition.Transition transition) {
        this.this$0 = fragmentTransitionSupport;
        this.val$realTransition = transition;
    }

    public void onCancel() {
        androidx.transition.Transition transition = this.val$realTransition;
        transition.cancel();
    }
}
