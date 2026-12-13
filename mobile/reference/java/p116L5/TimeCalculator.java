package p116L5;

import java.util.Calendar;
import java.util.Date;
import p510v7.MathJVM;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: L5.k, reason: use source file name */
/* JADX INFO: compiled from: TimeCalculator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LL5/k;", "", "<init>", "()V", "", "timeInMs", "", "days", "a", "(JI)J", "Ljava/util/Date;", "endDate", "b", "(Ljava/util/Date;)Ljava/lang/Integer;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TimeCalculator {

    /* JADX INFO: renamed from: a */
    public static final TimeCalculator f6678a = new TimeCalculator();

    /* JADX INFO: renamed from: a */
    public final long m7714a(long timeInMs, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMs);
        calendar.add(5, days);
        return calendar.getTimeInMillis();
    }

    /* JADX INFO: renamed from: b */
    public final Integer m7715b(Date endDate) {
        TruncateUnit truncateUnit = TruncateUnit.f6674a;
        long jMo7713a = truncateUnit.mo7713a(System.currentTimeMillis());
        if (endDate != null) {
            return Integer.valueOf(MathJVM.m39426c((truncateUnit.mo7713a(endDate.getTime()) - jMo7713a) / 8.64E7d));
        }
        return null;
    }
}
