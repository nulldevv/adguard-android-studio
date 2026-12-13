package p223W2;

import java.util.HashMap;
import p409m5.Points4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W2.d, reason: use source file name */
/* JADX INFO: compiled from: ChartPoints.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u00020\u0003*\u0016\u0012\b\u0012\u00060\u0001j\u0002`\u0002\u0012\u0004\u0012\u00020\u00030\u0000j\u0002`\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b*&\u0010\n\"\u000e\u0012\u0004\u0012\u0002`\u0002\u0012\u0004\u0012\u00020\u0003`\t2\u0012\u0012\b\u0012\u00060\u0001j\u0002`\u0002\u0012\u0004\u0012\u00020\u00030\u0000*\f\b\u0002\u0010\u000b\"\u00020\u00012\u00020\u0001¨\u0006\f"}, m34209d2 = {"Ljava/util/HashMap;", "", "Lcom/adguard/android/ui/viewmodel/statistics/support/TimeInMs;", "Lm5/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/ChartPoints;", "x", "y", "a", "(Ljava/util/HashMap;JJ)Lm5/k;", "Lkotlin/collections/HashMap;", "ChartPoints", "TimeInMs", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ChartPoints {
    /* JADX INFO: renamed from: a */
    public static final Points4 m12870a(HashMap<Long, Points4> map, long j10, long j11) {
        Intrinsics3.m34267g(map, "<this>");
        Long lValueOf = Long.valueOf(j10);
        Points4 points4 = map.get(lValueOf);
        if (points4 == null) {
            points4 = new Points4(j10, 0L);
            map.put(lValueOf, points4);
        }
        Points4 points5 = points4;
        points5.m35078d(Long.valueOf(points5.m35076b().longValue() + j11));
        return points5;
    }
}
