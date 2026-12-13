package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.cache.IEnvelopeCache;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: io.sentry.transport.s, reason: use source file name */
/* JADX INFO: compiled from: NoOpEnvelopeCache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpEnvelopeCache implements IEnvelopeCache {

    /* JADX INFO: renamed from: e */
    public static final NoOpEnvelopeCache f15975e = new NoOpEnvelopeCache();

    /* JADX INFO: renamed from: a */
    public static NoOpEnvelopeCache m18439a() {
        return f15975e;
    }

    @Override // java.lang.Iterable
    public Iterator<SentryEnvelope> iterator() {
        return Collections.emptyIterator();
    }

    @Override // io.sentry.cache.IEnvelopeCache
    /* JADX INFO: renamed from: o */
    public void mo17406o(SentryEnvelope sentryEnvelope) {
    }

    @Override // io.sentry.cache.IEnvelopeCache
    /* JADX INFO: renamed from: S */
    public void mo16720S(SentryEnvelope sentryEnvelope, Hint hint) {
    }
}
