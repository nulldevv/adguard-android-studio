package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.util.s, reason: use source file name */
/* JADX INFO: compiled from: Random.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Random implements Serializable {

    /* JADX INFO: renamed from: i */
    public static final AtomicLong f35873i = new AtomicLong(8682522807148012L);

    /* JADX INFO: renamed from: e */
    public final AtomicLong f35874e;

    public Random() {
        this(m32761e() ^ System.nanoTime());
    }

    /* JADX INFO: renamed from: a */
    public static long m32760a(long j10) {
        return (j10 ^ 25214903917L) & 281474976710655L;
    }

    /* JADX INFO: renamed from: e */
    public static long m32761e() {
        AtomicLong atomicLong;
        long j10;
        long j11;
        do {
            atomicLong = f35873i;
            j10 = atomicLong.get();
            j11 = 1181783497276652981L * j10;
        } while (!atomicLong.compareAndSet(j10, j11));
        return j11;
    }

    /* JADX INFO: renamed from: b */
    public final int m32762b(int i10) {
        long j10;
        long j11;
        AtomicLong atomicLong = this.f35874e;
        do {
            j10 = atomicLong.get();
            j11 = ((25214903917L * j10) + 11) & 281474976710655L;
        } while (!atomicLong.compareAndSet(j10, j11));
        return (int) (j11 >>> (48 - i10));
    }

    /* JADX INFO: renamed from: c */
    public double m32763c() {
        return ((((long) m32762b(26)) << 27) + ((long) m32762b(27))) * 1.1102230246251565E-16d;
    }

    /* JADX INFO: renamed from: d */
    public float m32764d() {
        return m32762b(24) / 1.6777216E7f;
    }

    public Random(long j10) {
        this.f35874e = new AtomicLong(m32760a(j10));
    }
}
