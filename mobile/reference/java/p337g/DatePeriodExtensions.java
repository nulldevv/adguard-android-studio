package p337g;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.storage.DatePeriod;
import p116L5.TimeRangeUnit;
import p116L5.TimeRangeUnit3;
import p116L5.TimeRangeUnit4;
import p116L5.TimeRangeUnit5;
import p116L5.TimeRangeUnit6;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.e, reason: use source file name */
/* JADX INFO: compiled from: DatePeriodExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(Lcom/adguard/android/storage/DatePeriod;Landroid/content/Context;)Ljava/lang/String;", "LL5/l;", "b", "(Lcom/adguard/android/storage/DatePeriod;)LL5/l;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DatePeriodExtensions {

    /* JADX INFO: renamed from: g.e$a */
    /* JADX INFO: compiled from: DatePeriodExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32010a;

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
            f32010a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m28733a(DatePeriod datePeriod, Context context) {
        Intrinsics3.m34267g(datePeriod, "<this>");
        Intrinsics3.m34267g(context, "context");
        int i10 = a.f32010a[datePeriod.ordinal()];
        if (i10 == 1) {
            String string = context.getString(C7996l.f29435VA);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (i10 == 2) {
            String string2 = context.getString(C7996l.f29393UA);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        if (i10 == 3) {
            String string3 = context.getString(C7996l.f29351TA);
            Intrinsics3.m34266f(string3, "getString(...)");
            return string3;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(C7996l.f29309SA);
        Intrinsics3.m34266f(string4, "getString(...)");
        return string4;
    }

    /* JADX INFO: renamed from: b */
    public static final TimeRangeUnit6 m28734b(DatePeriod datePeriod) {
        Intrinsics3.m34267g(datePeriod, "<this>");
        int i10 = a.f32010a[datePeriod.ordinal()];
        if (i10 == 1) {
            return new TimeRangeUnit3();
        }
        if (i10 == 2) {
            return new TimeRangeUnit5();
        }
        if (i10 == 3) {
            return new TimeRangeUnit4();
        }
        if (i10 == 4) {
            return new TimeRangeUnit();
        }
        throw new NoWhenBranchMatchedException();
    }
}
