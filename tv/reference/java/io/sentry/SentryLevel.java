package io.sentry;

import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.h2, reason: use source file name */
/* JADX INFO: compiled from: SentryLevel.java */
/* JADX INFO: loaded from: classes2.dex */
public enum SentryLevel implements JsonSerializable3 {
    DEBUG,
    INFO,
    WARNING,
    ERROR,
    FATAL;

    /* JADX INFO: renamed from: io.sentry.h2$a */
    /* JADX INFO: compiled from: SentryLevel.java */
    public static final class a implements JsonDeserializer2<SentryLevel> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryLevel mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            return SentryLevel.valueOf(objectReader2.mo16113q().toUpperCase(Locale.ROOT));
        }
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16122c(name().toLowerCase(Locale.ROOT));
    }
}
