package io.sentry;

import java.util.List;

/* JADX INFO: renamed from: io.sentry.b3, reason: use source file name */
/* JADX INFO: compiled from: TransactionPerformanceCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public interface TransactionPerformanceCollector {
    /* JADX INFO: renamed from: a */
    void mo30221a(ISpan iSpan);

    /* JADX INFO: renamed from: b */
    void mo30222b(ISpan iSpan);

    /* JADX INFO: renamed from: c */
    List<PerformanceCollectionData> mo30223c(ITransaction iTransaction);

    void close();

    /* JADX INFO: renamed from: d */
    void mo30224d(ITransaction iTransaction);
}
