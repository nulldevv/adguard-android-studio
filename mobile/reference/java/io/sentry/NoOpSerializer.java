package io.sentry;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.G0, reason: use source file name */
/* JADX INFO: compiled from: NoOpSerializer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpSerializer implements ISerializer {

    /* JADX INFO: renamed from: a */
    public static final NoOpSerializer f34001a = new NoOpSerializer();

    /* JADX INFO: renamed from: g */
    public static NoOpSerializer m30178g() {
        return f34001a;
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: c */
    public <T> T mo30181c(Reader reader, Class<T> cls) {
        return null;
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: d */
    public SentryEnvelope mo30182d(InputStream inputStream) {
        return null;
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: e */
    public <T, R> T mo30183e(Reader reader, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        return null;
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: f */
    public String mo30184f(Map<String, Object> map) {
        return "";
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: a */
    public <T> void mo30179a(T t10, Writer writer) {
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: b */
    public void mo30180b(SentryEnvelope sentryEnvelope, OutputStream outputStream) {
    }
}
