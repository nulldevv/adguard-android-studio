package io.sentry;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.d1, reason: use source file name */
/* JADX INFO: compiled from: SamplingContext.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SamplingContext {

    /* JADX INFO: renamed from: a */
    public final TransactionContext f35235a;

    /* JADX INFO: renamed from: b */
    public final CustomSamplingContext f35236b;

    public SamplingContext(TransactionContext transactionContext, CustomSamplingContext customSamplingContext) {
        this.f35235a = (TransactionContext) Objects.m32754c(transactionContext, "transactionContexts is required");
        this.f35236b = customSamplingContext;
    }

    /* JADX INFO: renamed from: a */
    public TransactionContext m31684a() {
        return this.f35235a;
    }
}
