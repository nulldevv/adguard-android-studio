package io.sentry;

import io.sentry.util.Objects;
import io.sentry.util.StringUtils;
import java.util.UUID;

/* JADX INFO: renamed from: io.sentry.N2, reason: use source file name */
/* JADX INFO: compiled from: SpanId.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SpanId implements JsonSerializable3 {

    /* JADX INFO: renamed from: i */
    public static final SpanId f14208i = new SpanId(new UUID(0, 0));

    /* JADX INFO: renamed from: e */
    public final String f14209e;

    /* JADX INFO: renamed from: io.sentry.N2$a */
    /* JADX INFO: compiled from: SpanId.java */
    public static final class a implements JsonDeserializer2<SpanId> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpanId mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            return new SpanId(objectReader2.mo16113q());
        }
    }

    public SpanId(String str) {
        this.f14209e = (String) Objects.m18574c(str, "value is required");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SpanId.class != obj.getClass()) {
            return false;
        }
        return this.f14209e.equals(((SpanId) obj).f14209e);
    }

    public int hashCode() {
        return this.f14209e.hashCode();
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16122c(this.f14209e);
    }

    public String toString() {
        return this.f14209e;
    }

    public SpanId() {
        this(UUID.randomUUID());
    }

    public SpanId(UUID uuid) {
        this(StringUtils.m18601f(uuid.toString()).replace("-", "").substring(0, 16));
    }
}
