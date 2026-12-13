package io.sentry;

import java.util.List;

/* JADX INFO: renamed from: io.sentry.J0, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransactionPerformanceCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpTransactionPerformanceCollector implements TransactionPerformanceCollector {

    /* JADX INFO: renamed from: a */
    public static final NoOpTransactionPerformanceCollector f34026a = new NoOpTransactionPerformanceCollector();

    /* JADX INFO: renamed from: e */
    public static NoOpTransactionPerformanceCollector m30220e() {
        return f34026a;
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: c */
    public List<PerformanceCollectionData> mo30223c(ITransaction iTransaction) {
        return null;
    }

    @Override // io.sentry.TransactionPerformanceCollector
    public void close() {
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: a */
    public void mo30221a(ISpan iSpan) {
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: b */
    public void mo30222b(ISpan iSpan) {
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: d */
    public void mo30224d(ITransaction iTransaction) {
    }
}
