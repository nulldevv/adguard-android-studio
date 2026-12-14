package androidx.work.impl;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final androidx.work.impl.WorkerWrapper e;
    public final a6.a i;

    public j(androidx.work.impl.WorkerWrapper workerWrapper, a6.a item) {
        this.e = workerWrapper;
        this.i = item;
    }

    public final void run() {
        androidx.work.impl.WorkerWrapper workerWrapper = this.e;
        a6.a item = this.i;
        androidx.work.impl.WorkerWrapper.a(workerWrapper, item);
    }
}
