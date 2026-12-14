package androidx.work.impl;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final androidx.work.impl.WorkerWrapper e;
    public final W4.a i;

    public j(androidx.work.impl.WorkerWrapper workerWrapper, W4.a item) {
        this.e = workerWrapper;
        this.i = item;
    }

    public final void run() {
        androidx.work.impl.WorkerWrapper workerWrapper = this.e;
        W4.a item = this.i;
        androidx.work.impl.WorkerWrapper.a(workerWrapper, item);
    }
}
