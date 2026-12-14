package lowered.y;

/** y.d$c */
public final class d$c {
    /** Ly/d$c; */
    public static Object a;
    /** Le7/g; */
    public static Object b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static boolean f;
    /** Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object g;
    public static boolean h;
    /** Ljava/util/List; */
    public static Object i;
    /** Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object j;
    /** Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        o0 = api.y.d$c.$allocate();
        ((api.y.d$c) o0).$init();
        api.y.d$c.a = o0;
        o1 = api.y.d$c$a.e;
        o1 = api.e7.h.b(o1);
        api.y.d$c.b = o1;
        o1 = ((api.y.d$c) o0).l();
        i1 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o1).isEnableHttp3();
        api.y.d$c.c = i1;
        o1 = ((api.y.d$c) o0).l();
        i1 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o1).isEnableServfailOnUpstreamsFailure();
        api.y.d$c.d = i1;
        o1 = ((api.y.d$c) o0).l();
        i1 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o1).isEnableFallbackOnUpstreamsFailure();
        api.y.d$c.e = i1;
        o1 = ((api.y.d$c) o0).l();
        i1 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o1).isEnableParallelUpstreamQueries();
        api.y.d$c.f = i1;
        o1 = api.com.adguard.android.storage.FilterSecureDnsType.FilterOnTheFly;
        api.y.d$c.g = o1;
        o0 = ((api.y.d$c) o0).l();
        i0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).isEnablePostQuantumCryptography();
        api.y.d$c.h = i0;
        o0 = "[2a10:50c0::1:ff]";
        o1 = "[2a10:50c0::2:ff]";
        o2 = "94.140.14.140";
        o3 = "94.140.14.141";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.f7.q.p(o0);
        api.y.d$c.i = o0;
        o0 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.Automatic;
        api.y.d$c.j = o0;
        o0 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.Automatic;
        api.y.d$c.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d$c) self).l();
        o0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).getAdblockRulesBlockingMode();
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** c()J */
    public static long c(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.y.d$c) self).l();
        l0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).getBlockedResponseTtlSecs();
        return l0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.y.d$c) self).l();
        i0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).isBlockEch();
        return i0;
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** f()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y.d$c.k;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d$c) self).l();
        o0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).getCustomBlockingIpv4();
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d$c) self).l();
        o0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).getCustomBlockingIpv6();
        return o0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.y.d$c) self).l();
        i0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).isDetectSearchDomains();
        return i0;
    }

    /** j()Ljava/util/List; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** k()J */
    public static long k(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.y.d$c) self).l();
        l0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).getDnsCacheSize();
        return l0;
    }

    /** l()Lcom/adguard/dnslibs/proxy/DnsProxySettings; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y.d$c.b;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.dnslibs.proxy.DnsProxySettings.class);
        return o0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.y.d$c.e;
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.y.d$c.f;
        return i0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.y.d$c.d;
        return i0;
    }

    /** p()Ljava/util/List; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d$c) self).l();
        o0 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).getFallbackDomains();
        return o0;
    }

    /** q()Ljava/util/List; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** r()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y.d$c.j;
        return o0;
    }

    /** s()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y.d$c.g;
        return o0;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y.d$c.i;
        return o0;
    }

    /** u()Z */
    public static int u(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.y.d$c.h;
        return i0;
    }

    /** v()Ljava/util/Map; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.L.h();
        return o0;
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.y.d$c.c;
        return i0;
    }
}
