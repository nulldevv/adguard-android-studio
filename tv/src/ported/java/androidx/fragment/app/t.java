package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class t implements Runnable {
    public final androidx.fragment.app.SpecialEffectsController e;
    public final androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation i;

    public t(androidx.fragment.app.SpecialEffectsController specialEffectsController, androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation fragmentStateManagerOperation) {
        this.e = specialEffectsController;
        this.i = fragmentStateManagerOperation;
    }

    public final void run() {
        androidx.fragment.app.SpecialEffectsController specialEffectsController = this.e;
        androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation fragmentStateManagerOperation = this.i;
        androidx.fragment.app.SpecialEffectsController.a(specialEffectsController, fragmentStateManagerOperation);
    }
}
