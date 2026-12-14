package p2;

/** R8$$SyntheticClass */
public final class n implements Runnable {
    public final java.util.concurrent.atomic.AtomicReference e;
    public final p2.O i;

    public n(java.util.concurrent.atomic.AtomicReference atomicReference, p2.O item) {
        this.e = atomicReference;
        this.i = item;
    }

    public final void run() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.e;
        p2.O item = this.i;
        p2.p.b(atomicReference, item);
    }
}
