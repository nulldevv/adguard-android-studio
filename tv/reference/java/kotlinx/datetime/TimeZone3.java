package kotlinx.datetime;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.TimeZoneKt__TimeZoneKt, reason: use source file name */
/* JADX INFO: compiled from: TimeZone.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005*\f\b\u0007\u0010\u0007\"\u00020\u00062\u00020\u0006¨\u0006\b"}, m19802d2 = {"Lkotlinx/datetime/Instant;", "Lkotlinx/datetime/TimeZone;", "timeZone", "Lkotlinx/datetime/UtcOffset;", "offsetIn", "(Lkotlinx/datetime/Instant;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/UtcOffset;", "Lkotlinx/datetime/FixedOffsetTimeZone;", "ZoneOffset", "kotlinx-datetime"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlinx/datetime/TimeZoneKt")
final /* synthetic */ class TimeZone3 {
    public static final UtcOffsetJvm offsetIn(Instant instant, TimeZoneJvm2 timeZone) {
        Intrinsics.m19859f(instant, "<this>");
        Intrinsics.m19859f(timeZone, "timeZone");
        return TimeZoneKt.offsetAt(timeZone, instant);
    }

    public static /* synthetic */ void ZoneOffset$annotations() {
    }
}
