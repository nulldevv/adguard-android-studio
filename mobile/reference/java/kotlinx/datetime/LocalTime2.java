package kotlinx.datetime;

import java.time.Month;
import kotlinx.datetime.format.DateTimeFormat;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.LocalTimeKt, reason: use source file name */
/* JADX INFO: compiled from: LocalTime.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a$\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006\u001a(\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\t\u001a\u00060\nj\u0002`\u000b2\b\b\u0002\u0010\b\u001a\u00020\u0006\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\f\u001a\u00020\r\u001a\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0010\u001a\u00020\u0002*\u00020\u000fH\u0007¨\u0006\u0011"}, m34209d2 = {"getIsoTimeFormat", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalTime;", "atDate", "Lkotlinx/datetime/LocalDateTime;", "year", "", "monthNumber", "dayOfMonth", "month", "Ljava/time/Month;", "Lkotlinx/datetime/Month;", "date", "Lkotlinx/datetime/LocalDate;", "format", "", "toLocalTime", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class LocalTime2 {
    public static final LocalDateTime atDate(LocalTime localTime, int i10, int i11, int i12) {
        Intrinsics3.m34267g(localTime, "<this>");
        return new LocalDateTime(i10, i11, i12, localTime.getHour(), localTime.getMinute(), localTime.getSecond(), localTime.getNanosecond());
    }

    public static /* synthetic */ LocalDateTime atDate$default(LocalTime localTime, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        return atDate(localTime, i10, i11, i12);
    }

    public static final String format(LocalTime localTime, DateTimeFormat<LocalTime> format) {
        Intrinsics3.m34267g(localTime, "<this>");
        Intrinsics3.m34267g(format, "format");
        return format.format(localTime);
    }

    public static final DateTimeFormat<LocalTime> getIsoTimeFormat() {
        return LocalTime.Formats.INSTANCE.getISO();
    }

    public static final LocalTime toLocalTime(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return LocalTime.Companion.parse$default(LocalTime.INSTANCE, str, null, 2, null);
    }

    public static final LocalDateTime atDate(LocalTime localTime, int i10, Month month, int i11) {
        Intrinsics3.m34267g(localTime, "<this>");
        Intrinsics3.m34267g(month, "month");
        return new LocalDateTime(i10, month, i11, localTime.getHour(), localTime.getMinute(), localTime.getSecond(), localTime.getNanosecond());
    }

    public static /* synthetic */ LocalDateTime atDate$default(LocalTime localTime, int i10, Month month, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return atDate(localTime, i10, month, i11);
    }

    public static final LocalDateTime atDate(LocalTime localTime, LocalDate date) {
        Intrinsics3.m34267g(localTime, "<this>");
        Intrinsics3.m34267g(date, "date");
        return new LocalDateTime(date, localTime);
    }
}
