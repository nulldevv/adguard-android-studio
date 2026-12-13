package p480t;

import com.adguard.corelibs.proxy.ConnectionInfo;
import com.adguard.corelibs.tcpip.ConnectionRequestResult;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t.a, reason: use source file name */
/* JADX INFO: compiled from: Connection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lt/a;", "", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "info", "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "requestResult", "<init>", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V", "a", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "()Lcom/adguard/corelibs/proxy/ConnectionInfo;", "b", "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "()Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Connection2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConnectionInfo info;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConnectionRequestResult requestResult;

    public Connection2(ConnectionInfo info, ConnectionRequestResult requestResult) {
        Intrinsics3.m34267g(info, "info");
        Intrinsics3.m34267g(requestResult, "requestResult");
        this.info = info;
        this.requestResult = requestResult;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ConnectionInfo getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ConnectionRequestResult getRequestResult() {
        return this.requestResult;
    }
}
