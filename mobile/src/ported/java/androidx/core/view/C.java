package androidx.core.view;

/** R8$$SyntheticClass */
public final class C implements android.view.WindowInsetsController.OnControllableInsetsChangedListener {
    public final java.util.concurrent.atomic.AtomicBoolean a;

    public C(java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
        this.a = atomicBoolean;
    }

    public final void onControllableInsetsChanged(android.view.WindowInsetsController windowInsetsController, int value) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.a;
        androidx.core.view.SoftwareKeyboardControllerCompat$Impl30.b(atomicBoolean, windowInsetsController, value);
    }
}
