package io.sentry;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.fasterxml.jackson.core.JsonLocation;
import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.P2, reason: use source file name */
/* JADX INFO: compiled from: SpanStatus.java */
/* JADX INFO: loaded from: classes2.dex */
public enum SpanStatus implements JsonSerializable3 {
    OK(200, 299),
    CANCELLED(499),
    INTERNAL_ERROR(JsonLocation.MAX_CONTENT_SNIPPET),
    UNKNOWN(JsonLocation.MAX_CONTENT_SNIPPET),
    UNKNOWN_ERROR(JsonLocation.MAX_CONTENT_SNIPPET),
    INVALID_ARGUMENT(400),
    DEADLINE_EXCEEDED(TypedValues.Position.TYPE_PERCENT_HEIGHT),
    NOT_FOUND(404),
    ALREADY_EXISTS(409),
    PERMISSION_DENIED(TypedValues.Cycle.TYPE_ALPHA),
    RESOURCE_EXHAUSTED(429),
    FAILED_PRECONDITION(400),
    ABORTED(409),
    OUT_OF_RANGE(400),
    UNIMPLEMENTED(TypedValues.Position.TYPE_TRANSITION_EASING),
    UNAVAILABLE(TypedValues.Position.TYPE_PERCENT_WIDTH),
    DATA_LOSS(JsonLocation.MAX_CONTENT_SNIPPET),
    UNAUTHENTICATED(TypedValues.Cycle.TYPE_CURVE_FIT);

    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    /* JADX INFO: renamed from: io.sentry.P2$a */
    /* JADX INFO: compiled from: SpanStatus.java */
    public static final class a implements JsonDeserializer2<SpanStatus> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpanStatus mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            return SpanStatus.valueOf(objectReader2.mo16113q().toUpperCase(Locale.ROOT));
        }
    }

    SpanStatus(int i9) {
        this.minHttpStatusCode = i9;
        this.maxHttpStatusCode = i9;
    }

    public static SpanStatus fromHttpStatusCode(int i9) {
        for (SpanStatus spanStatus : values()) {
            if (spanStatus.matches(i9)) {
                return spanStatus;
            }
        }
        return null;
    }

    private boolean matches(int i9) {
        return i9 >= this.minHttpStatusCode && i9 <= this.maxHttpStatusCode;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16122c(name().toLowerCase(Locale.ROOT));
    }

    public static SpanStatus fromHttpStatusCode(Integer num, SpanStatus spanStatus) {
        SpanStatus spanStatusFromHttpStatusCode = num != null ? fromHttpStatusCode(num.intValue()) : spanStatus;
        return spanStatusFromHttpStatusCode != null ? spanStatusFromHttpStatusCode : spanStatus;
    }

    SpanStatus(int i9, int i10) {
        this.minHttpStatusCode = i9;
        this.maxHttpStatusCode = i10;
    }
}
