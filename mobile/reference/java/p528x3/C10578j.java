package p528x3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: x3.j */
/* JADX INFO: compiled from: DoubleExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"", "", "digitsCount", "a", "(DI)D", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C10578j {
    /* JADX INFO: renamed from: a */
    public static final double m39820a(double d10, int i10) {
        return new BigDecimal(String.valueOf(d10)).setScale(i10, RoundingMode.HALF_UP).doubleValue();
    }
}
