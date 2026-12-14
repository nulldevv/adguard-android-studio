package n1;

/** SupportClasses.kt */
public final class g {
    public final boolean a;
    public final java.util.List b;
    public final W2.a c;
    public final W2.a d;
    public final boolean e;
    public final N0.f f;
    public final boolean g;
    public final r.c h;
    public final B6.a i;
    public final int j;
    public final boolean k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final java.util.List p;
    public final String q;
    public final boolean r;
    public final java.util.List s;
    public final com.adguard.corelibs.network.OutboundProxyConfig t;

    public g(boolean flag, java.util.List networkRules, W2.a excludedApps, W2.a item, boolean flag2, N0.f item2, boolean flag3, r.c item3, B6.a item4, int value, boolean flag4, String text, boolean flag5, boolean flag6, boolean flag7, java.util.List list, String text2, boolean flag8, java.util.List list2, com.adguard.corelibs.network.OutboundProxyConfig outboundProxyConfig) {
        kotlin.jvm.internal.p.f((Object) networkRules, "networkRules");
        kotlin.jvm.internal.p.f((Object) excludedApps, "excludedApps");
        kotlin.jvm.internal.p.f((Object) item, "bypassQuicPackageExclusions");
        kotlin.jvm.internal.p.f((Object) item2, "permissionsChecker");
        kotlin.jvm.internal.p.f((Object) item3, "connectionsManager");
        kotlin.jvm.internal.p.f((Object) item4, "createConnectionFilter");
        kotlin.jvm.internal.p.f((Object) text, "ipv4Address");
        kotlin.jvm.internal.p.f((Object) list, "excludedIPv4Routes");
        kotlin.jvm.internal.p.f((Object) text2, "ipv6Address");
        kotlin.jvm.internal.p.f((Object) list2, "excludedIPv6Routes");
        this.a = flag;
        this.b = networkRules;
        this.c = excludedApps;
        this.d = item;
        this.e = flag2;
        this.f = item2;
        this.g = flag3;
        this.h = item3;
        this.i = item4;
        this.j = value;
        this.k = flag4;
        this.l = text;
        this.m = flag5;
        this.n = flag6;
        this.o = flag7;
        this.p = list;
        this.q = text2;
        this.r = flag8;
        this.s = list2;
        this.t = outboundProxyConfig;
    }

    public final boolean a() {
        return this.a;
    }

    public final W2.a b() {
        return this.d;
    }

    public final r.c c() {
        return this.h;
    }

    public final B6.a d() {
        return this.i;
    }

    public final boolean e() {
        return this.e;
    }

    public final W2.a f() {
        return this.c;
    }

    public final java.util.List g() {
        return this.p;
    }

    public final java.util.List h() {
        return this.s;
    }

    public final boolean i() {
        return this.o;
    }

    public final boolean j() {
        return this.n;
    }

    public final boolean k() {
        return this.m;
    }

    public final String l() {
        return this.l;
    }

    public final String m() {
        return this.q;
    }

    public final boolean n() {
        return this.r;
    }

    public final int o() {
        return this.j;
    }

    public final java.util.List p() {
        return this.b;
    }

    public final com.adguard.corelibs.network.OutboundProxyConfig q() {
        return this.t;
    }

    public final N0.f r() {
        return this.f;
    }

    public final boolean s() {
        return this.k;
    }
}
