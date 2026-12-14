package y3;

/** Transition.kt */
public final class a$b implements android.transition.Transition.TransitionListener {
    public final y3.a a;

    public a$b(y3.a item) {
        this.a = item;
    }

    public void onTransitionCancel(android.transition.Transition transition) {

    }

    public void onTransitionEnd(android.transition.Transition transition) {
        y3.a item = this.a;
        B6.a item2 = y3.a.a(item);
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
