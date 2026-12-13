package io.sentry;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: io.sentry.Y, reason: use source file name */
/* JADX INFO: compiled from: ISentryExecutorService.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ISentryExecutorService {
    /* JADX INFO: renamed from: a */
    void mo15977a(long j9);

    /* JADX INFO: renamed from: b */
    Future<?> mo15978b(Runnable runnable, long j9);

    boolean isClosed();

    Future<?> submit(Runnable runnable);
}
