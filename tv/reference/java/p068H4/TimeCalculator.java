package p068H4;

import java.util.Calendar;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: H4.k, reason: use source file name */
/* JADX INFO: compiled from: TimeCalculator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LH4/k;", "", "<init>", "()V", "", "timeInMs", "", "days", "a", "(JI)J", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TimeCalculator {

    /* JADX INFO: renamed from: a */
    public static final TimeCalculator f1877a = new TimeCalculator();

    /* JADX INFO: renamed from: a */
    public final long m2200a(long timeInMs, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMs);
        calendar.add(5, days);
        return calendar.getTimeInMillis();
    }
}
