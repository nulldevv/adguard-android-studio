package kotlinx.datetime;

import kotlinx.datetime.format.DateTimeFormat;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.LocalDateTimeKt, reason: use source file name */
/* JADX INFO: compiled from: LocalDateTime.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0004H\u0007¨\u0006\u0006"}, m34209d2 = {"getIsoDateTimeFormat", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDateTime;", "format", "", "toLocalDateTime", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class LocalDateTime3 {
    public static final String format(LocalDateTime localDateTime, DateTimeFormat<LocalDateTime> format) {
        Intrinsics3.m34267g(localDateTime, "<this>");
        Intrinsics3.m34267g(format, "format");
        return format.format(localDateTime);
    }

    public static final DateTimeFormat<LocalDateTime> getIsoDateTimeFormat() {
        return LocalDateTime.Formats.INSTANCE.getISO();
    }

    public static final LocalDateTime toLocalDateTime(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, str, null, 2, null);
    }
}
