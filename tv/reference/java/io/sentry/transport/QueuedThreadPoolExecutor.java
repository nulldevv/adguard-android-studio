package io.sentry.transport;

import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.SentryDate;
import io.sentry.SentryDateProvider;
import io.sentry.SentryLevel;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.transport.w, reason: use source file name */
/* JADX INFO: compiled from: QueuedThreadPoolExecutor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class QueuedThreadPoolExecutor extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: m */
    public static final long f15980m = DateUtils.m17636h(2000);

    /* JADX INFO: renamed from: e */
    public final int f15981e;

    /* JADX INFO: renamed from: i */
    public SentryDate f15982i;

    /* JADX INFO: renamed from: j */
    public final ILogger f15983j;

    /* JADX INFO: renamed from: k */
    public final SentryDateProvider f15984k;

    /* JADX INFO: renamed from: l */
    public final ReusableCountLatch f15985l;

    /* JADX INFO: renamed from: io.sentry.transport.w$a */
    /* JADX INFO: compiled from: QueuedThreadPoolExecutor.java */
    public static final class a<T> implements Future<T> {
        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z9) {
            return true;
        }

        @Override // java.util.concurrent.Future
        public T get() {
            throw new CancellationException();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public T get(long j9, TimeUnit timeUnit) {
            throw new CancellationException();
        }
    }

    public QueuedThreadPoolExecutor(int i9, int i10, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, ILogger iLogger, SentryDateProvider sentryDateProvider) {
        super(i9, i9, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler);
        this.f15982i = null;
        this.f15985l = new ReusableCountLatch();
        this.f15981e = i10;
        this.f15983j = iLogger;
        this.f15984k = sentryDateProvider;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        try {
            super.afterExecute(runnable, th);
        } finally {
            this.f15985l.m18374a();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m18442f() {
        SentryDate sentryDate = this.f15982i;
        return sentryDate != null && this.f15984k.now().mo17650e(sentryDate) < f15980m;
    }

    /* JADX INFO: renamed from: i */
    public boolean m18443i() {
        return this.f15985l.m18375b() < this.f15981e;
    }

    /* JADX INFO: renamed from: m */
    public void m18444m(long j9) {
        try {
            this.f15985l.m18377d(j9, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e9) {
            this.f15983j.mo15856b(SentryLevel.ERROR, "Failed to wait till idle", e9);
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        if (m18443i()) {
            this.f15985l.m18376c();
            return super.submit(runnable);
        }
        this.f15982i = this.f15984k.now();
        this.f15983j.mo15857c(SentryLevel.WARNING, "Submit cancelled", new Object[0]);
        return new a();
    }
}
