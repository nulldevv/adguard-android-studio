package androidx.transition;

/** TransitionSet.java */
class TransitionSet$1 extends TransitionListenerAdapter {
    final TransitionSet this$0;
    final Transition val$nextTransition;

    public TransitionSet$1(TransitionSet this$0, Transition val$nextTransition) {
        this.this$0 = this$0;
        this.val$nextTransition = val$nextTransition;
    }

    public void onTransitionEnd(Transition transition) {
        this.val$nextTransition.runAnimators();
        transition.removeListener(this);
    }
}
