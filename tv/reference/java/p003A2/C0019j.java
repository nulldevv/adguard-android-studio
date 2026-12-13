package p003A2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: A2.j */
/* JADX INFO: compiled from: DoubleExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"", "", "digitsCount", "a", "(DI)D", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C0019j {
    /* JADX INFO: renamed from: a */
    public static final double m90a(double d9, int i9) {
        return new BigDecimal(String.valueOf(d9)).setScale(i9, RoundingMode.HALF_UP).doubleValue();
    }
}
