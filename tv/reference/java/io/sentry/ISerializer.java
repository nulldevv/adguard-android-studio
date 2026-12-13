package io.sentry;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.Z, reason: use source file name */
/* JADX INFO: compiled from: ISerializer.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ISerializer {
    /* JADX INFO: renamed from: a */
    <T> void mo15999a(T t9, Writer writer);

    /* JADX INFO: renamed from: b */
    void mo16000b(SentryEnvelope sentryEnvelope, OutputStream outputStream);

    /* JADX INFO: renamed from: c */
    <T> T mo16001c(Reader reader, Class<T> cls);

    /* JADX INFO: renamed from: d */
    SentryEnvelope mo16002d(InputStream inputStream);

    /* JADX INFO: renamed from: e */
    <T, R> T mo16003e(Reader reader, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2);

    /* JADX INFO: renamed from: f */
    String mo16004f(Map<String, Object> map);
}
