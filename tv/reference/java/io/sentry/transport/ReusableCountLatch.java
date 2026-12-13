package io.sentry.transport;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/* JADX INFO: renamed from: io.sentry.transport.A, reason: use source file name */
/* JADX INFO: compiled from: ReusableCountLatch.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ReusableCountLatch {

    /* JADX INFO: renamed from: a */
    public final a f15940a;

    /* JADX INFO: renamed from: io.sentry.transport.A$a */
    /* JADX INFO: compiled from: ReusableCountLatch.java */
    public static final class a extends AbstractQueuedSynchronizer {
        public a(int i9) {
            setState(i9);
        }

        /* JADX INFO: renamed from: d */
        public final void m18381d() {
            releaseShared(1);
        }

        /* JADX INFO: renamed from: e */
        public final int m18382e() {
            return getState();
        }

        /* JADX INFO: renamed from: f */
        public final void m18383f() {
            int state;
            do {
                state = getState();
            } while (!compareAndSetState(state, state + 1));
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public int tryAcquireShared(int i9) {
            return getState() == 0 ? 1 : -1;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public boolean tryReleaseShared(int i9) {
            int state;
            int i10;
            do {
                state = getState();
                if (state == 0) {
                    return false;
                }
                i10 = state - 1;
            } while (!compareAndSetState(state, i10));
            return i10 == 0;
        }
    }

    public ReusableCountLatch(int i9) {
        if (i9 >= 0) {
            this.f15940a = new a(i9);
            return;
        }
        throw new IllegalArgumentException("negative initial count '" + i9 + "' is not allowed");
    }

    /* JADX INFO: renamed from: a */
    public void m18374a() {
        this.f15940a.m18381d();
    }

    /* JADX INFO: renamed from: b */
    public int m18375b() {
        return this.f15940a.m18382e();
    }

    /* JADX INFO: renamed from: c */
    public void m18376c() {
        this.f15940a.m18383f();
    }

    /* JADX INFO: renamed from: d */
    public boolean m18377d(long j9, TimeUnit timeUnit) {
        return this.f15940a.tryAcquireSharedNanos(1, timeUnit.toNanos(j9));
    }

    public ReusableCountLatch() {
        this(0);
    }
}
