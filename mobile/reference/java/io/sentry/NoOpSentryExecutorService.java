package io.sentry;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: io.sentry.F0, reason: use source file name */
/* JADX INFO: compiled from: NoOpSentryExecutorService.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpSentryExecutorService implements ISentryExecutorService {

    /* JADX INFO: renamed from: a */
    public static final NoOpSentryExecutorService f33982a = new NoOpSentryExecutorService();

    /* JADX INFO: renamed from: e */
    public static ISentryExecutorService m30154e() {
        return f33982a;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m30155f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m30156g() {
        return null;
    }

    @Override // io.sentry.ISentryExecutorService
    /* JADX INFO: renamed from: b */
    public Future<?> mo30158b(Runnable runnable, long j10) {
        return new FutureTask(new Callable() { // from class: io.sentry.D0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NoOpSentryExecutorService.m30155f();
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
                return NoOpSentryExecutorService.m30156g();
            }
        });
    }

    @Override // io.sentry.ISentryExecutorService
    /* JADX INFO: renamed from: a */
    public void mo30157a(long j10) {
    }
}
