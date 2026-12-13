package kotlinx.datetime;

import java.time.DateTimeException;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Set;
import kotlinx.datetime.descriptors.TimeZoneSerializers2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.TimeZone, reason: use source file name */
/* JADX INFO: compiled from: TimeZoneJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\n\u0010\u0011\u001a\u00020\u0012*\u00020\u0013J\n\u0010\u0014\u001a\u00020\u0013*\u00020\u0012R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m19802d2 = {"Lkotlinx/datetime/TimeZone;", "", "zoneId", "Ljava/time/ZoneId;", "(Ljava/time/ZoneId;)V", "id", "", "getId", "()Ljava/lang/String;", "getZoneId$kotlinx_datetime", "()Ljava/time/ZoneId;", "equals", "", "other", "hashCode", "", "toString", "toInstant", "Lkotlinx/datetime/Instant;", "Lkotlinx/datetime/LocalDateTime;", "toLocalDateTime", "Companion", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
@Serializable(with = TimeZoneSerializers2.class)
public class TimeZoneJvm2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TimeZoneJvm UTC;
    private final ZoneId zoneId;

    /* JADX INFO: renamed from: kotlinx.datetime.TimeZone$Companion, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TimeZoneJvm.kt */
    @Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\tJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014HÆ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m19802d2 = {"Lkotlinx/datetime/TimeZone$Companion;", "", "()V", "UTC", "Lkotlinx/datetime/FixedOffsetTimeZone;", "getUTC", "()Lkotlinx/datetime/FixedOffsetTimeZone;", "availableZoneIds", "", "", "getAvailableZoneIds", "()Ljava/util/Set;", "currentSystemDefault", "Lkotlinx/datetime/TimeZone;", "of", "zoneId", "ofZone", "Ljava/time/ZoneId;", "ofZone$kotlinx_datetime", "serializer", "Lkotlinx/serialization/KSerializer;", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final TimeZoneJvm2 currentSystemDefault() {
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            Intrinsics.m19858e(zoneIdSystemDefault, "systemDefault(...)");
            return ofZone$kotlinx_datetime(zoneIdSystemDefault);
        }

        public final Set<String> getAvailableZoneIds() {
            Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
            Intrinsics.m19858e(availableZoneIds, "getAvailableZoneIds(...)");
            return availableZoneIds;
        }

        public final TimeZoneJvm getUTC() {
            return TimeZoneJvm2.UTC;
        }

        /* JADX INFO: renamed from: of */
        public final TimeZoneJvm2 m19877of(String zoneId) throws Exception {
            Intrinsics.m19859f(zoneId, "zoneId");
            try {
                ZoneId zoneIdOf = ZoneId.of(zoneId);
                Intrinsics.m19858e(zoneIdOf, "of(...)");
                return ofZone$kotlinx_datetime(zoneIdOf);
            } catch (Exception e9) {
                if (e9 instanceof DateTimeException) {
                    throw new IllegalTimeZoneException(e9);
                }
                throw e9;
            }
        }

        public final TimeZoneJvm2 ofZone$kotlinx_datetime(ZoneId zoneId) {
            Intrinsics.m19859f(zoneId, "zoneId");
            if (zoneId instanceof ZoneOffset) {
                return new TimeZoneJvm(new UtcOffsetJvm((ZoneOffset) zoneId));
            }
            if (!TimeZoneJvm3.isFixedOffset$TimeZoneKt__TimeZoneJvmKt(zoneId)) {
                return new TimeZoneJvm2(zoneId);
            }
            ZoneId zoneIdNormalized = zoneId.normalized();
            Intrinsics.m19857d(zoneIdNormalized, "null cannot be cast to non-null type java.time.ZoneOffset");
            return new TimeZoneJvm(new UtcOffsetJvm((ZoneOffset) zoneIdNormalized), zoneId);
        }

        public final KSerializer<TimeZoneJvm2> serializer() {
            return TimeZoneSerializers2.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ZoneOffset UTC2 = ZoneOffset.UTC;
        Intrinsics.m19858e(UTC2, "UTC");
        UTC = UtcOffset2.asTimeZone(new UtcOffsetJvm(UTC2));
    }

    public TimeZoneJvm2(ZoneId zoneId) {
        Intrinsics.m19859f(zoneId, "zoneId");
        this.zoneId = zoneId;
    }

    public boolean equals(Object other) {
        return this == other || ((other instanceof TimeZoneJvm2) && Intrinsics.m19854a(this.zoneId, ((TimeZoneJvm2) other).zoneId));
    }

    public final String getId() {
        String id = this.zoneId.getId();
        Intrinsics.m19858e(id, "getId(...)");
        return id;
    }

    /* JADX INFO: renamed from: getZoneId$kotlinx_datetime, reason: from getter */
    public final ZoneId getZoneId() {
        return this.zoneId;
    }

    public int hashCode() {
        return this.zoneId.hashCode();
    }

    public final Instant toInstant(LocalDateTime localDateTime) {
        Intrinsics.m19859f(localDateTime, "<this>");
        return TimeZoneKt.toInstant(localDateTime, this);
    }

    public final LocalDateTime toLocalDateTime(Instant instant) {
        Intrinsics.m19859f(instant, "<this>");
        return TimeZoneKt.toLocalDateTime(instant, this);
    }

    public String toString() {
        String string = this.zoneId.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }
}
