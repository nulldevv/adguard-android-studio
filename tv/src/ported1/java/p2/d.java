package p2;

/** AtomicLong.android.kt */
public final class d {
    public final java.util.concurrent.atomic.AtomicLong a;

    public d(long value) {
        java.util.concurrent.atomic.AtomicLong atomicLong = new java.util.concurrent.atomic.AtomicLong(value);
        this.a = atomicLong;
    }

    public final long a() {
        java.util.concurrent.atomic.AtomicLong atomicLong = this.a;
        return atomicLong.incrementAndGet();
    }
}
