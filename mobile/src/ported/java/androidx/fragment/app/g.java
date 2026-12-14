package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class g implements Runnable {
    public final androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo e;
    public final androidx.fragment.app.SpecialEffectsController$Operation i;

    public g(androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo transitionInfo, androidx.fragment.app.SpecialEffectsController$Operation operation) {
        this.e = transitionInfo;
        this.i = operation;
    }

    public final void run() {
        androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo transitionInfo = this.e;
        androidx.fragment.app.SpecialEffectsController$Operation operation = this.i;
        androidx.fragment.app.DefaultSpecialEffectsController.h(transitionInfo, operation);
    }
}
