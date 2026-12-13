package kotlinx.datetime;

import java.time.Month;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.MonthKt, reason: use source file name */
/* JADX INFO: compiled from: Month.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0006\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0000\u001a\u00020\u0001\"\u0019\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m19802d2 = {"number", "", "Ljava/time/Month;", "Lkotlinx/datetime/Month;", "getNumber", "(Ljava/time/Month;)I", "Month", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class Month2 {

    /* JADX INFO: renamed from: kotlinx.datetime.MonthKt$EntriesMappings */
    /* JADX INFO: compiled from: Month.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries<Month> entries$0 = EnumEntries2.m25252a(Month.values());
    }

    public static final Month Month(int i9) {
        if (1 > i9 || i9 >= 13) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return EntriesMappings.entries$0.get(i9 - 1);
    }

    public static final int getNumber(Month month) {
        Intrinsics.m19859f(month, "<this>");
        return month.ordinal() + 1;
    }
}
