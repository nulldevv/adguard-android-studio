package W0;

/** SessionInfo.kt */
public final class f {
    public final com.adguard.corelibs.network.Protocol a;
    public final long b;
    public final long c;
    public final com.adguard.corelibs.proxy.ConnectionInfo d;
    public final com.adguard.corelibs.proxy.FilterAction e;
    public int f;
    public int g;
    public long h;
    public long i;
    public com.adguard.corelibs.proxy.TlsInfoEvent j;
    public com.adguard.corelibs.proxy.DnsMessageEvent k;

    public f(com.adguard.corelibs.network.Protocol protocol, long value, long value2, com.adguard.corelibs.proxy.ConnectionInfo connectionInfo, com.adguard.corelibs.proxy.FilterAction filterAction) {
        kotlin.jvm.internal.p.g((Object) protocol, "protocol");
        kotlin.jvm.internal.p.g((Object) connectionInfo, "connectionInfo");
        kotlin.jvm.internal.p.g((Object) filterAction, "filterAction");
        this.a = protocol;
        this.b = value;
        this.c = value2;
        this.d = connectionInfo;
        this.e = filterAction;
    }

    public final long a() {
        return this.i;
    }

    public final long b() {
        return this.h;
    }

    public final long c() {
        return this.c;
    }

    public final com.adguard.corelibs.proxy.ConnectionInfo d() {
        return this.d;
    }

    public final com.adguard.corelibs.proxy.FilterAction e() {
        return this.e;
    }

    public final com.adguard.corelibs.network.Protocol f() {
        return this.a;
    }

    public final int g() {
        return this.g;
    }

    public final int h() {
        return this.f;
    }

    public final long i() {
        return this.b;
    }

    public final com.adguard.corelibs.proxy.TlsInfoEvent j() {
        return this.j;
    }

    public final void k(long value) {
        this.i = value;
    }

    public final void l(long value) {
        this.h = value;
    }

    public final void m(com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent) {
        this.k = dnsMessageEvent;
    }

    public final void n(int value) {
        this.g = value;
    }

    public final void o(int value) {
        this.f = value;
    }

    public final void p(com.adguard.corelibs.proxy.TlsInfoEvent tlsInfoEvent) {
        this.j = tlsInfoEvent;
    }
}
