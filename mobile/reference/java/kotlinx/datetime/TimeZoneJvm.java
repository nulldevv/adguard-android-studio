package kotlinx.datetime;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.time.ZoneId;
import kotlinx.datetime.descriptors.TimeZoneSerializers;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.FixedOffsetTimeZone, reason: use source file name */
/* JADX INFO: compiled from: TimeZoneJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"Lkotlinx/datetime/FixedOffsetTimeZone;", "Lkotlinx/datetime/TimeZone;", TypedValues.Cycle.S_WAVE_OFFSET, "Lkotlinx/datetime/UtcOffset;", "(Lkotlinx/datetime/UtcOffset;)V", "zoneId", "Ljava/time/ZoneId;", "(Lkotlinx/datetime/UtcOffset;Ljava/time/ZoneId;)V", "getOffset", "()Lkotlinx/datetime/UtcOffset;", "totalSeconds", "", "getTotalSeconds$annotations", "()V", "getTotalSeconds", "()I", "Companion", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
@Serializable(with = TimeZoneSerializers.class)
public final class TimeZoneJvm extends TimeZoneJvm2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final UtcOffsetJvm offset;

    /* JADX INFO: renamed from: kotlinx.datetime.FixedOffsetTimeZone$Companion, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TimeZoneJvm.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, m34209d2 = {"Lkotlinx/datetime/FixedOffsetTimeZone$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/FixedOffsetTimeZone;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<TimeZoneJvm> serializer() {
            return TimeZoneSerializers.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeZoneJvm(UtcOffsetJvm offset, ZoneId zoneId) {
        super(zoneId);
        Intrinsics3.m34267g(offset, "offset");
        Intrinsics3.m34267g(zoneId, "zoneId");
        this.offset = offset;
    }

    public final UtcOffsetJvm getOffset() {
        return this.offset;
    }

    public final int getTotalSeconds() {
        return this.offset.getTotalSeconds();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimeZoneJvm(UtcOffsetJvm offset) {
        this(offset, offset.getZoneOffset());
        Intrinsics3.m34267g(offset, "offset");
    }

    public static /* synthetic */ void getTotalSeconds$annotations() {
    }
}
