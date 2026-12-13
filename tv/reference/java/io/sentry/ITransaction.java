package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;

/* JADX INFO: renamed from: io.sentry.b0, reason: use source file name */
/* JADX INFO: compiled from: ITransaction.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ITransaction extends ISpan {
    /* JADX INFO: renamed from: e */
    void mo15932e(SpanStatus spanStatus, boolean z9, Hint hint);

    String getName();

    /* JADX INFO: renamed from: l */
    Span2 mo15945l();

    /* JADX INFO: renamed from: n */
    SentryId mo15947n();

    /* JADX INFO: renamed from: p */
    void mo15949p();

    /* JADX INFO: renamed from: w */
    TransactionNameSource mo15956w();
}
