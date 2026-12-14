package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final java.util.List e;
    public final androidx.fragment.app.SpecialEffectsController$Operation i;
    public final androidx.fragment.app.DefaultSpecialEffectsController j;

    public c(java.util.List list, androidx.fragment.app.SpecialEffectsController$Operation operation, androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController) {
        this.e = list;
        this.i = operation;
        this.j = defaultSpecialEffectsController;
    }

    public final void run() {
        java.util.List list = this.e;
        androidx.fragment.app.SpecialEffectsController$Operation operation = this.i;
        androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController = this.j;
        androidx.fragment.app.DefaultSpecialEffectsController.c(list, operation, defaultSpecialEffectsController);
    }
}
