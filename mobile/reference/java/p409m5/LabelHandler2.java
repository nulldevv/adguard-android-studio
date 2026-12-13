package p409m5;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m5.i, reason: use source file name */
/* JADX INFO: compiled from: LabelHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m34209d2 = {"Lm5/i;", "", "Lm5/e;", "realPoint", "virtualPoint", "<init>", "(Lm5/e;Lm5/e;)V", "a", "Lm5/e;", "()Lm5/e;", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LabelHandler2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Points2 realPoint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Points2 virtualPoint;

    public LabelHandler2(Points2 realPoint, Points2 virtualPoint) {
        Intrinsics3.m34267g(realPoint, "realPoint");
        Intrinsics3.m34267g(virtualPoint, "virtualPoint");
        this.realPoint = realPoint;
        this.virtualPoint = virtualPoint;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Points2 getRealPoint() {
        return this.realPoint;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Points2 getVirtualPoint() {
        return this.virtualPoint;
    }
}
