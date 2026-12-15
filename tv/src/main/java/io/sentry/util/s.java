package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/** Random.java */
public final class s implements Serializable {
    public static final AtomicLong i = new AtomicLong(8682522807148012L);
    public final AtomicLong e;

    public s() {
        this(e() ^ System.nanoTime());
    }

    public s(long number) {
        this.e = new AtomicLong(a(number));
    }

    public static long a(long number) {
        return (number ^ 25214903917L) & 281474976710655L;
    }

    public static long e() {
        long number;
        long number2;
        AtomicLong atomicLong;
        do {
            atomicLong = i;
            number = atomicLong.get();
            number2 = 1181783497276652981L * number;
        } while (!atomicLong.compareAndSet(number, number2));

        return number2;
    }

    public final int b(int number) {
        AtomicLong atomicLong = this.e;

        long number2;
        long number3;
        do {
            number2 = atomicLong.get();
            number3 = 25214903917L * number2 + 11L & 281474976710655L;
        } while (!atomicLong.compareAndSet(number2, number3));

        return (int)(number3 >>> 48 - number);
    }

    public double c() {
        return (((long)this.b(26) << 27) + this.b(27)) * 1.110223E-16F;
    }

    public float d() {
        return this.b(24) / 1.6777216E7F;
    }
}
