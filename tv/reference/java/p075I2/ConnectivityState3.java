package p075I2;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: I2.f, reason: use source file name */
/* JADX INFO: compiled from: ConnectivityState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\u0082\u0001\u0004\u001c\u001d\u001e\u001f¨\u0006 "}, m19802d2 = {"LI2/f;", "", "LI2/j;", "internetState", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "roaming", "<init>", "(LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Z)V", "", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "LI2/j;", "()LI2/j;", "b", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "c", "Z", "()Z", "LI2/c;", "LI2/d;", "LI2/l;", "LI2/m;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class ConnectivityState3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InternetState internetState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final NetworkType networkType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean roaming;

    public /* synthetic */ ConnectivityState3(InternetState internetState, NetworkType networkType, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(internetState, networkType, z9);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final InternetState getInternetState() {
        return this.internetState;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final NetworkType getNetworkType() {
        return this.networkType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getRoaming() {
        return this.roaming;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectivityState3)) {
            return false;
        }
        ConnectivityState3 connectivityState3 = (ConnectivityState3) other;
        return this.internetState == connectivityState3.internetState && this.networkType == connectivityState3.networkType && this.roaming == connectivityState3.roaming;
    }

    public int hashCode() {
        return (((this.internetState.hashCode() * 31) + this.networkType.hashCode()) * 31) + Boolean.hashCode(this.roaming);
    }

    public String toString() {
        return "[internet state: " + this.internetState + ", network type: " + this.networkType + ", roaming: " + this.roaming + "]";
    }

    public ConnectivityState3(InternetState internetState, NetworkType networkType, boolean z9) {
        this.internetState = internetState;
        this.networkType = networkType;
        this.roaming = z9;
    }
}
