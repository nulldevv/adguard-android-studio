package androidx.transition;

/** TransitionSet.java */
class TransitionSet$TransitionSetListener extends androidx.transition.TransitionListenerAdapter {
    androidx.transition.TransitionSet mTransitionSet;

    public TransitionSet$TransitionSetListener(androidx.transition.TransitionSet transitionSet) {
        super();
        this.mTransitionSet = transitionSet;
    }

    public void onTransitionEnd(androidx.transition.Transition transition) {
        androidx.transition.TransitionSet transitionSet = this.mTransitionSet;
        int value = transitionSet.mCurrentListeners;
        int value2 = (value + -1);
        transitionSet.mCurrentListeners = value2;
        if (value2 != 0) {
            transition.removeListener((androidx.transition.Transition$TransitionListener) this);
            return;
        }
        transitionSet.mStarted = false;
        ((androidx.transition.Transition) transitionSet).end();
        transition.removeListener((androidx.transition.Transition$TransitionListener) this);
    }

    public void onTransitionStart(androidx.transition.Transition transition) {
        androidx.transition.TransitionSet transitionSet = this.mTransitionSet;
        boolean flag = transitionSet.mStarted;
        if (flag) {
            return;
        }
        ((androidx.transition.Transition) transitionSet).start();
        androidx.transition.TransitionSet transitionSet2 = this.mTransitionSet;
        transitionSet2.mStarted = true;
    }
}
