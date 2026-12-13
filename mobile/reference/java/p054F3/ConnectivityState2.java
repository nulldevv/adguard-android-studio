package p054F3;

import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F3.d, reason: use source file name */
/* JADX INFO: compiled from: ConnectivityState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LF3/d;", "LF3/f;", "LF3/j;", "internetState", "", "roaming", "<init>", "(LF3/j;Z)V", "", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConnectivityState2 extends ConnectivityState3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectivityState2(InternetState internetState, boolean z9) {
        super(internetState, NetworkType.Cellular, z9, null);
        Intrinsics3.m34267g(internetState, "internetState");
    }

    @Override // p054F3.ConnectivityState3
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConnectivityState2) && super.equals(other);
    }

    @Override // p054F3.ConnectivityState3
    public String toString() {
        return "[internet state: " + getInternetState() + ", network type: " + getNetworkType() + "]";
    }
}
