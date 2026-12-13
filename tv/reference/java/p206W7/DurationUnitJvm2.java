package p206W7;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W7.f, reason: use source file name */
/* JADX INFO: compiled from: DurationUnitJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m19802d2 = {"", "value", "LW7/e;", "sourceUnit", "targetUnit", "a", "(DLW7/e;LW7/e;)D", "", "c", "(JLW7/e;LW7/e;)J", "b", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/time/DurationUnitKt")
public class DurationUnitJvm2 {
    /* JADX INFO: renamed from: a */
    public static final double m7440a(double d9, DurationUnitJvm sourceUnit, DurationUnitJvm targetUnit) {
        Intrinsics.m19859f(sourceUnit, "sourceUnit");
        Intrinsics.m19859f(targetUnit, "targetUnit");
        long jConvert = targetUnit.getTimeUnit().convert(1L, sourceUnit.getTimeUnit());
        return jConvert > 0 ? d9 * jConvert : d9 / sourceUnit.getTimeUnit().convert(1L, targetUnit.getTimeUnit());
    }

    /* JADX INFO: renamed from: b */
    public static final long m7441b(long j9, DurationUnitJvm sourceUnit, DurationUnitJvm targetUnit) {
        Intrinsics.m19859f(sourceUnit, "sourceUnit");
        Intrinsics.m19859f(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j9, sourceUnit.getTimeUnit());
    }

    /* JADX INFO: renamed from: c */
    public static final long m7442c(long j9, DurationUnitJvm sourceUnit, DurationUnitJvm targetUnit) {
        Intrinsics.m19859f(sourceUnit, "sourceUnit");
        Intrinsics.m19859f(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j9, sourceUnit.getTimeUnit());
    }
}
