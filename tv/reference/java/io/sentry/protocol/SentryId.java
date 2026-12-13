package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.StringUtils;
import java.util.UUID;

/* JADX INFO: renamed from: io.sentry.protocol.r, reason: use source file name */
/* JADX INFO: compiled from: SentryId.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryId implements JsonSerializable3 {

    /* JADX INFO: renamed from: i */
    public static final SentryId f15745i = new SentryId(new UUID(0, 0));

    /* JADX INFO: renamed from: e */
    public final UUID f15746e;

    /* JADX INFO: renamed from: io.sentry.protocol.r$a */
    /* JADX INFO: compiled from: SentryId.java */
    public static final class a implements JsonDeserializer2<SentryId> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryId mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            return new SentryId(objectReader2.mo16113q());
        }
    }

    public SentryId() {
        this((UUID) null);
    }

    /* JADX INFO: renamed from: a */
    public final UUID m18009a(String str) {
        if (str.length() == 32) {
            str = new StringBuilder(str).insert(8, "-").insert(13, "-").insert(18, "-").insert(23, "-").toString();
        }
        if (str.length() == 36) {
            return UUID.fromString(str);
        }
        throw new IllegalArgumentException("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: " + str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && SentryId.class == obj.getClass() && this.f15746e.compareTo(((SentryId) obj).f15746e) == 0;
    }

    public int hashCode() {
        return this.f15746e.hashCode();
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16122c(toString());
    }

    public String toString() {
        return StringUtils.m18601f(this.f15746e.toString()).replace("-", "");
    }

    public SentryId(UUID uuid) {
        this.f15746e = uuid == null ? UUID.randomUUID() : uuid;
    }

    public SentryId(String str) {
        this.f15746e = m18009a(StringUtils.m18601f(str));
    }
}
