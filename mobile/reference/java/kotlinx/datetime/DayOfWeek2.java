package kotlinx.datetime;

import java.time.DayOfWeek;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.DayOfWeekKt, reason: use source file name */
/* JADX INFO: compiled from: DayOfWeek.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0006\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0000\u001a\u00020\u0001\"\u0019\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m34209d2 = {"isoDayNumber", "", "Ljava/time/DayOfWeek;", "Lkotlinx/datetime/DayOfWeek;", "getIsoDayNumber", "(Ljava/time/DayOfWeek;)I", "DayOfWeek", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class DayOfWeek2 {

    /* JADX INFO: renamed from: kotlinx.datetime.DayOfWeekKt$EntriesMappings */
    /* JADX INFO: compiled from: DayOfWeek.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries<DayOfWeek> entries$0 = EnumEntries2.m35125a(DayOfWeek.values());
    }

    public static final DayOfWeek DayOfWeek(int i10) {
        if (1 <= i10 && i10 < 8) {
            return EntriesMappings.entries$0.get(i10 - 1);
        }
        throw new IllegalArgumentException(("Expected ISO day-of-week number in 1..7, got " + i10).toString());
    }

    public static final int getIsoDayNumber(DayOfWeek dayOfWeek) {
        Intrinsics3.m34267g(dayOfWeek, "<this>");
        return dayOfWeek.ordinal() + 1;
    }
}
