package m3;

/** R8$$SyntheticClass */
public final class o implements Runnable {
    public final java.util.concurrent.atomic.AtomicReference e;
    public final m3.P i;

    public o(java.util.concurrent.atomic.AtomicReference atomicReference, m3.P item) {
        this.e = atomicReference;
        this.i = item;
    }

    public final void run() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.e;
        m3.P item = this.i;
        m3.q.b(atomicReference, item);
    }
}
