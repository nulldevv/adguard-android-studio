package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class b implements androidx.core.os.CancellationSignal$OnCancelListener {
    public final android.view.View a;
    public final androidx.fragment.app.DefaultSpecialEffectsController b;
    public final androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo c;
    public final androidx.fragment.app.SpecialEffectsController$Operation d;

    public b(android.view.View view, androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController, androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo animationInfo, androidx.fragment.app.SpecialEffectsController$Operation operation) {
        this.a = view;
        this.b = defaultSpecialEffectsController;
        this.c = animationInfo;
        this.d = operation;
    }

    public final void onCancel() {
        android.view.View view = this.a;
        androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController = this.b;
        androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo animationInfo = this.c;
        androidx.fragment.app.SpecialEffectsController$Operation operation = this.d;
        androidx.fragment.app.DefaultSpecialEffectsController.f(view, defaultSpecialEffectsController, animationInfo, operation);
    }
}
