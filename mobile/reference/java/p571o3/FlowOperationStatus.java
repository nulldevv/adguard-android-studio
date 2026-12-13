package p571o3;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o3.i, reason: use source file name and from toString */
/* JADX INFO: compiled from: FlowOperationStatus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0004\u0010\u0012¨\u0006\u0015"}, m34209d2 = {"Lo3/i;", "", "Lkotlin/Function0;", "", "isCancelled", "<init>", "(Lt7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lt7/a;", "()Lt7/a;", "isCancelled$annotations", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FlowOperationStatus {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Boolean> isCancelled;

    public FlowOperationStatus(InterfaceC10177a<Boolean> isCancelled) {
        Intrinsics3.m34267g(isCancelled, "isCancelled");
        this.isCancelled = isCancelled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlowOperationStatus) && Intrinsics3.m34262b(this.isCancelled, ((FlowOperationStatus) other).isCancelled);
    }

    public int hashCode() {
        return this.isCancelled.hashCode();
    }

    public String toString() {
        return "FlowOperationStatus(isCancelled=" + this.isCancelled + ")";
    }
}
