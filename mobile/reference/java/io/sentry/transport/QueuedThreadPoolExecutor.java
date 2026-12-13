package io.sentry.transport;

import io.sentry.DateUtils2;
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
/* JADX INFO: loaded from: classes3.dex */
public final class QueuedThreadPoolExecutor extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: m */
    public static final long f35832m = DateUtils2.m31816h(2000);

    /* JADX INFO: renamed from: e */
    public final int f35833e;

    /* JADX INFO: renamed from: i */
    public SentryDate f35834i;

    /* JADX INFO: renamed from: j */
    public final ILogger f35835j;

    /* JADX INFO: renamed from: k */
    public final SentryDateProvider f35836k;

    /* JADX INFO: renamed from: l */
    public final ReusableCountLatch f35837l;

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
        public T get(long j10, TimeUnit timeUnit) {
            throw new CancellationException();
        }
    }

    public QueuedThreadPoolExecutor(int i10, int i11, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, ILogger iLogger, SentryDateProvider sentryDateProvider) {
        super(i10, i10, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler);
        this.f35834i = null;
        this.f35837l = new ReusableCountLatch();
        this.f35833e = i11;
        this.f35835j = iLogger;
        this.f35836k = sentryDateProvider;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        try {
            super.afterExecute(runnable, th);
        } finally {
            this.f35837l.m32554a();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m32622f() {
        SentryDate sentryDate = this.f35834i;
        return sentryDate != null && this.f35836k.now().mo31830d(sentryDate) < f35832m;
    }

    /* JADX INFO: renamed from: i */
    public boolean m32623i() {
        return this.f35837l.m32555b() < this.f35833e;
    }

    /* JADX INFO: renamed from: n */
    public void m32624n(long j10) {
        try {
            this.f35837l.m32557d(j10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            this.f35835j.mo30036b(SentryLevel.ERROR, "Failed to wait till idle", e10);
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        if (m32623i()) {
            this.f35837l.m32556c();
            return super.submit(runnable);
        }
        this.f35834i = this.f35836k.now();
        this.f35835j.mo30037c(SentryLevel.WARNING, "Submit cancelled", new Object[0]);
        return new a();
    }
}
