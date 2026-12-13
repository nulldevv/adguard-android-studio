package p068H4;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H4.b, reason: use source file name */
/* JADX INFO: compiled from: TimeRangeUnit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LH4/b;", "LH4/l;", "", "from", "to", "", "inclusiveTo", "LH4/n;", "truncateUnit", "<init>", "(JJZLH4/n;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TimeRangeUnit2 extends TimeRangeUnit6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeRangeUnit2(long j9, long j10, boolean z9, TruncateUnit5 truncateUnit) {
        super(z9, truncateUnit);
        Intrinsics.m19859f(truncateUnit, "truncateUnit");
        m2207g(j9);
        m2208h(j10);
    }
}
