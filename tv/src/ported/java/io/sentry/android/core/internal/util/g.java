package io.sentry.android.core.internal.util;

/** Debouncer.java */
public class g {
    public final long a;
    public final io.sentry.transport.p b;
    public final java.util.concurrent.atomic.AtomicInteger c;
    public final int d;
    public final java.util.concurrent.atomic.AtomicLong e;

    public g(io.sentry.transport.p item, long value, int value2) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.c = atomicInteger;
        java.util.concurrent.atomic.AtomicLong atomicLong = new java.util.concurrent.atomic.AtomicLong(0L);
        this.e = atomicLong;
        this.b = item;
        this.a = value;
        if (value2 > 0) {
            this.d = value2;
            return;
        }
        this.d = 1;
    }

    public boolean a() {
        io.sentry.transport.p item = this.b;
        long value = item.a();
        java.util.concurrent.atomic.AtomicLong atomicLong = this.e;
        long value2 = atomicLong.get();
        int value3 = Long.compare(value2, 0L);
        if (value3 == 0) {
            java.util.concurrent.atomic.AtomicInteger atomicInteger = this.c;
            atomicInteger.set(0);
            java.util.concurrent.atomic.AtomicLong atomicLong2 = this.e;
            atomicLong2.set(value);
            return false;
        }
        java.util.concurrent.atomic.AtomicLong atomicLong3 = this.e;
        long value4 = atomicLong3.get();
        long value5 = this.a;
        long value6 = (value4 + value5);
        int value7 = Long.compare(value6, value);
        if (value7 > 0) {
            java.util.concurrent.atomic.AtomicInteger atomicInteger2 = this.c;
            int value8 = atomicInteger2.incrementAndGet();
            int value9 = this.d;
            if (value8 >= value9) {
                java.util.concurrent.atomic.AtomicInteger atomicInteger3 = this.c;
                atomicInteger3.set(0);
                return true;
            }
            return false;
        }
        java.util.concurrent.atomic.AtomicInteger atomicInteger4 = this.c;
        atomicInteger4.set(0);
        java.util.concurrent.atomic.AtomicLong atomicLong4 = this.e;
        atomicLong4.set(value);
        return false;
    }
}
