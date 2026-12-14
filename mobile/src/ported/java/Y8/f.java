package Y8;

/** Semaphore.kt */
public final class f extends U8.C {
    public final java.util.concurrent.atomic.AtomicReferenceArray l;

    public f(long value, Y8.f item, int value2) {
        super(value, (U8.C) item, value2);
        int value3 = Y8.e.f();
        java.util.concurrent.atomic.AtomicReferenceArray atomicReferenceArray = new java.util.concurrent.atomic.AtomicReferenceArray(value3);
        this.l = atomicReferenceArray;
    }

    public int n() {
        return Y8.e.f();
    }

    public void o(int value, Throwable throwable, j7.g item) {
        U8.F item2 = Y8.e.c();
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
