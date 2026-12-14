package androidx.core.view;

/** R8$$SyntheticClass */
public final class w implements Runnable {
    public final android.view.View e;

    public w(android.view.View view) {
        this.e = view;
    }

    public final void run() {
        android.view.View view = this.e;
        androidx.core.view.SoftwareKeyboardControllerCompat$Impl20.a(view);
    }
}
