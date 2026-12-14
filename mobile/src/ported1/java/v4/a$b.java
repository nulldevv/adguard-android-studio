package v4;

/** Transition.kt */
public final class a$b implements android.transition.Transition.TransitionListener {
    public final v4.a a;

    public a$b(v4.a item) {
        this.a = item;
    }

    public void onTransitionCancel(android.transition.Transition transition) {

    }

    public void onTransitionEnd(android.transition.Transition transition) {
        v4.a item = this.a;
        t7.a item2 = v4.a.a(item);
        if (item2 == null) {
            return;
        }
        item2.invoke();
    }

    public void onTransitionPause(android.transition.Transition transition) {

    }

    public void onTransitionResume(android.transition.Transition transition) {

    }

    public void onTransitionStart(android.transition.Transition transition) {

    }
}
