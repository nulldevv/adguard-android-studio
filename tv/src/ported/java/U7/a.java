package U7;

/** SequencesJVM.kt */
public final class a implements U7.h {
    public final java.util.concurrent.atomic.AtomicReference a;

    public a(U7.h sequence) {
        kotlin.jvm.internal.p.f((Object) sequence, "sequence");
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference((Object) sequence);
        this.a = atomicReference;
    }

    public java.util.Iterator iterator() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.a;
        Object object = atomicReference.getAndSet((Object) null);
        U7.h item = (U7.h) object;
        if (item == null) {
            IllegalStateException illegalStateException = new IllegalStateException("This sequence can be consumed only once.");
            throw illegalStateException;
        }
        return item.iterator();
    }
}
