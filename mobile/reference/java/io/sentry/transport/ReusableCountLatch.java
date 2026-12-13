package io.sentry.transport;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/* JADX INFO: renamed from: io.sentry.transport.A, reason: use source file name */
/* JADX INFO: compiled from: ReusableCountLatch.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ReusableCountLatch {

    /* JADX INFO: renamed from: a */
    public final a f35792a;

    /* JADX INFO: renamed from: io.sentry.transport.A$a */
    /* JADX INFO: compiled from: ReusableCountLatch.java */
    public static final class a extends AbstractQueuedSynchronizer {
        public a(int i10) {
            setState(i10);
        }

        /* JADX INFO: renamed from: d */
        public final void m32561d() {
            releaseShared(1);
        }

        /* JADX INFO: renamed from: e */
        public final int m32562e() {
            return getState();
        }

        /* JADX INFO: renamed from: f */
        public final void m32563f() {
            int state;
            do {
                state = getState();
            } while (!compareAndSetState(state, state + 1));
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public int tryAcquireShared(int i10) {
            return getState() == 0 ? 1 : -1;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public boolean tryReleaseShared(int i10) {
            int state;
            int i11;
            do {
                state = getState();
                if (state == 0) {
                    return false;
                }
                i11 = state - 1;
            } while (!compareAndSetState(state, i11));
            return i11 == 0;
        }
    }

    public ReusableCountLatch(int i10) {
        if (i10 >= 0) {
            this.f35792a = new a(i10);
            return;
        }
        throw new IllegalArgumentException("negative initial count '" + i10 + "' is not allowed");
    }

    /* JADX INFO: renamed from: a */
    public void m32554a() {
        this.f35792a.m32561d();
    }

    /* JADX INFO: renamed from: b */
    public int m32555b() {
        return this.f35792a.m32562e();
    }

    /* JADX INFO: renamed from: c */
    public void m32556c() {
        this.f35792a.m32563f();
    }

    /* JADX INFO: renamed from: d */
    public boolean m32557d(long j10, TimeUnit timeUnit) {
        return this.f35792a.tryAcquireSharedNanos(1, timeUnit.toNanos(j10));
    }

    public ReusableCountLatch() {
        this(0);
    }
}
