package M8;

/** SequencesJVM.kt */
public final class a implements M8.h {
    public final java.util.concurrent.atomic.AtomicReference a;

    public a(M8.h sequence) {
        kotlin.jvm.internal.p.g((Object) sequence, "sequence");
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference((Object) sequence);
        this.a = atomicReference;
    }

    public java.util.Iterator iterator() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.a;
        Object object = atomicReference.getAndSet((Object) null);
        M8.h item = (M8.h) object;
        if (item == null) {
            IllegalStateException illegalStateException = new IllegalStateException("This sequence can be consumed only once.");
            throw illegalStateException;
        }
        return item.iterator();
    }
}
