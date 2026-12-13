package io.sentry;

import java.io.InputStream;

/* JADX INFO: renamed from: io.sentry.y0, reason: use source file name */
/* JADX INFO: compiled from: NoOpEnvelopeReader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpEnvelopeReader implements IEnvelopeReader {

    /* JADX INFO: renamed from: a */
    public static final NoOpEnvelopeReader f35954a = new NoOpEnvelopeReader();

    /* JADX INFO: renamed from: b */
    public static NoOpEnvelopeReader m32913b() {
        return f35954a;
    }

    @Override // io.sentry.IEnvelopeReader
    /* JADX INFO: renamed from: a */
    public SentryEnvelope mo30273a(InputStream inputStream) {
        return null;
    }
}
