package io.sentry;

import java.util.List;

/* JADX INFO: renamed from: io.sentry.K0, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransactionProfiler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpTransactionProfiler implements ITransactionProfiler {

    /* JADX INFO: renamed from: a */
    public static final NoOpTransactionProfiler f34030a = new NoOpTransactionProfiler();

    /* JADX INFO: renamed from: c */
    public static NoOpTransactionProfiler m30227c() {
        return f34030a;
    }

    @Override // io.sentry.ITransactionProfiler
    /* JADX INFO: renamed from: a */
    public ProfilingTraceData mo30228a(ITransaction iTransaction, List<PerformanceCollectionData> list, SentryOptions sentryOptions) {
        return null;
    }

    @Override // io.sentry.ITransactionProfiler
    public boolean isRunning() {
        return false;
    }

    @Override // io.sentry.ITransactionProfiler
    public void close() {
    }

    @Override // io.sentry.ITransactionProfiler
    public void start() {
    }

    @Override // io.sentry.ITransactionProfiler
    /* JADX INFO: renamed from: b */
    public void mo30229b(ITransaction iTransaction) {
    }
}
