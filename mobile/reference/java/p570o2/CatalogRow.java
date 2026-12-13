package p570o2;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.k, reason: use source file name and from toString */
/* JADX INFO: compiled from: CatalogRow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lo2/k;", "", "Lo2/y0;", "descriptor", "Lo2/s0;", "snapshot", "<init>", "(Lo2/y0;Lo2/s0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/y0;", "()Lo2/y0;", "b", "Lo2/s0;", "()Lo2/s0;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class CatalogRow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final SettingDescriptor descriptor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final RowSnapshot snapshot;

    public CatalogRow(SettingDescriptor descriptor, RowSnapshot snapshot) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(snapshot, "snapshot");
        this.descriptor = descriptor;
        this.snapshot = snapshot;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SettingDescriptor getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final RowSnapshot getSnapshot() {
        return this.snapshot;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogRow)) {
            return false;
        }
        CatalogRow catalogRow = (CatalogRow) other;
        return Intrinsics3.m34262b(this.descriptor, catalogRow.descriptor) && Intrinsics3.m34262b(this.snapshot, catalogRow.snapshot);
    }

    public int hashCode() {
        return (this.descriptor.hashCode() * 31) + this.snapshot.hashCode();
    }

    public String toString() {
        return "CatalogRow(descriptor=" + this.descriptor + ", snapshot=" + this.snapshot + ")";
    }
}
