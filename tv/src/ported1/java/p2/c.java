package p2;

/** AtomicInt.android.kt */
public final class c {
    public final java.util.concurrent.atomic.AtomicInteger a;

    public c(int value) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(value);
        this.a = atomicInteger;
    }

    public final int a() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.a;
        return atomicInteger.get();
    }

    public final int b() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.a;
        return atomicInteger.getAndIncrement();
    }

    public final int c(int value) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.a;
        return atomicInteger.getAndSet(value);
    }

    public final void d(int value) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.a;
        atomicInteger.set(value);
    }
}
