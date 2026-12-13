package p104K3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K3.j, reason: use source file name and from toString */
/* JADX INFO: compiled from: SessionStartResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m34209d2 = {"LK3/j;", "", "", "experimentName", "versionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class SessionStartVersionInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String experimentName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String versionName;

    public SessionStartVersionInfo(String experimentName, String versionName) {
        Intrinsics3.m34267g(experimentName, "experimentName");
        Intrinsics3.m34267g(versionName, "versionName");
        this.experimentName = experimentName;
        this.versionName = versionName;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getExperimentName() {
        return this.experimentName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionStartVersionInfo)) {
            return false;
        }
        SessionStartVersionInfo sessionStartVersionInfo = (SessionStartVersionInfo) other;
        return Intrinsics3.m34262b(this.experimentName, sessionStartVersionInfo.experimentName) && Intrinsics3.m34262b(this.versionName, sessionStartVersionInfo.versionName);
    }

    public int hashCode() {
        return (this.experimentName.hashCode() * 31) + this.versionName.hashCode();
    }

    public String toString() {
        return "SessionStartVersionInfo(experimentName=" + this.experimentName + ", versionName=" + this.versionName + ")";
    }
}
