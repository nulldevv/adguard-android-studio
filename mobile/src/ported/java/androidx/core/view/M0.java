package androidx.core.view;

/** R8$$SyntheticClass */
public final class M0 implements android.view.WindowInsetsController.OnControllableInsetsChangedListener {
    public final androidx.core.view.WindowInsetsControllerCompat$Impl30 a;
    public final androidx.core.view.WindowInsetsControllerCompat$OnControllableInsetsChangedListener b;

    public M0(androidx.core.view.WindowInsetsControllerCompat$Impl30 impl30, androidx.core.view.WindowInsetsControllerCompat$OnControllableInsetsChangedListener onControllableInsetsChangedListener) {
        this.a = impl30;
        this.b = onControllableInsetsChangedListener;
    }

    public final void onControllableInsetsChanged(android.view.WindowInsetsController windowInsetsController, int value) {
        androidx.core.view.WindowInsetsControllerCompat$Impl30 impl30 = this.a;
        androidx.core.view.WindowInsetsControllerCompat$OnControllableInsetsChangedListener onControllableInsetsChangedListener = this.b;
        androidx.core.view.WindowInsetsControllerCompat$Impl30.a(impl30, onControllableInsetsChangedListener, windowInsetsController, value);
    }
}
