package p487x7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x7.a, reason: use source file name */
/* JADX INFO: compiled from: DeprecationInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeprecationInfo implements Comparable<DeprecationInfo> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(DeprecationInfo other) {
        Intrinsics.m19859f(other, "other");
        int iCompareTo = mo8841e().compareTo(other.mo8841e());
        if (iCompareTo == 0 && !mo25786f() && other.mo25786f()) {
            return 1;
        }
        return iCompareTo;
    }

    /* JADX INFO: renamed from: e */
    public abstract DeprecationInfo2 mo8841e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo25786f();
}
