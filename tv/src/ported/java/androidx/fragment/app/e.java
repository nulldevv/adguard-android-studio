package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class e implements Runnable {
    public final androidx.fragment.app.FragmentTransitionImpl e;
    public final android.view.View i;
    public final android.graphics.Rect j;

    public e(androidx.fragment.app.FragmentTransitionImpl fragmentTransitionImpl, android.view.View view, android.graphics.Rect rect) {
        this.e = fragmentTransitionImpl;
        this.i = view;
        this.j = rect;
    }

    public final void run() {
        androidx.fragment.app.FragmentTransitionImpl fragmentTransitionImpl = this.e;
        android.view.View view = this.i;
        android.graphics.Rect rect = this.j;
        androidx.fragment.app.DefaultSpecialEffectsController.i(fragmentTransitionImpl, view, rect);
    }
}
