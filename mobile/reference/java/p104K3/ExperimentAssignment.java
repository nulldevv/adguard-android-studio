package p104K3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K3.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExperimentAssignment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\f¨\u0006\u0016"}, m34209d2 = {"LK3/a;", "", "", "experimentName", "versionName", "", "slot", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ExperimentAssignment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String experimentName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String versionName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int slot;

    public ExperimentAssignment(String experimentName, String versionName, int i10) {
        Intrinsics3.m34267g(experimentName, "experimentName");
        Intrinsics3.m34267g(versionName, "versionName");
        this.experimentName = experimentName;
        this.versionName = versionName;
        this.slot = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getExperimentName() {
        return this.experimentName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSlot() {
        return this.slot;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentAssignment)) {
            return false;
        }
        ExperimentAssignment experimentAssignment = (ExperimentAssignment) other;
        return Intrinsics3.m34262b(this.experimentName, experimentAssignment.experimentName) && Intrinsics3.m34262b(this.versionName, experimentAssignment.versionName) && this.slot == experimentAssignment.slot;
    }

    public int hashCode() {
        return (((this.experimentName.hashCode() * 31) + this.versionName.hashCode()) * 31) + Integer.hashCode(this.slot);
    }

    public String toString() {
        return "ExperimentAssignment(experimentName=" + this.experimentName + ", versionName=" + this.versionName + ", slot=" + this.slot + ")";
    }
}
