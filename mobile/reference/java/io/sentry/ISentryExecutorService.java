package io.sentry;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: io.sentry.Y, reason: use source file name */
/* JADX INFO: compiled from: ISentryExecutorService.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ISentryExecutorService {
    /* JADX INFO: renamed from: a */
    void mo30157a(long j10);

    /* JADX INFO: renamed from: b */
    Future<?> mo30158b(Runnable runnable, long j10);

    boolean isClosed();

    Future<?> submit(Runnable runnable);
}
