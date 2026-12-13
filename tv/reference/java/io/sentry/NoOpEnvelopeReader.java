package io.sentry;

import java.io.InputStream;

/* JADX INFO: renamed from: io.sentry.y0, reason: use source file name */
/* JADX INFO: compiled from: NoOpEnvelopeReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpEnvelopeReader implements IEnvelopeReader {

    /* JADX INFO: renamed from: a */
    public static final NoOpEnvelopeReader f16102a = new NoOpEnvelopeReader();

    /* JADX INFO: renamed from: b */
    public static NoOpEnvelopeReader m18733b() {
        return f16102a;
    }

    @Override // io.sentry.IEnvelopeReader
    /* JADX INFO: renamed from: a */
    public SentryEnvelope mo16093a(InputStream inputStream) {
        return null;
    }
}
