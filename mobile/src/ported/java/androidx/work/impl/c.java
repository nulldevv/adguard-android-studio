package androidx.work.impl;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.work.impl.Processor e;
    public final a6.a i;
    public final androidx.work.impl.WorkerWrapper j;

    public c(androidx.work.impl.Processor processor, a6.a item, androidx.work.impl.WorkerWrapper workerWrapper) {
        this.e = processor;
        this.i = item;
        this.j = workerWrapper;
    }

    public final void run() {
        androidx.work.impl.Processor processor = this.e;
        a6.a item = this.i;
        androidx.work.impl.WorkerWrapper workerWrapper = this.j;
        androidx.work.impl.Processor.c(processor, item, workerWrapper);
    }
}
