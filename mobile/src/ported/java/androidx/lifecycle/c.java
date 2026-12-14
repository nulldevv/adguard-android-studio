package androidx.lifecycle;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.lifecycle.DispatchQueue e;
    public final Runnable i;

    public c(androidx.lifecycle.DispatchQueue dispatchQueue, Runnable runnable) {
        this.e = dispatchQueue;
        this.i = runnable;
    }

    public final void run() {
        androidx.lifecycle.DispatchQueue dispatchQueue = this.e;
        Runnable runnable = this.i;
        androidx.lifecycle.DispatchQueue.a(dispatchQueue, runnable);
    }
}
