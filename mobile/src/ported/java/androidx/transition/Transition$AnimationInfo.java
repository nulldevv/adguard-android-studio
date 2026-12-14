package androidx.transition;

/** Transition.java */
class Transition$AnimationInfo {
    String mName;
    androidx.transition.Transition mTransition;
    androidx.transition.TransitionValues mValues;
    android.view.View mView;
    androidx.transition.WindowIdImpl mWindowId;

    public Transition$AnimationInfo(android.view.View view, String text, androidx.transition.Transition transition, androidx.transition.WindowIdImpl windowIdImpl, androidx.transition.TransitionValues transitionValues) {
        this.mView = view;
        this.mName = text;
        this.mValues = transitionValues;
        this.mWindowId = windowIdImpl;
        this.mTransition = transition;
    }
}
