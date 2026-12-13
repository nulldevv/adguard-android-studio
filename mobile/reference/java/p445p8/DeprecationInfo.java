package p445p8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: p8.a, reason: use source file name */
/* JADX INFO: compiled from: DeprecationInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeprecationInfo implements Comparable<DeprecationInfo> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(DeprecationInfo other) {
        Intrinsics3.m34267g(other, "other");
        int iCompareTo = mo10970d().compareTo(other.mo10970d());
        if (iCompareTo == 0 && !mo37297e() && other.mo37297e()) {
            return 1;
        }
        return iCompareTo;
    }

    /* JADX INFO: renamed from: d */
    public abstract DeprecationInfo2 mo10970d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo37297e();
}
