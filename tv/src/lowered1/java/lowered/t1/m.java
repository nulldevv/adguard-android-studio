package lowered.t1;

/** t1.m */
public final class m {
    /** Lt1/m$a; */
    public static Object y;
    /** LF2/n; */
    public static Object z;
    /** Lr3/b; */
    public Object a;
    /** La3/c; */
    public Object b;
    /** Ljava/lang/Boolean; */
    public Object c;
    /** Ljava/lang/Boolean; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/List; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;
    /** Ljava/lang/Boolean; */
    public Object h;
    /** Ljava/lang/Boolean; */
    public Object i;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object j;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object k;
    /** Ljava/lang/Long; */
    public Object l;
    /** Ljava/lang/Long; */
    public Object m;
    public String n;
    public String o;
    /** Ljava/lang/Long; */
    public Object p;
    /** Ljava/lang/Boolean; */
    public Object q;
    /** Ljava/util/List; */
    public Object r;
    /** Ljava/lang/Boolean; */
    public Object s;
    /** Ljava/lang/Boolean; */
    public Object t;
    /** Ljava/lang/Boolean; */
    public Object u;
    /** Ljava/lang/Boolean; */
    public Object v;
    /** Ljava/lang/Boolean; */
    public Object w;
    /** Ljava/lang/Boolean; */
    public Object x;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t1.m$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t1.m$a) o0).$init(o1);
        api.t1.m.y = o0;
        o0 = api.F2.q.a;
        o1 = api.t1.l.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.t1.m.z = o0;
        return;
    }

    /** <init>(Lr3/b;La3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.m) self).a = arg1;
        ((api.t1.m) self).b = arg2;
        return;
    }

    /** a(Lt1/m;)La3/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.t1.m) arg1).b;
        return arg1;
    }

    /** A0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.m) self).a;
                    o1 = api.o1.p.DnsAdBlockingRulesBlockingType;
                    o2 = ((api.t1.m) self).j;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o0 = ((api.r3.b) o0).p(o1, o2);
                    o0 = ((api.t1.m) self).b(o0);
                    return o0;
            }
        }
    }

    /** B0(Ljava/lang/Boolean;)V */
    public static void B0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsEnabled;
        ((api.r3.b) o0).q(o1, arg1);
        return;
    }

    /** C0()Ljava/lang/Long; */
    public static Object C0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsCacheSize;
        o2 = ((api.t1.m) self).p;
        o0 = ((api.r3.b) o0).e(o1, o2);
        return o0;
    }

    /** D0()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object D0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsFallbackUpstreamsType;
        o2 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.Companion;
        o0 = ((api.r3.b) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.DnsFallbackUpstreamsType.class);
        return o0;
    }

    /** E0()Ljava/util/List; */
    public static Object E0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsOutboundProxyAutomaticUpstreams;
        o2 = ((api.t1.m) self).r;
        o3 = api.t1.m$e.$allocate();
        ((api.t1.m$e) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** F0()Ljava/lang/Boolean; */
    public static Object F0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsDetectSearchDomains;
        o2 = ((api.t1.m) self).h;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** G0()Ljava/lang/Boolean; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.FilterSecureDnsEnabled;
        o2 = ((api.t1.m) self).w;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** H0()Ljava/lang/Boolean; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.EnableUpstreamsValidation;
        o2 = ((api.t1.m) self).v;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** I0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.m) self).a;
                    o1 = api.o1.p.DnsHostsRulesBlockingType;
                    o2 = ((api.t1.m) self).k;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o0 = ((api.r3.b) o0).p(o1, o2);
                    o0 = ((api.t1.m) self).b(o0);
                    return o0;
            }
        }
    }

    /** J0()Ljava/lang/Boolean; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.PostQuantumCryptographyEnabled;
        o2 = ((api.t1.m) self).x;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** R()Ljava/lang/Boolean; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsEnabled;
        o2 = ((api.t1.m) self).c;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** b(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    try {
                        iA1 = ((api.java.lang.Number) arg1).intValue();
                        o0 = api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode.fromCode(iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o0;
            }
        }
    }

    /** l0()Ljava/lang/Boolean; */
    public static Object l0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsFilteringEnabled;
        o2 = ((api.t1.m) self).d;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** m0()Ljava/lang/Long; */
    public static Object m0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsRequestTimeout;
        o2 = ((api.t1.m) self).l;
        o0 = ((api.r3.b) o0).e(o1, o2);
        return o0;
    }

    /** n0()Ljava/lang/String; */
    public static Object n0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsCustomBlockingIpv6;
        o2 = ((api.t1.m) self).o;
        o0 = ((api.r3.b) o0).c(o1, o2);
        return o0;
    }

    /** o0()Ljava/lang/Boolean; */
    public static Object o0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.EnableFallbackForNonFallbackDomains;
        o2 = ((api.t1.m) self).u;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** p0()Ljava/util/List; */
    public static Object p0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsBootstrapUpstreams;
        o2 = ((api.t1.m) self).f;
        o3 = api.t1.m$b.$allocate();
        ((api.t1.m$b) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** q0()Ljava/util/List; */
    public static Object q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsFallbackDomains;
        o2 = ((api.t1.m) self).g;
        o3 = api.t1.m$c.$allocate();
        ((api.t1.m$c) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** r0()Ljava/lang/Boolean; */
    public static Object r0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsUseSystemDnsResolverForAutomaticDns;
        o2 = ((api.t1.m) self).i;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** s0()Ljava/lang/Boolean; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.TryHttp3ForDoH;
        o2 = ((api.t1.m) self).s;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** t0()Ljava/lang/String; */
    public static Object t0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsCustomBlockingIpv4;
        o2 = ((api.t1.m) self).n;
        o0 = ((api.r3.b) o0).c(o1, o2);
        return o0;
    }

    /** u0()Ljava/lang/Boolean; */
    public static Object u0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsBlockEch;
        o2 = ((api.t1.m) self).q;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** v0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object v0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsBootstrapUpstreamsType;
        o2 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.Companion;
        o0 = ((api.r3.b) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.DnsBootstrapUpstreamsType.class);
        return o0;
    }

    /** w0()Ljava/util/List; */
    public static Object w0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsFallbackUpstreams;
        o2 = ((api.t1.m) self).e;
        o3 = api.t1.m$d.$allocate();
        ((api.t1.m$d) o3).$init(self);
        o0 = ((api.r3.b) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** x0()Ljava/lang/Long; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.DnsBlockedResponseTtlSecs;
        o2 = ((api.t1.m) self).m;
        o0 = ((api.r3.b) o0).e(o1, o2);
        return o0;
    }

    /** y0()Ljava/lang/Boolean; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.EnableServfailOnUpstreamsFailure;
        o2 = ((api.t1.m) self).t;
        o0 = ((api.r3.b) o0).a(o1, o2);
        return o0;
    }

    /** z0()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.m) self).a;
        o1 = api.o1.p.FilterSecureDnsType;
        o2 = api.com.adguard.android.storage.FilterSecureDnsType.Companion;
        o0 = ((api.r3.b) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.FilterSecureDnsType.class);
        return o0;
    }
}
