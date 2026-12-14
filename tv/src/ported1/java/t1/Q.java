package t1;

/** ProtectionSettingsStorageImpl.kt */
public final class Q implements t1.P {
    public final r3.b a;
    public final a3.c b;
    public final o3.a c;
    public java.util.List d;
    public Boolean e;
    public Boolean f;
    public String g;
    public String h;
    public final m6.g i;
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

    public Q(r3.b prefsAdapter, a3.c jsonSerializer, o3.a fsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
        this.c = fsAdapter;
        t1.Q$a item = new t1.Q$a(this);
        m6.g item2 = m6.h.a((B6.a) item);
        this.i = item2;
    }

    public static final o3.a l(t1.Q item) {
        return item.c;
    }

    public static final a3.c m(t1.Q item) {
        return item.b;
    }

    public Long C() {
        r3.b item = this.a;
        o1.p item2 = o1.p.VpnRevocationRecoveryRescheduleDelay;
        Long item3 = this.n;
        return item.e((h3.c) item2, item3);
    }

    public String K() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ExcludedPackagesAndUids;
        String text = this.g;
        return item.c((h3.c) item2, text);
    }

    public String S() {
        m6.g item = this.i;
        Object object = item.getValue();
        return (String) object;
    }

    public Boolean a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.TcpKeepAliveProbes;
        Boolean item3 = this.r;
        return item.a((h3.c) item2, item3);
    }

    public Integer b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.TcpKeepAliveTimeoutSeconds;
        Integer integer = this.t;
        return item.p((h3.c) item2, integer);
    }

    public String c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ExcludedIPv6Routes;
        String text = this.q;
        return item.c((h3.c) item2, text);
    }

    public Integer d() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ProxyPort;
        Integer integer = this.j;
        return item.p((h3.c) item2, integer);
    }

    public Integer e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.TcpKeepAliveIdleTimeSeconds;
        Integer integer = this.s;
        return item.p((h3.c) item2, integer);
    }

    public String f() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ExcludedIPv4Routes;
        String text = this.p;
        return item.c((h3.c) item2, text);
    }

    public Boolean g() {
        r3.b item = this.a;
        o1.p item2 = o1.p.IPv6FilteringEnabled;
        Boolean item3 = this.o;
        return item.a((h3.c) item2, item3);
    }

    public Boolean h() {
        r3.b item = this.a;
        o1.p item2 = o1.p.RemovedHtmlLogEnabled;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }

    public Boolean i() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ScriptletsDebuggingEnabled;
        Boolean item3 = this.f;
        return item.a((h3.c) item2, item3);
    }

    public java.util.List j() {
        r3.b item = this.a;
        o1.p item2 = o1.p.PortRanges;
        java.util.List list = this.d;
        t1.Q$b item3 = new t1.Q$b(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void k(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.LastTimeProtectionEnabled;
        item2.q((h3.c) item3, item);
    }

    public Long k0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.VpnRevocationRecoveryDelay;
        Long item3 = this.m;
        return item.e((h3.c) item2, item3);
    }

    public String p() {
        r3.b item = this.a;
        o1.p item2 = o1.p.QuicBypassPackages;
        String text = this.h;
        return item.c((h3.c) item2, text);
    }

    public com.adguard.android.storage.RoutingMode q0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.RoutingMode;
        com.adguard.android.storage.RoutingMode.Companion companion = com.adguard.android.storage.RoutingMode.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.storage.RoutingMode) item3;
    }

    public Boolean r() {
        r3.b item = this.a;
        o1.p item2 = o1.p.LastTimeProtectionEnabled;
        Boolean item3 = this.l;
        return item.a((h3.c) item2, item3);
    }

    public Boolean v() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ReconfigureAutoProxyOnNetworkChange;
        Boolean item3 = this.k;
        return item.a((h3.c) item2, item3);
    }
}
