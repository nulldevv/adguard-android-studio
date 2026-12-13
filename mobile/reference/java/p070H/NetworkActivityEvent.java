package p070H;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H.C, reason: use source file name and from toString */
/* JADX INFO: compiled from: NetworkActivityEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LH/C;", "", "", "uid", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "<init>", "(ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class NetworkActivityEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int uid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final NetworkType networkType;

    public NetworkActivityEvent(int i10, NetworkType networkType) {
        Intrinsics3.m34267g(networkType, "networkType");
        this.uid = i10;
        this.networkType = networkType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final NetworkType getNetworkType() {
        return this.networkType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkActivityEvent)) {
            return false;
        }
        NetworkActivityEvent networkActivityEvent = (NetworkActivityEvent) other;
        return this.uid == networkActivityEvent.uid && this.networkType == networkActivityEvent.networkType;
    }

    public int hashCode() {
        return (Integer.hashCode(this.uid) * 31) + this.networkType.hashCode();
    }

    public String toString() {
        return "NetworkActivityEvent(uid=" + this.uid + ", networkType=" + this.networkType + ")";
    }
}
