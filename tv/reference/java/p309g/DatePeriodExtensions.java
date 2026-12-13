package p309g;

import com.adguard.android.storage.DatePeriod;
import p068H4.TimeRangeUnit;
import p068H4.TimeRangeUnit3;
import p068H4.TimeRangeUnit4;
import p068H4.TimeRangeUnit5;
import p068H4.TimeRangeUnit6;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g.c, reason: use source file name */
/* JADX INFO: compiled from: DatePeriodExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/storage/DatePeriod;", "LH4/l;", "a", "(Lcom/adguard/android/storage/DatePeriod;)LH4/l;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DatePeriodExtensions {

    /* JADX INFO: renamed from: g.c$a */
    /* JADX INFO: compiled from: DatePeriodExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13277a;

        static {
            int[] iArr = new int[DatePeriod.values().length];
            try {
                iArr[DatePeriod.Today.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DatePeriod.LastWeek.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DatePeriod.LastMonth.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DatePeriod.AllTime.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13277a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final TimeRangeUnit6 m14996a(DatePeriod datePeriod) {
        Intrinsics.m19859f(datePeriod, "<this>");
        int i9 = a.f13277a[datePeriod.ordinal()];
        if (i9 == 1) {
            return new TimeRangeUnit3();
        }
        if (i9 == 2) {
            return new TimeRangeUnit5();
        }
        if (i9 == 3) {
            return new TimeRangeUnit4();
        }
        if (i9 == 4) {
            return new TimeRangeUnit();
        }
        throw new NoWhenBranchMatchedException();
    }
}
