package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.util.s, reason: use source file name */
/* JADX INFO: compiled from: Random.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Random3 implements Serializable {

    /* JADX INFO: renamed from: i */
    public static final AtomicLong f16021i = new AtomicLong(8682522807148012L);

    /* JADX INFO: renamed from: e */
    public final AtomicLong f16022e;

    public Random3() {
        this(m18581e() ^ System.nanoTime());
    }

    /* JADX INFO: renamed from: a */
    public static long m18580a(long j9) {
        return (j9 ^ 25214903917L) & 281474976710655L;
    }

    /* JADX INFO: renamed from: e */
    public static long m18581e() {
        AtomicLong atomicLong;
        long j9;
        long j10;
        do {
            atomicLong = f16021i;
            j9 = atomicLong.get();
            j10 = 1181783497276652981L * j9;
        } while (!atomicLong.compareAndSet(j9, j10));
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public final int m18582b(int i9) {
        long j9;
        long j10;
        AtomicLong atomicLong = this.f16022e;
        do {
            j9 = atomicLong.get();
            j10 = ((25214903917L * j9) + 11) & 281474976710655L;
        } while (!atomicLong.compareAndSet(j9, j10));
        return (int) (j10 >>> (48 - i9));
    }

    /* JADX INFO: renamed from: c */
    public double m18583c() {
        return ((((long) m18582b(26)) << 27) + ((long) m18582b(27))) * 1.1102230246251565E-16d;
    }

    /* JADX INFO: renamed from: d */
    public float m18584d() {
        return m18582b(24) / 1.6777216E7f;
    }

    public Random3(long j9) {
        this.f16022e = new AtomicLong(m18580a(j9));
    }
}
