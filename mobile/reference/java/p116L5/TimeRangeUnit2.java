package p116L5;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L5.b, reason: use source file name */
/* JADX INFO: compiled from: TimeRangeUnit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LL5/b;", "LL5/l;", "", "from", "to", "", "inclusiveTo", "LL5/n;", "truncateUnit", "<init>", "(JJZLL5/n;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TimeRangeUnit2 extends TimeRangeUnit6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeRangeUnit2(long j10, long j11, boolean z9, TruncateUnit5 truncateUnit) {
        super(z9, truncateUnit);
        Intrinsics3.m34267g(truncateUnit, "truncateUnit");
        m7722g(j10);
        m7723h(j11);
    }
}
