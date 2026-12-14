package androidx.appcompat.widget;

/** R8$$SyntheticClass */
public final class x implements android.window.OnBackInvokedCallback {
    public final Runnable a;

    public x(Runnable runnable) {
        this.a = runnable;
    }

    public final void onBackInvoked() {
        Runnable runnable = this.a;
        runnable.run();
    }
}
