package io.sentry;

import io.sentry.util.Objects;
import io.sentry.util.StringUtils;
import java.util.UUID;

/* JADX INFO: renamed from: io.sentry.N2, reason: use source file name */
/* JADX INFO: compiled from: SpanId.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SpanId implements JsonSerializable3 {

    /* JADX INFO: renamed from: i */
    public static final SpanId f34060i = new SpanId(new UUID(0, 0));

    /* JADX INFO: renamed from: e */
    public final String f34061e;

    /* JADX INFO: renamed from: io.sentry.N2$a */
    /* JADX INFO: compiled from: SpanId.java */
    public static final class a implements JsonDeserializer2<SpanId> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpanId mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            return new SpanId(objectReader2.mo30295s());
        }
    }

    public SpanId(String str) {
        this.f34061e = (String) Objects.m32754c(str, "value is required");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SpanId.class != obj.getClass()) {
            return false;
        }
        return this.f34061e.equals(((SpanId) obj).f34061e);
    }

    public int hashCode() {
        return this.f34061e.hashCode();
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30302c(this.f34061e);
    }

    public String toString() {
        return this.f34061e;
    }

    public SpanId() {
        this(UUID.randomUUID());
    }

    public SpanId(UUID uuid) {
        this(StringUtils.m32781f(uuid.toString()).replace("-", "").substring(0, 16));
    }
}
