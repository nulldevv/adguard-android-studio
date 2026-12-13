package io.sentry;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.c2, reason: use source file name */
/* JADX INFO: compiled from: SentryExecutorService.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryExecutorService implements ISentryExecutorService {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f35177a;

    /* JADX INFO: renamed from: io.sentry.c2$b */
    /* JADX INFO: compiled from: SentryExecutorService.java */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e */
        public int f35178e;

        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryExecutorServiceThreadFactory-");
            int i10 = this.f35178e;
            this.f35178e = i10 + 1;
            sb.append(i10);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    public SentryExecutorService(ScheduledExecutorService scheduledExecutorService) {
        this.f35177a = scheduledExecutorService;
    }

    @Override // io.sentry.ISentryExecutorService
    /* JADX INFO: renamed from: a */
    public void mo30157a(long j10) {
        synchronized (this.f35177a) {
            if (!this.f35177a.isShutdown()) {
                this.f35177a.shutdown();
                try {
                    if (!this.f35177a.awaitTermination(j10, TimeUnit.MILLISECONDS)) {
                        this.f35177a.shutdownNow();
                    }
                } catch (InterruptedException unused) {
                    this.f35177a.shutdownNow();
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // io.sentry.ISentryExecutorService
    /* JADX INFO: renamed from: b */
    public Future<?> mo30158b(Runnable runnable, long j10) {
        return this.f35177a.schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    @Override // io.sentry.ISentryExecutorService
    public boolean isClosed() {
        boolean zIsShutdown;
        synchronized (this.f35177a) {
            zIsShutdown = this.f35177a.isShutdown();
        }
        return zIsShutdown;
    }

    @Override // io.sentry.ISentryExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f35177a.submit(runnable);
    }

    public SentryExecutorService() {
        this(Executors.newSingleThreadScheduledExecutor(new b()));
    }
}
