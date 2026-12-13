package io.sentry;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.G0, reason: use source file name */
/* JADX INFO: compiled from: NoOpSerializer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpSerializer implements ISerializer {

    /* JADX INFO: renamed from: a */
    public static final NoOpSerializer f14149a = new NoOpSerializer();

    /* JADX INFO: renamed from: g */
    public static NoOpSerializer m15998g() {
        return f14149a;
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: c */
    public <T> T mo16001c(Reader reader, Class<T> cls) {
        return null;
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: d */
    public SentryEnvelope mo16002d(InputStream inputStream) {
        return null;
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: e */
    public <T, R> T mo16003e(Reader reader, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        return null;
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: f */
    public String mo16004f(Map<String, Object> map) {
        return "";
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: a */
    public <T> void mo15999a(T t9, Writer writer) {
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: b */
    public void mo16000b(SentryEnvelope sentryEnvelope, OutputStream outputStream) {
    }
}
