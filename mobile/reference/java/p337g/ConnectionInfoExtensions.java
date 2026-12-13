package p337g;

import com.adguard.corelibs.proxy.ConnectionInfo;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.d, reason: use source file name */
/* JADX INFO: compiled from: ConnectionInfoExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/corelibs/proxy/ConnectionInfo;", "", "b", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;", "a", "appPackageOrSystemPackage", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ConnectionInfoExtensions {
    /* JADX INFO: renamed from: a */
    public static final String m28731a(ConnectionInfo connectionInfo) {
        Intrinsics3.m34267g(connectionInfo, "<this>");
        String appName = connectionInfo.getAppName();
        return appName == null ? "com.adguard.system" : appName;
    }

    /* JADX INFO: renamed from: b */
    public static final String m28732b(ConnectionInfo connectionInfo) {
        Intrinsics3.m34267g(connectionInfo, "<this>");
        return "[" + connectionInfo + "]";
    }
}
