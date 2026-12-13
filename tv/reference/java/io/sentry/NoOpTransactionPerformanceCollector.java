package io.sentry;

import java.util.List;

/* JADX INFO: renamed from: io.sentry.J0, reason: use source file name */
/* JADX INFO: compiled from: NoOpTransactionPerformanceCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpTransactionPerformanceCollector implements TransactionPerformanceCollector {

    /* JADX INFO: renamed from: a */
    public static final NoOpTransactionPerformanceCollector f14174a = new NoOpTransactionPerformanceCollector();

    /* JADX INFO: renamed from: e */
    public static NoOpTransactionPerformanceCollector m16040e() {
        return f14174a;
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: c */
    public List<PerformanceCollectionData> mo16043c(ITransaction iTransaction) {
        return null;
    }

    @Override // io.sentry.TransactionPerformanceCollector
    public void close() {
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: a */
    public void mo16041a(ISpan iSpan) {
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: b */
    public void mo16042b(ISpan iSpan) {
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: d */
    public void mo16044d(ITransaction iTransaction) {
    }
}
