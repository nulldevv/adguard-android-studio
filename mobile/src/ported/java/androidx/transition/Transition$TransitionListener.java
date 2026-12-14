package androidx.transition;

/** Transition.java */
public interface Transition$TransitionListener {
    void onTransitionCancel(androidx.transition.Transition transition);

    void onTransitionEnd(androidx.transition.Transition transition);

    void onTransitionPause(androidx.transition.Transition transition);

    void onTransitionResume(androidx.transition.Transition transition);

    void onTransitionStart(androidx.transition.Transition transition);
}
