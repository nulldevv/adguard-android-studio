package io.sentry;

import java.util.List;

/* JADX INFO: renamed from: io.sentry.b3, reason: use source file name */
/* JADX INFO: compiled from: TransactionPerformanceCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public interface TransactionPerformanceCollector {
    /* JADX INFO: renamed from: a */
    void mo16041a(ISpan iSpan);

    /* JADX INFO: renamed from: b */
    void mo16042b(ISpan iSpan);

    /* JADX INFO: renamed from: c */
    List<PerformanceCollectionData> mo16043c(ITransaction iTransaction);

    void close();

    /* JADX INFO: renamed from: d */
    void mo16044d(ITransaction iTransaction);
}
