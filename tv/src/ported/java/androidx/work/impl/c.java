package androidx.work.impl;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.work.impl.Processor e;
    public final W4.a i;
    public final androidx.work.impl.WorkerWrapper j;

    public c(androidx.work.impl.Processor processor, W4.a item, androidx.work.impl.WorkerWrapper workerWrapper) {
        this.e = processor;
        this.i = item;
        this.j = workerWrapper;
    }

    public final void run() {
        androidx.work.impl.Processor processor = this.e;
        W4.a item = this.i;
        androidx.work.impl.WorkerWrapper workerWrapper = this.j;
        androidx.work.impl.Processor.c(processor, item, workerWrapper);
    }
}
