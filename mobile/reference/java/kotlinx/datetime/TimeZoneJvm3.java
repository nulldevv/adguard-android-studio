package kotlinx.datetime;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.time.DateTimeException;
import java.time.ZoneId;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt, reason: use source file name */
/* JADX INFO: compiled from: TimeZoneJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\n\u001a\u00020\u000b*\u00020\t2\u0006\u0010\f\u001a\u00020\u0006\u001a\u0012\u0010\r\u001a\u00020\u0006*\u00020\u000e2\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\r\u001a\u00020\u0006*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b\u001a\u0012\u0010\u0010\u001a\u00020\u000e*\u00020\u00062\u0006\u0010\b\u001a\u00020\t\u001a\u0014\u0010\u0010\u001a\u00020\u000e*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000bH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0011"}, m34209d2 = {"isFixedOffset", "", "Ljava/time/ZoneId;", "isFixedOffset$TimeZoneKt__TimeZoneJvmKt", "(Ljava/time/ZoneId;)Z", "atStartOfDayIn", "Lkotlinx/datetime/Instant;", "Lkotlinx/datetime/LocalDate;", "timeZone", "Lkotlinx/datetime/TimeZone;", "offsetAt", "Lkotlinx/datetime/UtcOffset;", "instant", "toInstant", "Lkotlinx/datetime/LocalDateTime;", TypedValues.Cycle.S_WAVE_OFFSET, "toLocalDateTime", "kotlinx-datetime"}, m34210k = 5, m34211mv = {1, 9, 0}, m34213xi = 48, m34214xs = "kotlinx/datetime/TimeZoneKt")
final /* synthetic */ class TimeZoneJvm3 {
    public static final Instant atStartOfDayIn(LocalDate localDate, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(localDate, "<this>");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return new Instant(localDate.getValue().atStartOfDay(timeZone.getZoneId()).toInstant());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFixedOffset$TimeZoneKt__TimeZoneJvmKt(ZoneId zoneId) {
        try {
            return zoneId.getRules().isFixedOffset();
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    public static final UtcOffsetJvm offsetAt(TimeZoneJvm2 timeZoneJvm2, Instant instant) {
        Intrinsics3.m34267g(timeZoneJvm2, "<this>");
        Intrinsics3.m34267g(instant, "instant");
        return new UtcOffsetJvm(timeZoneJvm2.getZoneId().getRules().getOffset(instant.getValue()));
    }

    public static final Instant toInstant(LocalDateTime localDateTime, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(localDateTime, "<this>");
        Intrinsics3.m34267g(timeZone, "timeZone");
        return new Instant(localDateTime.getValue().atZone(timeZone.getZoneId()).toInstant());
    }

    public static final LocalDateTime toLocalDateTime(Instant instant, TimeZoneJvm2 timeZone) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(timeZone, "timeZone");
        try {
            return new LocalDateTime(java.time.LocalDateTime.ofInstant(instant.getValue(), timeZone.getZoneId()));
        } catch (DateTimeException e10) {
            throw new DateTimeArithmeticException(e10);
        }
    }

    public static final Instant toInstant(LocalDateTime localDateTime, UtcOffsetJvm offset) {
        Intrinsics3.m34267g(localDateTime, "<this>");
        Intrinsics3.m34267g(offset, "offset");
        return new Instant(localDateTime.getValue().toInstant(offset.getZoneOffset()));
    }

    public static final LocalDateTime toLocalDateTime(Instant instant, UtcOffsetJvm offset) {
        Intrinsics3.m34267g(instant, "<this>");
        Intrinsics3.m34267g(offset, "offset");
        try {
            return new LocalDateTime(java.time.LocalDateTime.ofInstant(instant.getValue(), offset.getZoneOffset()));
        } catch (DateTimeException e10) {
            throw new DateTimeArithmeticException(e10);
        }
    }
}
