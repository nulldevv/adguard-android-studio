package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.cache.IEnvelopeCache;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: io.sentry.transport.s, reason: use source file name */
/* JADX INFO: compiled from: NoOpEnvelopeCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpEnvelopeCache implements IEnvelopeCache {

    /* JADX INFO: renamed from: e */
    public static final NoOpEnvelopeCache f35827e = new NoOpEnvelopeCache();

    /* JADX INFO: renamed from: a */
    public static NoOpEnvelopeCache m32619a() {
        return f35827e;
    }

    @Override // java.lang.Iterable
    public Iterator<SentryEnvelope> iterator() {
        return Collections.emptyIterator();
    }

    @Override // io.sentry.cache.IEnvelopeCache
    /* JADX INFO: renamed from: p */
    public void mo31586p(SentryEnvelope sentryEnvelope) {
    }

    @Override // io.sentry.cache.IEnvelopeCache
    /* JADX INFO: renamed from: R */
    public void mo30900R(SentryEnvelope sentryEnvelope, Hint hint) {
    }
}
