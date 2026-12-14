package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class v implements androidx.core.os.CancellationSignal$OnCancelListener {
    public final androidx.fragment.app.SpecialEffectsController$Operation a;

    public v(androidx.fragment.app.SpecialEffectsController$Operation operation) {
        this.a = operation;
    }

    public final void onCancel() {
        androidx.fragment.app.SpecialEffectsController$Operation operation = this.a;
        androidx.fragment.app.SpecialEffectsController$Operation.a(operation);
    }
}
