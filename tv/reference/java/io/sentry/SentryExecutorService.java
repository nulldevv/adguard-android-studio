package io.sentry;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.c2, reason: use source file name */
/* JADX INFO: compiled from: SentryExecutorService.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryExecutorService implements ISentryExecutorService {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f15325a;

    /* JADX INFO: renamed from: io.sentry.c2$b */
    /* JADX INFO: compiled from: SentryExecutorService.java */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e */
        public int f15326e;

        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryExecutorServiceThreadFactory-");
            int i9 = this.f15326e;
            this.f15326e = i9 + 1;
            sb.append(i9);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    public SentryExecutorService(ScheduledExecutorService scheduledExecutorService) {
        this.f15325a = scheduledExecutorService;
    }

    @Override // io.sentry.ISentryExecutorService
    /* JADX INFO: renamed from: a */
    public void mo15977a(long j9) {
        synchronized (this.f15325a) {
            if (!this.f15325a.isShutdown()) {
                this.f15325a.shutdown();
                try {
                    if (!this.f15325a.awaitTermination(j9, TimeUnit.MILLISECONDS)) {
                        this.f15325a.shutdownNow();
                    }
                } catch (InterruptedException unused) {
                    this.f15325a.shutdownNow();
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // io.sentry.ISentryExecutorService
    /* JADX INFO: renamed from: b */
    public Future<?> mo15978b(Runnable runnable, long j9) {
        return this.f15325a.schedule(runnable, j9, TimeUnit.MILLISECONDS);
    }

    @Override // io.sentry.ISentryExecutorService
    public boolean isClosed() {
        boolean zIsShutdown;
        synchronized (this.f15325a) {
            zIsShutdown = this.f15325a.isShutdown();
        }
        return zIsShutdown;
    }

    @Override // io.sentry.ISentryExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f15325a.submit(runnable);
    }

    public SentryExecutorService() {
        this(Executors.newSingleThreadScheduledExecutor(new b()));
    }
}
