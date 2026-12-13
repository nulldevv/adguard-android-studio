package p054F3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F3.c, reason: use source file name */
/* JADX INFO: compiled from: ConnectivityState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LF3/c;", "LF3/f;", "LF3/j;", "internetState", "", "networkName", "", "roaming", "<init>", "(LF3/j;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConnectivityState extends ConnectivityState3 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String networkName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectivityState(InternetState internetState, String str, boolean z9) {
        super(internetState, NetworkType.Any, z9, null);
        Intrinsics3.m34267g(internetState, "internetState");
        this.networkName = str;
    }

    @Override // p054F3.ConnectivityState3
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConnectivityState) && super.equals(other) && Intrinsics3.m34262b(this.networkName, ((ConnectivityState) other).networkName);
    }

    @Override // p054F3.ConnectivityState3
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.networkName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // p054F3.ConnectivityState3
    public String toString() {
        return "[internet state: " + getInternetState() + ", network type: " + getNetworkType() + ", network name: " + this.networkName + ", roaming: " + getRoaming() + "]";
    }
}
