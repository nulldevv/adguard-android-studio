package p309g;

import p391o1.PortRange;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g.f, reason: use source file name */
/* JADX INFO: compiled from: PortRangeExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lo1/o;", "", "a", "(Lo1/o;)Ljava/lang/String;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class PortRangeExtensions {
    /* JADX INFO: renamed from: a */
    public static final String m15000a(PortRange portRange) {
        Intrinsics.m19859f(portRange, "<this>");
        return portRange.getFirstPort() + ":" + portRange.getLastPort();
    }
}
