package androidx.appcompat.app;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.appcompat.app.AppCompatDelegate$SerialExecutor e;
    public final Runnable i;

    public c(androidx.appcompat.app.AppCompatDelegate$SerialExecutor serialExecutor, Runnable runnable) {
        this.e = serialExecutor;
        this.i = runnable;
    }

    public final void run() {
        androidx.appcompat.app.AppCompatDelegate$SerialExecutor serialExecutor = this.e;
        Runnable runnable = this.i;
        androidx.appcompat.app.AppCompatDelegate$SerialExecutor.a(serialExecutor, runnable);
    }
}
