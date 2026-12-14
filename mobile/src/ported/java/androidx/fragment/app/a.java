package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class a implements androidx.core.os.CancellationSignal$OnCancelListener {
    public final android.animation.Animator a;
    public final androidx.fragment.app.SpecialEffectsController$Operation b;

    public a(android.animation.Animator animator, androidx.fragment.app.SpecialEffectsController$Operation operation) {
        this.a = animator;
        this.b = operation;
    }

    public final void onCancel() {
        android.animation.Animator animator = this.a;
        androidx.fragment.app.SpecialEffectsController$Operation operation = this.b;
        androidx.fragment.app.DefaultSpecialEffectsController.e(animator, operation);
    }
}
