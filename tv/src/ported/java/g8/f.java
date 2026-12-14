package g8;

/** Semaphore.kt */
public final class f extends c8.C {
    public final java.util.concurrent.atomic.AtomicReferenceArray l;

    public f(long value, g8.f item, int value2) {
        super(value, (c8.C) item, value2);
        int value3 = g8.e.f();
        java.util.concurrent.atomic.AtomicReferenceArray atomicReferenceArray = new java.util.concurrent.atomic.AtomicReferenceArray(value3);
        this.l = atomicReferenceArray;
    }

    public int n() {
        return g8.e.f();
    }

    public void o(int value, Throwable throwable, r6.g item) {
        c8.F item2 = g8.e.c();
        java.util.concurrent.atomic.AtomicReferenceArray atomicReferenceArray = this.r();
        atomicReferenceArray.set(value, (Object) item2);
        this.p();
    }

    public final java.util.concurrent.atomic.AtomicReferenceArray r() {
        return this.l;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SemaphoreSegment[id=");
        long value = this.j;
        stringBuilder.append(value);
        stringBuilder.append(", hashCode=");
        int value2 = this.hashCode();
        stringBuilder.append(value2);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
