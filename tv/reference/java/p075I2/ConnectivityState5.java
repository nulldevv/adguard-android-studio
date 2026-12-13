package p075I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I2.m, reason: use source file name */
/* JADX INFO: compiled from: ConnectivityState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LI2/m;", "LI2/f;", "LI2/j;", "internetState", "", "networkName", "<init>", "(LI2/j;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConnectivityState5 extends ConnectivityState3 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String networkName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectivityState5(InternetState internetState, String str) {
        super(internetState, NetworkType.WiFi, false, null);
        Intrinsics.m19859f(internetState, "internetState");
        this.networkName = str;
    }

    @Override // p075I2.ConnectivityState3
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConnectivityState5) && super.equals(other) && Intrinsics.m19854a(this.networkName, ((ConnectivityState5) other).networkName);
    }

    @Override // p075I2.ConnectivityState3
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.networkName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // p075I2.ConnectivityState3
    public String toString() {
        return "[internet state: " + getInternetState() + ", network type: " + getNetworkType() + ", networkName: " + this.networkName + "]";
    }
}
