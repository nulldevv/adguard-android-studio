package kotlinx.datetime;

import kotlinx.datetime.format.DateTimeFormat;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.UtcOffsetKt, reason: use source file name */
/* JADX INFO: compiled from: UtcOffset.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0007\u001a\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0000\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0001\u001a\u0018\u0010\u0006\u001a\u00020\u0007*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¨\u0006\b"}, m34209d2 = {"UtcOffset", "Lkotlinx/datetime/UtcOffset;", "getIsoUtcOffsetFormat", "Lkotlinx/datetime/format/DateTimeFormat;", "asTimeZone", "Lkotlinx/datetime/FixedOffsetTimeZone;", "format", "", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class UtcOffset2 {
    public static final UtcOffsetJvm UtcOffset() {
        return UtcOffsetJvm.INSTANCE.getZERO();
    }

    public static final TimeZoneJvm asTimeZone(UtcOffsetJvm utcOffsetJvm) {
        Intrinsics3.m34267g(utcOffsetJvm, "<this>");
        return new TimeZoneJvm(utcOffsetJvm);
    }

    public static final String format(UtcOffsetJvm utcOffsetJvm, DateTimeFormat<UtcOffsetJvm> format) {
        Intrinsics3.m34267g(utcOffsetJvm, "<this>");
        Intrinsics3.m34267g(format, "format");
        return format.format(utcOffsetJvm);
    }

    public static final DateTimeFormat<UtcOffsetJvm> getIsoUtcOffsetFormat() {
        return UtcOffsetJvm.Formats.INSTANCE.getISO();
    }
}
