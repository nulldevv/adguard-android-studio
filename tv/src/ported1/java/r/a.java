package r;

/** Connection.kt */
public final class a {
    public final com.adguard.corelibs.proxy.ConnectionInfo a;
    public final com.adguard.corelibs.tcpip.ConnectionRequestResult b;

    public a(com.adguard.corelibs.proxy.ConnectionInfo info, com.adguard.corelibs.tcpip.ConnectionRequestResult requestResult) {
        kotlin.jvm.internal.p.f((Object) info, "info");
        kotlin.jvm.internal.p.f((Object) requestResult, "requestResult");
        this.a = info;
        this.b = requestResult;
    }

    public final com.adguard.corelibs.proxy.ConnectionInfo a() {
        return this.a;
    }

    public final com.adguard.corelibs.tcpip.ConnectionRequestResult b() {
        return this.b;
    }
}
