package io.sentry;

import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.d1, reason: use source file name */
/* JADX INFO: compiled from: SamplingContext.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SamplingContext {

    /* JADX INFO: renamed from: a */
    public final TransactionContext f15383a;

    /* JADX INFO: renamed from: b */
    public final CustomSamplingContext f15384b;

    public SamplingContext(TransactionContext transactionContext, CustomSamplingContext customSamplingContext) {
        this.f15383a = (TransactionContext) Objects.m18574c(transactionContext, "transactionContexts is required");
        this.f15384b = customSamplingContext;
    }

    /* JADX INFO: renamed from: a */
    public TransactionContext m17504a() {
        return this.f15383a;
    }
}
