package lowered.E1;

/** E1.m */
public final class m {
    /** LE1/m$a; */
    public static Object y;
    /** LC3/n; */
    public static Object z;
    /** Lo4/b; */
    public Object a;
    /** LX3/c; */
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
        o0 = api.E1.m$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E1.m$a) o0).$init(o1);
        api.E1.m.y = o0;
        o0 = api.C3.q.a;
        o1 = api.E1.l.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.E1.m.z = o0;
        return;
    }

    /** <init>(Lo4/b;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E1.m) self).a = arg1;
        ((api.E1.m) self).b = arg2;
        return;
    }

    /** a(LE1/m;)LX3/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.E1.m) arg1).b;
        return arg1;
    }

    /** A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsBootstrapUpstreamsType;
        o2 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.Companion;
        o0 = ((api.o4.b) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.DnsBootstrapUpstreamsType.class);
        return o0;
    }

    /** B()Ljava/lang/String; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsCustomBlockingIpv6;
        o2 = ((api.E1.m) self).o;
        o0 = ((api.o4.b) o0).n(o1, o2);
        return o0;
    }

    /** B1()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object B1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.FilterSecureDnsType;
        o2 = api.com.adguard.android.storage.FilterSecureDnsType.Companion;
        o0 = ((api.o4.b) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.FilterSecureDnsType.class);
        return o0;
    }

    /** E3()Ljava/lang/Boolean; */
    public static Object E3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.PostQuantumCryptographyEnabled;
        o2 = ((api.E1.m) self).x;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V */
    public static void F3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsFallbackUpstreamsType;
        ((api.o4.b) o0).d(o1, arg1);
        return;
    }

    /** G()Ljava/lang/Boolean; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.EnableFallbackForNonFallbackDomains;
        o2 = ((api.E1.m) self).u;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** G3(Ljava/lang/Boolean;)V */
    public static void G3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.EnableUpstreamsValidation;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** H3(Ljava/lang/String;)V */
    public static void H3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsCustomBlockingIpv4;
        ((api.o4.b) o0).j(o1, arg1);
        return;
    }

    /** I3(Ljava/lang/Long;)V */
    public static void I3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsCacheSize;
        ((api.o4.b) o0).b(o1, arg1);
        return;
    }

    /** J0()Ljava/util/List; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsFallbackUpstreams;
        o2 = ((api.E1.m) self).e;
        o3 = api.E1.m$f.$allocate();
        ((api.E1.m$f) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object J1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.m) self).a;
                    o1 = api.z1.p.DnsAdBlockingRulesBlockingType;
                    o2 = ((api.E1.m) self).j;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o0 = ((api.o4.b) o0).h(o1, o2);
                    o0 = ((api.E1.m) self).b(o0);
                    return o0;
            }
        }
    }

    /** J3(Ljava/lang/Boolean;)V */
    public static void J3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsFilteringEnabled;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** K3(Ljava/lang/Boolean;)V */
    public static void K3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.EnableFallbackForNonFallbackDomains;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** L()Ljava/util/List; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsBootstrapUpstreams;
        o2 = ((api.E1.m) self).f;
        o3 = api.E1.m$b.$allocate();
        ((api.E1.m$b) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** L2()Ljava/lang/Boolean; */
    public static Object L2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.FilterSecureDnsEnabled;
        o2 = ((api.E1.m) self).w;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** L3(Ljava/lang/Boolean;)V */
    public static void L3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsUseSystemDnsResolverForAutomaticDns;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** M2()Ljava/lang/Boolean; */
    public static Object M2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.EnableUpstreamsValidation;
        o2 = ((api.E1.m) self).v;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** M3(Ljava/lang/Boolean;)V */
    public static void M3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsDetectSearchDomains;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** N3(Ljava/util/List;)V */
    public static void N3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsBootstrapUpstreams;
        arg1 = api.x3.g.b(arg1);
        o2 = api.E1.m$c.$allocate();
        ((api.E1.m$c) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** O3(Ljava/lang/Boolean;)V */
    public static void O3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.FilterSecureDnsEnabled;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** P()Ljava/util/List; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsFallbackDomains;
        o2 = ((api.E1.m) self).g;
        o3 = api.E1.m$d.$allocate();
        ((api.E1.m$d) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** P3(Ljava/lang/Boolean;)V */
    public static void P3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.PostQuantumCryptographyEnabled;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** Q3(Ljava/lang/Long;)V */
    public static void Q3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsRequestTimeout;
        ((api.o4.b) o0).b(o1, arg1);
        return;
    }

    /** R()Ljava/lang/Boolean; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsUseSystemDnsResolverForAutomaticDns;
        o2 = ((api.E1.m) self).i;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** R3(Ljava/lang/Boolean;)V */
    public static void R3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.TryHttp3ForDoH;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** S3(Ljava/lang/Long;)V */
    public static void S3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsBlockedResponseTtlSecs;
        ((api.o4.b) o0).b(o1, arg1);
        return;
    }

    /** T3(Ljava/lang/Boolean;)V */
    public static void T3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsEnabled;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** U()Ljava/lang/Boolean; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.TryHttp3ForDoH;
        o2 = ((api.E1.m) self).s;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** U2(Ljava/util/List;)V */
    public static void U2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsOutboundProxyAutomaticUpstreams;
        o2 = api.E1.m$i.$allocate();
        ((api.E1.m$i) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** U3(Ljava/lang/Boolean;)V */
    public static void U3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.EnableServfailOnUpstreamsFailure;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** V3(Ljava/lang/Boolean;)V */
    public static void V3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsBlockEch;
        ((api.o4.b) o0).m(o1, arg1);
        return;
    }

    /** W()Ljava/lang/String; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsCustomBlockingIpv4;
        o2 = ((api.E1.m) self).n;
        o0 = ((api.o4.b) o0).n(o1, o2);
        return o0;
    }

    /** W0(Ljava/util/List;)V */
    public static void W0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsFallbackDomains;
        arg1 = api.x3.g.b(arg1);
        o2 = api.E1.m$e.$allocate();
        ((api.E1.m$e) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** W1()Ljava/lang/Long; */
    public static Object W1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsCacheSize;
        o2 = ((api.E1.m) self).p;
        o0 = ((api.o4.b) o0).g(o1, o2);
        return o0;
    }

    /** W3(Ljava/util/List;)V */
    public static void W3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsFallbackUpstreams;
        arg1 = api.x3.g.b(arg1);
        o2 = api.E1.m$g.$allocate();
        ((api.E1.m$g) o2).$init(self);
        ((api.o4.b) o0).i(o1, arg1, o2);
        return;
    }

    /** X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsFallbackUpstreamsType;
        o2 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.Companion;
        o0 = ((api.o4.b) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.DnsFallbackUpstreamsType.class);
        return o0;
    }

    /** X3(Ljava/lang/String;)V */
    public static void X3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsCustomBlockingIpv6;
        ((api.o4.b) o0).j(o1, arg1);
        return;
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

    /** d2()Ljava/lang/Boolean; */
    public static Object d2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsEnabled;
        o2 = ((api.E1.m) self).c;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void e1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.m) self).a;
                    o1 = api.z1.p.DnsAdBlockingRulesBlockingType;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) arg1).getCode();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.o4.b) o0).t(o1, arg1);
                    return;
            }
        }
    }

    /** f1()Ljava/lang/Long; */
    public static Object f1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsBlockedResponseTtlSecs;
        o2 = ((api.E1.m) self).m;
        o0 = ((api.o4.b) o0).g(o1, o2);
        return o0;
    }

    /** i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V */
    public static void i1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsBootstrapUpstreamsType;
        ((api.o4.b) o0).d(o1, arg1);
        return;
    }

    /** i2()Ljava/util/List; */
    public static Object i2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsOutboundProxyAutomaticUpstreams;
        o2 = ((api.E1.m) self).r;
        o3 = api.E1.m$h.$allocate();
        ((api.E1.m$h) o3).$init(self);
        o0 = ((api.o4.b) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** i3()Ljava/lang/Boolean; */
    public static Object i3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsFilteringEnabled;
        o2 = ((api.E1.m) self).d;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object m3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.m) self).a;
                    o1 = api.z1.p.DnsHostsRulesBlockingType;
                    o2 = ((api.E1.m) self).k;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o0 = ((api.o4.b) o0).h(o1, o2);
                    o0 = ((api.E1.m) self).b(o0);
                    return o0;
            }
        }
    }

    /** n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.m) self).a;
                    o1 = api.z1.p.DnsHostsRulesBlockingType;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) arg1).getCode();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.o4.b) o0).t(o1, arg1);
                    return;
            }
        }
    }

    /** r0()Ljava/lang/Boolean; */
    public static Object r0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsBlockEch;
        o2 = ((api.E1.m) self).q;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** r1()Ljava/lang/Boolean; */
    public static Object r1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.EnableServfailOnUpstreamsFailure;
        o2 = ((api.E1.m) self).t;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }

    /** t()Ljava/lang/Long; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsRequestTimeout;
        o2 = ((api.E1.m) self).l;
        o0 = ((api.o4.b) o0).g(o1, o2);
        return o0;
    }

    /** v(Lcom/adguard/android/storage/FilterSecureDnsType;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.FilterSecureDnsType;
        ((api.o4.b) o0).d(o1, arg1);
        return;
    }

    /** x2()Ljava/lang/Boolean; */
    public static Object x2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.m) self).a;
        o1 = api.z1.p.DnsDetectSearchDomains;
        o2 = ((api.E1.m) self).h;
        o0 = ((api.o4.b) o0).s(o1, o2);
        return o0;
    }
}
