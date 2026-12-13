package p149O8;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O8.f, reason: use source file name */
/* JADX INFO: compiled from: DurationUnitJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m34209d2 = {"", "value", "LO8/e;", "sourceUnit", "targetUnit", "a", "(DLO8/e;LO8/e;)D", "", "c", "(JLO8/e;LO8/e;)J", "b", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/time/DurationUnitKt")
public class DurationUnitJvm2 {
    /* JADX INFO: renamed from: a */
    public static final double m9374a(double d10, DurationUnitJvm sourceUnit, DurationUnitJvm targetUnit) {
        Intrinsics3.m34267g(sourceUnit, "sourceUnit");
        Intrinsics3.m34267g(targetUnit, "targetUnit");
        long jConvert = targetUnit.getTimeUnit().convert(1L, sourceUnit.getTimeUnit());
        return jConvert > 0 ? d10 * jConvert : d10 / sourceUnit.getTimeUnit().convert(1L, targetUnit.getTimeUnit());
    }

    /* JADX INFO: renamed from: b */
    public static final long m9375b(long j10, DurationUnitJvm sourceUnit, DurationUnitJvm targetUnit) {
        Intrinsics3.m34267g(sourceUnit, "sourceUnit");
        Intrinsics3.m34267g(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j10, sourceUnit.getTimeUnit());
    }

    /* JADX INFO: renamed from: c */
    public static final long m9376c(long j10, DurationUnitJvm sourceUnit, DurationUnitJvm targetUnit) {
        Intrinsics3.m34267g(sourceUnit, "sourceUnit");
        Intrinsics3.m34267g(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j10, sourceUnit.getTimeUnit());
    }
}
