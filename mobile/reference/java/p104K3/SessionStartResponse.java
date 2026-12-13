package p104K3;

import java.util.Map;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K3.i, reason: use source file name and from toString */
/* JADX INFO: compiled from: SessionStartResponse.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LK3/i;", "", "", "", "LK3/j;", "versions", "<init>", "(Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class SessionStartResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Map<String, SessionStartVersionInfo> versions;

    public SessionStartResponse(Map<String, SessionStartVersionInfo> versions) {
        Intrinsics3.m34267g(versions, "versions");
        this.versions = versions;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, SessionStartVersionInfo> m7178a() {
        return this.versions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SessionStartResponse) && Intrinsics3.m34262b(this.versions, ((SessionStartResponse) other).versions);
    }

    public int hashCode() {
        return this.versions.hashCode();
    }

    public String toString() {
        return "SessionStartResponse(versions=" + this.versions + ")";
    }
}
