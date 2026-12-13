package io.sentry.cache;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* JADX INFO: renamed from: io.sentry.cache.g, reason: use source file name */
/* JADX INFO: compiled from: IEnvelopeCache.java */
/* JADX INFO: loaded from: classes2.dex */
public interface IEnvelopeCache extends Iterable<SentryEnvelope> {
    /* JADX INFO: renamed from: S */
    void mo16720S(SentryEnvelope sentryEnvelope, Hint hint);

    /* JADX INFO: renamed from: o */
    void mo17406o(SentryEnvelope sentryEnvelope);
}
