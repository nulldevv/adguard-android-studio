package p054F3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F3.g, reason: use source file name and from toString */
/* JADX INFO: compiled from: ConnectivityStateChanged.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LF3/g;", "", "LF3/f;", "oldConnectivityState", "newConnectivityState", "<init>", "(LF3/f;LF3/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LF3/f;", "b", "()LF3/f;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ConnectivityStateChanged {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final ConnectivityState3 oldConnectivityState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final ConnectivityState3 newConnectivityState;

    public ConnectivityStateChanged(ConnectivityState3 oldConnectivityState, ConnectivityState3 newConnectivityState) {
        Intrinsics3.m34267g(oldConnectivityState, "oldConnectivityState");
        Intrinsics3.m34267g(newConnectivityState, "newConnectivityState");
        this.oldConnectivityState = oldConnectivityState;
        this.newConnectivityState = newConnectivityState;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ConnectivityState3 getNewConnectivityState() {
        return this.newConnectivityState;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ConnectivityState3 getOldConnectivityState() {
        return this.oldConnectivityState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectivityStateChanged)) {
            return false;
        }
        ConnectivityStateChanged connectivityStateChanged = (ConnectivityStateChanged) other;
        return Intrinsics3.m34262b(this.oldConnectivityState, connectivityStateChanged.oldConnectivityState) && Intrinsics3.m34262b(this.newConnectivityState, connectivityStateChanged.newConnectivityState);
    }

    public int hashCode() {
        return (this.oldConnectivityState.hashCode() * 31) + this.newConnectivityState.hashCode();
    }

    public String toString() {
        return "ConnectivityStateChanged(oldConnectivityState=" + this.oldConnectivityState + ", newConnectivityState=" + this.newConnectivityState + ")";
    }
}
