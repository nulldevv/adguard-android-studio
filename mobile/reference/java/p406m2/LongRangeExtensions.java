package p406m2;

import androidx.annotation.DrawableRes;
import com.adguard.android.storage.DatePeriod;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import p056F5.Localization;
import p315e.C7989e;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p552z7.PrimitiveRanges3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m2.a, reason: use source file name */
/* JADX INFO: compiled from: LongRangeExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lz7/k;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "LF5/f;", "localization", "Le7/n;", "", "b", "(Lz7/k;Lcom/adguard/android/storage/DatePeriod;LF5/f;)Le7/n;", "", "a", "(Lcom/adguard/android/storage/DatePeriod;)I", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class LongRangeExtensions {

    /* JADX INFO: renamed from: m2.a$a */
    /* JADX INFO: compiled from: LongRangeExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37226a;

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
            f37226a = iArr;
        }
    }

    @DrawableRes
    /* JADX INFO: renamed from: a */
    public static final int m34910a(DatePeriod datePeriod) {
        Intrinsics3.m34267g(datePeriod, "<this>");
        int i10 = a.f37226a[datePeriod.ordinal()];
        if (i10 == 1) {
            return C7989e.f27541w0;
        }
        if (i10 == 2) {
            return C7989e.f27551y0;
        }
        if (i10 == 3) {
            return C7989e.f27546x0;
        }
        if (i10 == 4) {
            return C7989e.f27556z0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public static final Tuples<String, String> m34911b(PrimitiveRanges3 primitiveRanges3, DatePeriod datePeriod, Localization localization) {
        String str;
        DateFormat dateFormat;
        Intrinsics3.m34267g(primitiveRanges3, "<this>");
        Intrinsics3.m34267g(datePeriod, "datePeriod");
        Intrinsics3.m34267g(localization, "localization");
        int i10 = a.f37226a[datePeriod.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            str = "dd MMM";
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "dd MMM ''yy";
        }
        try {
            dateFormat = new SimpleDateFormat(str, localization.m3187a().getLocale().getPlatformLocale());
        } catch (IllegalArgumentException unused) {
            dateFormat = DateFormat.getInstance();
        }
        return Tuples3.m27680a(dateFormat.format(new Date(primitiveRanges3.getFirst())), dateFormat.format(new Date(primitiveRanges3.getEndInclusive().longValue())));
    }
}
