package io.sentry;

import java.util.List;

/* JADX INFO: renamed from: io.sentry.c0, reason: use source file name */
/* JADX INFO: compiled from: ITransactionProfiler.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ITransactionProfiler {
    /* JADX INFO: renamed from: a */
    ProfilingTraceData mo16048a(ITransaction iTransaction, List<PerformanceCollectionData> list, SentryOptions sentryOptions);

    /* JADX INFO: renamed from: b */
    void mo16049b(ITransaction iTransaction);

    void close();

    boolean isRunning();

    void start();
}
