package io.sentry.cache;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* JADX INFO: renamed from: io.sentry.cache.g, reason: use source file name */
/* JADX INFO: compiled from: IEnvelopeCache.java */
/* JADX INFO: loaded from: classes3.dex */
public interface IEnvelopeCache extends Iterable<SentryEnvelope> {
    /* JADX INFO: renamed from: R */
    void mo30900R(SentryEnvelope sentryEnvelope, Hint hint);

    /* JADX INFO: renamed from: p */
    void mo31586p(SentryEnvelope sentryEnvelope);
}
