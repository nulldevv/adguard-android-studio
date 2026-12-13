package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;

/* JADX INFO: renamed from: io.sentry.rrweb.c, reason: use source file name */
/* JADX INFO: compiled from: RRWebEventType.java */
/* JADX INFO: loaded from: classes2.dex */
public enum RRWebEventType implements JsonSerializable3 {
    DomContentLoaded,
    Load,
    FullSnapshot,
    IncrementalSnapshot,
    Meta,
    Custom,
    Plugin;

    /* JADX INFO: renamed from: io.sentry.rrweb.c$a */
    /* JADX INFO: compiled from: RRWebEventType.java */
    public static final class a implements JsonDeserializer2<RRWebEventType> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RRWebEventType mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            return RRWebEventType.values()[objectReader2.mo16106e0()];
        }
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16120a(ordinal());
    }
}
