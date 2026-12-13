package p337g;

import p546z1.PortRange;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.l, reason: use source file name */
/* JADX INFO: compiled from: PortRangeExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lz1/o;", "", "a", "(Lz1/o;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class PortRangeExtensions {
    /* JADX INFO: renamed from: a */
    public static final String m28749a(PortRange portRange) {
        Intrinsics3.m34267g(portRange, "<this>");
        return portRange.getFirstPort() + ":" + portRange.getLastPort();
    }
}
