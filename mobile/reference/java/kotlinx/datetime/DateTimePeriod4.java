package kotlinx.datetime;

import kotlinx.datetime.internal.dateCalculations;
import kotlinx.datetime.internal.math3;
import kotlinx.datetime.internal.mathJvm;
import p149O8.Duration2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.DateTimePeriodKt, reason: use source file name */
/* JADX INFO: compiled from: DateTimePeriod.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aS\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001c\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001c\u0010\u001c\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0087\u0002¢\u0006\u0004\b\u001c\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m34209d2 = {"", "Lkotlinx/datetime/DateTimePeriod;", "toDateTimePeriod", "(Ljava/lang/String;)Lkotlinx/datetime/DateTimePeriod;", "Lkotlinx/datetime/DatePeriod;", "toDatePeriod", "(Ljava/lang/String;)Lkotlinx/datetime/DatePeriod;", "", "years", "months", "totalMonths", "(II)I", "hours", "minutes", "seconds", "", "nanoseconds", "totalNanoseconds", "(IIIJ)J", "days", "buildDateTimePeriod", "(IIJ)Lkotlinx/datetime/DateTimePeriod;", "DateTimePeriod", "(IIIIIIJ)Lkotlinx/datetime/DateTimePeriod;", "LO8/b;", "toDateTimePeriod-LRDsOJo", "(J)Lkotlinx/datetime/DateTimePeriod;", "other", "plus", "(Lkotlinx/datetime/DateTimePeriod;Lkotlinx/datetime/DateTimePeriod;)Lkotlinx/datetime/DateTimePeriod;", "(Lkotlinx/datetime/DatePeriod;Lkotlinx/datetime/DatePeriod;)Lkotlinx/datetime/DatePeriod;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DateTimePeriod4 {
    public static final DateTimePeriod DateTimePeriod(int i10, int i11, int i12, int i13, int i14, int i15, long j10) {
        return buildDateTimePeriod(totalMonths(i10, i11), i12, totalNanoseconds(i13, i14, i15, j10));
    }

    public static /* synthetic */ DateTimePeriod DateTimePeriod$default(int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i10 = 0;
        }
        if ((i16 & 2) != 0) {
            i11 = 0;
        }
        if ((i16 & 4) != 0) {
            i12 = 0;
        }
        if ((i16 & 8) != 0) {
            i13 = 0;
        }
        if ((i16 & 16) != 0) {
            i14 = 0;
        }
        if ((i16 & 32) != 0) {
            i15 = 0;
        }
        if ((i16 & 64) != 0) {
            j10 = 0;
        }
        return DateTimePeriod(i10, i11, i12, i13, i14, i15, j10);
    }

    public static final DateTimePeriod buildDateTimePeriod(int i10, int i11, long j10) {
        return j10 != 0 ? new DateTimePeriod3(i10, i11, j10) : new DateTimePeriod2(i10, i11);
    }

    public static /* synthetic */ DateTimePeriod buildDateTimePeriod$default(int i10, int i11, long j10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return buildDateTimePeriod(i10, i11, j10);
    }

    public static final DateTimePeriod plus(DateTimePeriod dateTimePeriod, DateTimePeriod other) {
        Intrinsics3.m34267g(dateTimePeriod, "<this>");
        Intrinsics3.m34267g(other, "other");
        return buildDateTimePeriod(mathJvm.safeAdd(dateTimePeriod.getTotalMonths(), other.getTotalMonths()), mathJvm.safeAdd(dateTimePeriod.getDays(), other.getDays()), mathJvm.safeAdd(dateTimePeriod.getTotalNanoseconds(), other.getTotalNanoseconds()));
    }

    public static final DateTimePeriod2 toDatePeriod(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return DateTimePeriod2.INSTANCE.parse(str);
    }

    public static final DateTimePeriod toDateTimePeriod(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return DateTimePeriod.INSTANCE.parse(str);
    }

    /* JADX INFO: renamed from: toDateTimePeriod-LRDsOJo, reason: not valid java name */
    public static final DateTimePeriod m41018toDateTimePeriodLRDsOJo(long j10) {
        return buildDateTimePeriod$default(0, 0, Duration2.m9338j(j10), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int totalMonths(int i10, int i11) {
        long j10 = (((long) i10) * ((long) 12)) + ((long) i11);
        if (-2147483648L <= j10 && j10 <= 2147483647L) {
            return (int) j10;
        }
        throw new IllegalArgumentException("The total number of months in " + i10 + " years and " + i11 + " months overflows an Int");
    }

    private static final long totalNanoseconds(int i10, int i11, int i12, long j10) {
        long j11 = 60;
        long j12 = ((((long) i10) * j11) + ((long) i11)) * j11;
        long j13 = dateCalculations.NANOS_PER_ONE;
        try {
            return math3.multiplyAndAdd(j12 + (j10 / j13) + ((long) i12), 1000000000L, j10 % j13);
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException("The total number of nanoseconds in " + i10 + " hours, " + i11 + " minutes, " + i12 + " seconds, and " + j10 + " nanoseconds overflows a Long");
        }
    }

    public static final DateTimePeriod2 plus(DateTimePeriod2 dateTimePeriod2, DateTimePeriod2 other) {
        Intrinsics3.m34267g(dateTimePeriod2, "<this>");
        Intrinsics3.m34267g(other, "other");
        return new DateTimePeriod2(mathJvm.safeAdd(dateTimePeriod2.getTotalMonths(), other.getTotalMonths()), mathJvm.safeAdd(dateTimePeriod2.getDays(), other.getDays()));
    }
}
