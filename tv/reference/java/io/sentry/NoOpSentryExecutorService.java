package io.sentry;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: io.sentry.F0, reason: use source file name */
/* JADX INFO: compiled from: NoOpSentryExecutorService.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpSentryExecutorService implements ISentryExecutorService {

    /* JADX INFO: renamed from: a */
    public static final NoOpSentryExecutorService f14130a = new NoOpSentryExecutorService();

    /* JADX INFO: renamed from: e */
    public static ISentryExecutorService m15974e() {
        return f14130a;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m15975f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m15976g() {
        return null;
    }

    @Override // io.sentry.ISentryExecutorService
    /* JADX INFO: renamed from: b */
    public Future<?> mo15978b(Runnable runnable, long j9) {
        return new FutureTask(new Callable() { // from class: io.sentry.D0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NoOpSentryExecutorService.m15975f();
            }
        });
    }

    @Override // io.sentry.ISentryExecutorService
    public boolean isClosed() {
        return false;
    }

    @Override // io.sentry.ISentryExecutorService
    public Future<?> submit(Runnable runnable) {
        return new FutureTask(new Callable() { // from class: io.sentry.E0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NoOpSentryExecutorService.m15976g();
            }
        });
    }

    @Override // io.sentry.ISentryExecutorService
    /* JADX INFO: renamed from: a */
    public void mo15977a(long j9) {
    }
}
