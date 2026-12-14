package E1;

/** ProtectionSettingsStorageImpl.kt */
public final class Q implements E1.P {
    public final o4.b a;
    public final X3.c b;
    public final l4.c c;
    public java.util.List d;
    public Boolean e;
    public Boolean f;
    public String g;
    public String h;
    public final e7.g i;
    public Integer j;
    public Boolean k;
    public Boolean l;
    public Long m;
    public Long n;
    public Boolean o;
    public String p;
    public String q;
    public Boolean r;
    public Integer s;
    public Integer t;

    public Q(o4.b prefsAdapter, X3.c jsonSerializer, l4.c fsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
        this.c = fsAdapter;
        E1.Q$a item = new E1.Q$a(this);
        e7.g item2 = e7.h.b((t7.a) item);
        this.i = item2;
    }

    public static final l4.c a(E1.Q item) {
        return item.c;
    }

    public static final X3.c b(E1.Q item) {
        return item.b;
    }

    public void A3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ScriptletsDebuggingEnabled;
        item2.m((e4.c) item3, item);
    }

    public void B3(Long item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.VpnRevocationRecoveryDelay;
        item2.b((e4.c) item3, item);
    }

    public void C3(Long item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.VpnRevocationRecoveryRescheduleDelay;
        item2.b((e4.c) item3, item);
    }

    public void D3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.TcpKeepAliveIdleTimeSeconds;
        item.t((e4.c) item2, integer);
    }

    public void E3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.RemovedHtmlLogEnabled;
        item2.m((e4.c) item3, item);
    }

    public Boolean F1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.IPv6FilteringEnabled;
        Boolean item3 = this.o;
        return item.s((e4.c) item2, item3);
    }

    public void F3(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedIPv6Routes;
        item.j((e4.c) item2, text);
    }

    public void G3(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedIPv4Routes;
        item.j((e4.c) item2, text);
    }

    public void H3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.LastTimeProtectionEnabled;
        item2.m((e4.c) item3, item);
    }

    public void I3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.TcpKeepAliveProbes;
        item2.m((e4.c) item3, item);
    }

    public void J3(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.PortRanges;
        E1.Q$c item3 = new E1.Q$c(this);
        item.i((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public Integer K0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.TcpKeepAliveIdleTimeSeconds;
        Integer integer = this.s;
        return item.h((e4.c) item2, integer);
    }

    public void K3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ProxyPort;
        item.t((e4.c) item2, integer);
    }

    public String L1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedPackagesAndUids;
        String text = this.g;
        return item.n((e4.c) item2, text);
    }

    public Boolean O() {
        o4.b item = this.a;
        z1.p item2 = z1.p.TcpKeepAliveProbes;
        Boolean item3 = this.r;
        return item.s((e4.c) item2, item3);
    }

    public Boolean Q1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.RemovedHtmlLogEnabled;
        Boolean item3 = this.e;
        return item.s((e4.c) item2, item3);
    }

    public Boolean T1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ScriptletsDebuggingEnabled;
        Boolean item3 = this.f;
        return item.s((e4.c) item2, item3);
    }

    public Integer V() {
        o4.b item = this.a;
        z1.p item2 = z1.p.TcpKeepAliveTimeoutSeconds;
        Integer integer = this.t;
        return item.h((e4.c) item2, integer);
    }

    public String X() {
        o4.b item = this.a;
        z1.p item2 = z1.p.QuicBypassPackages;
        String text = this.h;
        return item.n((e4.c) item2, text);
    }

    public void b2(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedPackagesAndUids;
        item.j((e4.c) item2, text);
    }

    public void b3(com.adguard.android.storage.RoutingMode routingMode) {
        o4.b item = this.a;
        z1.p item2 = z1.p.RoutingMode;
        item.d((e4.c) item2, (x5.e) routingMode);
    }

    public Boolean d0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.LastTimeProtectionEnabled;
        Boolean item3 = this.l;
        return item.s((e4.c) item2, item3);
    }

    public String f2() {
        e7.g item = this.i;
        Object object = item.getValue();
        return (String) object;
    }

    public Long h1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.VpnRevocationRecoveryRescheduleDelay;
        Long item3 = this.n;
        return item.g((e4.c) item2, item3);
    }

    public Long h3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.VpnRevocationRecoveryDelay;
        Long item3 = this.m;
        return item.g((e4.c) item2, item3);
    }

    public String s1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedIPv4Routes;
        String text = this.p;
        return item.n((e4.c) item2, text);
    }

    public Boolean u0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ReconfigureAutoProxyOnNetworkChange;
        Boolean item3 = this.k;
        return item.s((e4.c) item2, item3);
    }

    public String v0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedIPv6Routes;
        String text = this.q;
        return item.n((e4.c) item2, text);
    }

    public void w0(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.QuicBypassPackages;
        item.j((e4.c) item2, text);
    }

    public com.adguard.android.storage.RoutingMode w3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.RoutingMode;
        com.adguard.android.storage.RoutingMode.Companion companion = com.adguard.android.storage.RoutingMode.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.storage.RoutingMode) item3;
    }

    public java.util.List x() {
        o4.b item = this.a;
        z1.p item2 = z1.p.PortRanges;
        java.util.List list = this.d;
        E1.Q$b item3 = new E1.Q$b(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void x3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ReconfigureAutoProxyOnNetworkChange;
        item2.m((e4.c) item3, item);
    }

    public Integer y0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ProxyPort;
        Integer integer = this.j;
        return item.h((e4.c) item2, integer);
    }

    public void y3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.TcpKeepAliveTimeoutSeconds;
        item.t((e4.c) item2, integer);
    }

    public void z3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.IPv6FilteringEnabled;
        item2.m((e4.c) item3, item);
    }
}
