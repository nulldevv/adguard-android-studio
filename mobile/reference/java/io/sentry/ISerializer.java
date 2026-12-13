package io.sentry;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.Z, reason: use source file name */
/* JADX INFO: compiled from: ISerializer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ISerializer {
    /* JADX INFO: renamed from: a */
    <T> void mo30179a(T t10, Writer writer);

    /* JADX INFO: renamed from: b */
    void mo30180b(SentryEnvelope sentryEnvelope, OutputStream outputStream);

    /* JADX INFO: renamed from: c */
    <T> T mo30181c(Reader reader, Class<T> cls);

    /* JADX INFO: renamed from: d */
    SentryEnvelope mo30182d(InputStream inputStream);

    /* JADX INFO: renamed from: e */
    <T, R> T mo30183e(Reader reader, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2);

    /* JADX INFO: renamed from: f */
    String mo30184f(Map<String, Object> map);
}
