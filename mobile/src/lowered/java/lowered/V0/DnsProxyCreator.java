package lowered.V0;

/** DnsProxyCreator.kt (V0.a) */
public final class DnsProxyCreator {
    /** LV0/a; */
    public static Object a;
    /** LC3/n; */
    public static Object log;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.V0.DnsProxyCreator.$allocate();
        ((api.V0.DnsProxyCreator) o0).$init();
        api.V0.DnsProxyCreator.a = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.V0.DnsProxyCreator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.V0.DnsProxyCreator.log = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** d(ZLy/c$e;Ljava/util/List;)Ljava/util/List; */
    public static Object d(int arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.y.DnsFilteringManager$e) arg2).getOutboundProxyUpstreams();
                case 2:
                    return arg3;
            }
        }
    }

    /** j(LV0/a;Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;ILjava/lang/Object;)Ljava/util/List; */
    public static Object j(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.q.m();
                case 2:
                    arg1 = ((api.V0.DnsProxyCreator) arg1).i(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** a(Ljava/util/List;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.G5.Networker.n;
                    i5 = 2;
                    i1 = api.G5.NetworkerCommonPart.f(o4, o3, i2, i5, o1);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    o1 = o0;
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    i2 = 1;
                case 6:
                    return i2;
            }
        }
    }

    /** b(Ly/c$e;ZLjava/util/List;Landroid/util/SparseArray;)Lcom/adguard/dnslibs/proxy/Dns64Settings; */
    public static Object b(Object self, Object params, int needSetUpDns64, Object upstreamsForDNS64, Object ids) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA2 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (needSetUpDns64 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    params = null;
                    return params;
                case 2:
                    oA2 = api.com.adguard.dnslibs.proxy.Dns64Settings.$allocate();
                    ((api.com.adguard.dnslibs.proxy.Dns64Settings) oA2).$init();
                    o0 = api.V0.DnsProxyCreator.a;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o1 = upstreamsForDNS64;
                    o3 = ids;
                    upstreamsForDNS64 = api.V0.DnsProxyCreator.j(o0, o1, o2, o3, i4, o5);
                    ((api.com.adguard.dnslibs.proxy.Dns64Settings) oA2).setUpstreams(upstreamsForDNS64);
                    lA3 = ((api.y.DnsFilteringManager$e) params).getWaitTimeForDNS64();
                    ((api.com.adguard.dnslibs.proxy.Dns64Settings) oA2).setWaitTimeMs(lA3);
                    lA3 = ((api.y.DnsFilteringManager$e) params).getMaxTriesForDNS64();
                    ((api.com.adguard.dnslibs.proxy.Dns64Settings) oA2).setMaxTries(lA3);
                    return oA2;
            }
        }
    }

    /** c(Landroid/content/Context;IILy/c$e;LI0/c;ZLG/n;Lc1/n;Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/dnslibs/proxy/DnsProxy; */
    public static Object c(Object self, Object context, int port, int blockEchListenerPort, Object paramsFromDnsFiltering, Object outboundProxyConfig, int activeIPv6InterfaceExist, Object filteringLogManager, Object statisticsManager, Object routingMode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o20 = null;
        int i1 = 0, i4 = 0, i7 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i19 = 0, i20 = 0;
        long l3 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = context;
                    o2 = paramsFromDnsFiltering;
                    o3 = outboundProxyConfig;
                    i4 = activeIPv6InterfaceExist;
                    o5 = filteringLogManager;
                    o6 = statisticsManager;
                    o7 = routingMode;
                    o8 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o8);
                    o8 = "paramsFromDnsFiltering";
                    api.kotlin.jvm.internal.Intrinsics.g(o2, o8);
                    o8 = "filteringLogManager";
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o8);
                    o8 = "statisticsManager";
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o8);
                    o8 = "routingMode";
                    api.kotlin.jvm.internal.Intrinsics.g(o7, o8);
                    o8 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o8).$init();
                    i9 = ((api.V0.DnsProxyCreator) o0).m(o3);
                    o10 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getDefaultUpstreams();
                    o10 = ((api.V0.DnsProxyCreator) o0).k(o10);
                    o11 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getSystemUpstreamsWithoutVpnInterfaces();
                    o12 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getSystemUpstreamsWithVpnInterfaces();
                    o13 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (o7 != o13) { block = 2; continue; }
                case 1:
                    o12 = o11;
                case 2:
                    o7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getUpstreams();
                    if (o7 == null) { block = 6; continue; }
                case 3:
                    i7 = ((api.java.util.Collection) o7).isEmpty();
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getUpstreams();
                    block = 9; continue;
                case 6:
                    i7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getAutomaticDns();
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o7 = api.V0.DnsProxyCreator.d(i9, o2, o11);
                    block = 9; continue;
                case 8:
                    o7 = o11;
                case 9:
                    i13 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).isIPv6Available();
                    o7 = ((api.V0.DnsProxyCreator) o0).n(o7, i4, i13, o10);
                    o13 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getFallbackUpstreams();
                    if (o13 == null) { block = 13; continue; }
                case 10:
                    i13 = ((api.java.util.Collection) o13).isEmpty();
                    if (i13 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o11 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getFallbackUpstreams();
                    block = 14; continue;
                case 13:
                    o11 = api.V0.DnsProxyCreator.d(i9, o2, o11);
                case 14:
                    i13 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).isIPv6Available();
                    o11 = ((api.V0.DnsProxyCreator) o0).n(o11, i4, i13, o10);
                    o13 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getBootstrapUpstreams();
                    if (o13 == null) { block = 18; continue; }
                case 15:
                    i13 = ((api.java.util.Collection) o13).isEmpty();
                    if (i13 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o13 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getBootstrapUpstreams();
                    block = 19; continue;
                case 18:
                    o13 = api.V0.DnsProxyCreator.d(i9, o2, o12);
                case 19:
                    i14 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).isIPv6Available();
                    o10 = ((api.V0.DnsProxyCreator) o0).n(o13, i4, i14, o10);
                    o9 = api.V0.DnsProxyCreator.d(i9, o2, o12);
                    i12 = ((api.V0.DnsProxyCreator) o0).a(o9);
                    i20 = 0;
                    o20 = null;
                    if (i12 != 0) { block = 27; continue; }
                case 20:
                    i12 = (o9 instanceof api.java.util.Collection ? 1 : 0);
                    if (i12 == 0) { block = 23; continue; }
                case 21:
                    i12 = ((api.java.util.Collection) o9).isEmpty();
                    if (i12 == 0) { block = 23; continue; }
                case 22:
                    block = 27; continue;
                case 23:
                    o12 = ((api.java.lang.Iterable) o9).iterator();
                case 24:
                    i14 = ((api.java.util.Iterator) o12).hasNext();
                    if (i14 == 0) { block = 27; continue; }
                case 25:
                    o14 = ((api.java.util.Iterator) o12).next();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                    o15 = "system://";
                    i14 = api.kotlin.jvm.internal.Intrinsics.b(o14, o15);
                    if (i14 != 0) { block = 24; continue; }
                case 26:
                    i12 = i20;
                    block = 28; continue;
                case 27:
                    i12 = 1;
                case 28:
                    o14 = "Name";
                    o15 = "Value";
                    o14 = new api.java.lang.String[] {(api.java.lang.String) o14, (api.java.lang.String) o15};
                    o15 = api.f7.q.p(o14);
                    o14 = api.V0.DnsProxyCreator$a.$allocate();
                    o13 = api.V0.DnsProxyCreator.log;
                    ((api.V0.DnsProxyCreator$a) o14).$init(o13);
                    o13 = api.V0.DnsProxyCreator$b.$allocate();
                    o0 = o14;
                    o14 = o13;
                    o1 = o15;
                    o15 = o7;
                    o16 = o11;
                    o17 = o10;
                    o18 = o9;
                    i19 = i12;
                    ((api.V0.DnsProxyCreator$b) o14).$init(o15, o16, o17, o18, i19);
                    api.U3.TablePrinterPackager$f.a(o1, o0, o13);
                    o0 = api.com.adguard.dnslibs.proxy.DnsProxySettings.$allocate();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).$init();
                    o1 = api.V0.DnsProxyCreator.a;
                    i13 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getBlockEch();
                    i14 = port;
                    i15 = blockEchListenerPort;
                    o13 = ((api.V0.DnsProxyCreator) o1).g(i14, i15, i13);
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setListeners(o13);
                    o7 = ((api.V0.DnsProxyCreator) o1).i(o7, o10, o8);
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setUpstreams(o7);
                    o7 = ((api.V0.DnsProxyCreator) o1).f(o2, o11, o8);
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setFallbacks(o7);
                    o7 = ((api.V0.DnsProxyCreator) o1).b(o2, i12, o9, o8);
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setDns64(o7);
                    o7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getFilterParams();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setFilterParams(o7);
                    o7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getAdblockRulesBlockingMode();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setAdblockRulesBlockingMode(o7);
                    o7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getHostsRulesBlockingMode();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setHostsRulesBlockingMode(o7);
                    o7 = ((api.V0.DnsProxyCreator) o1).e(o2);
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setFallbackDomains(o7);
                    i7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getDetectSearchDomains();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setDetectSearchDomains(i7);
                    i7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getBlockIPv6();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setBlockIpv6(i7);
                    i7 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).isIPv6Available();
                    if (i7 == 0) { block = 31; continue; }
                case 29:
                    if (i4 == 0) { block = 31; continue; }
                case 30:
                    i13 = 1;
                    block = 32; continue;
                case 31:
                    i13 = i20;
                case 32:
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setIpv6Available(i13);
                    l11 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getBlockedResponseTtlSecs();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setBlockedResponseTtlSecs(l11);
                    o4 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getCustomBlockingIpv4();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setCustomBlockingIpv4(o4);
                    o4 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getCustomBlockingIpv6();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setCustomBlockingIpv6(o4);
                    l11 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getDnsCacheSize();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setDnsCacheSize(l11);
                    o1 = ((api.V0.DnsProxyCreator) o1).h(o3, o10);
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setOutboundProxy(o1);
                    i1 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getBlockEch();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setBlockEch(i1);
                    i1 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getTryHttp3ForDoH();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setEnableHttp3(i1);
                    i1 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getEnableServfailOnUpstreamsFailure();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setEnableServfailOnUpstreamsFailure(i1);
                    i1 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getEnableFallbackForNonFallbackDomains();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setEnableFallbackOnUpstreamsFailure(i1);
                    i1 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getEnableParallelUpstreamQueries();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setEnableParallelUpstreamQueries(i1);
                    l3 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getRequestTimeout();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setUpstreamTimeoutMs(l3);
                    i1 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getEnablePostQuantumCryptography();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setEnablePostQuantumCryptography(i1);
                    i1 = ((api.y.DnsFilteringManager$e) paramsFromDnsFiltering).getBlockH3Alpn();
                    ((api.com.adguard.dnslibs.proxy.DnsProxySettings) o0).setBlockH3Alpn(i1);
                    o1 = api.com.adguard.dnslibs.proxy.DnsProxy.$allocate();
                    o2 = api.V0.DnsProxyEventsListener.$allocate();
                    ((api.V0.DnsProxyEventsListener) o2).$init(o8, o5, o6);
                    o3 = context;
                    ((api.com.adguard.dnslibs.proxy.DnsProxy) o1).$init(o3, o0, o2);
                    return o1;
            }
        }
    }

    /** e(Ly/c$e;)Ljava/util/List; */
    public static Object e(Object self, Object params) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.DnsFilteringManager$e) params).getFallbackDisabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    params = api.f7.q.m();
                    block = 3; continue;
                case 2:
                    params = ((api.y.DnsFilteringManager$e) params).getFallbackDomains();
                case 3:
                    return params;
            }
        }
    }

    /** f(Ly/c$e;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List; */
    public static Object f(Object self, Object params, Object fallbackUpstreams, Object ids) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.y.DnsFilteringManager$e) params).getFallbackDisabled();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    params = api.f7.q.m();
                    return params;
                case 2:
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = self;
                    o1 = fallbackUpstreams;
                    o3 = ids;
                    params = api.V0.DnsProxyCreator.j(o0, o1, o2, o3, i4, o5);
                    return params;
            }
        }
    }

    /** g(IIZ)Ljava/util/List; */
    public static Object g(Object self, int port, int blockEchListenerPort, int blockEch) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA1 = null, oA2 = null;
        int i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.dnslibs.proxy.ListenerSettings.$allocate();
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o0).$init();
                    o1 = api.com.adguard.dnslibs.proxy.ListenerSettings$Protocol.TCP;
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o0).setProtocol(o1);
                    o2 = "127.0.0.1";
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o0).setAddress(o2);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o0).setPort(port);
                    i3 = 1;
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o0).setPersistent(i3);
                    l4 = 86400000L;
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o0).setIdleTimeoutMs(l4);
                    o6 = api.e7.Unit.a;
                    o6 = api.com.adguard.dnslibs.proxy.ListenerSettings.$allocate();
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o6).$init();
                    o7 = api.com.adguard.dnslibs.proxy.ListenerSettings$Protocol.UDP;
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o6).setProtocol(o7);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o6).setAddress(o2);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o6).setPort(port);
                    o8 = api.com.adguard.dnslibs.proxy.ListenerSettings.$allocate();
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o8).$init();
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o8).setProtocol(o1);
                    o9 = "::1";
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o8).setAddress(o9);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o8).setPort(port);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o8).setPersistent(i3);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o8).setIdleTimeoutMs(l4);
                    o10 = api.com.adguard.dnslibs.proxy.ListenerSettings.$allocate();
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o10).$init();
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o10).setProtocol(o7);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o10).setAddress(o9);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) o10).setPort(port);
                    oA1 = api.com.adguard.dnslibs.proxy.ListenerSettings.$allocate();
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) oA1).$init();
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) oA1).setProtocol(o1);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) oA1).setAddress(o2);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) oA1).setPort(blockEchListenerPort);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) oA1).setPersistent(i3);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) oA1).setIdleTimeoutMs(l4);
                    oA2 = api.com.adguard.dnslibs.proxy.ProxySettingsOverrides.$allocate();
                    ((api.com.adguard.dnslibs.proxy.ProxySettingsOverrides) oA2).$init();
                    o1 = api.java.lang.Boolean.FALSE;
                    ((api.com.adguard.dnslibs.proxy.ProxySettingsOverrides) oA2).setBlockEch(o1);
                    ((api.com.adguard.dnslibs.proxy.ListenerSettings) oA1).setSettingsOverrides(oA2);
                    if (blockEch == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    port = 0;
                    oA1 = null;
                case 3:
                    oA1 = new api.com.adguard.dnslibs.proxy.ListenerSettings[] {(api.com.adguard.dnslibs.proxy.ListenerSettings) o0, (api.com.adguard.dnslibs.proxy.ListenerSettings) o6, (api.com.adguard.dnslibs.proxy.ListenerSettings) o8, (api.com.adguard.dnslibs.proxy.ListenerSettings) o10, (api.com.adguard.dnslibs.proxy.ListenerSettings) oA1};
                    oA1 = api.f7.q.r(oA1);
                    return oA1;
            }
        }
    }

    /** h(LI0/c;Ljava/util/List;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings; */
    public static Object h(Object self, Object outboundProxyConfig, Object bootstrap) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (outboundProxyConfig != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.I0.OutboundProxy) outboundProxyConfig).getSettings();
                    i1 = ((api.I0.OutboundProxy$a) o1).getFilterDnsRequests();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o3 = ((api.V0.DnsProxyCreator) self).l(outboundProxyConfig);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o1 = ((api.I0.OutboundProxy) outboundProxyConfig).getSettings();
                    o4 = ((api.I0.OutboundProxy$a) o1).getProxyHost();
                    o1 = ((api.I0.OutboundProxy) outboundProxyConfig).getSettings();
                    i5 = ((api.I0.OutboundProxy$a) o1).getProxyPort();
                    o1 = api.com.adguard.dnslibs.proxy.OutboundProxySettings$AuthInfo.$allocate();
                    o2 = ((api.I0.OutboundProxy) outboundProxyConfig).getSettings();
                    o2 = ((api.I0.OutboundProxy$a) o2).getUsername();
                    o6 = ((api.I0.OutboundProxy) outboundProxyConfig).getSettings();
                    o6 = ((api.I0.OutboundProxy$a) o6).getPassword();
                    ((api.com.adguard.dnslibs.proxy.OutboundProxySettings$AuthInfo) o1).$init(o2, o6);
                    o2 = ((api.I0.OutboundProxy) outboundProxyConfig).getSettings();
                    o2 = ((api.I0.OutboundProxy$a) o2).getUsername();
                    i2 = ((api.java.lang.CharSequence) o2).length();
                    if (i2 <= 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.I0.OutboundProxy) outboundProxyConfig).getSettings();
                    o2 = ((api.I0.OutboundProxy$a) o2).getPassword();
                    i2 = ((api.java.lang.CharSequence) o2).length();
                    if (i2 <= 0) { block = 9; continue; }
                case 8:
                    o7 = o1;
                    block = 10; continue;
                case 9:
                    o7 = o0;
                case 10:
                    outboundProxyConfig = ((api.I0.OutboundProxy) outboundProxyConfig).getSettings();
                    i8 = ((api.I0.OutboundProxy$a) outboundProxyConfig).getTrustAnyCertificate();
                    outboundProxyConfig = api.com.adguard.dnslibs.proxy.OutboundProxySettings.$allocate();
                    o2 = outboundProxyConfig;
                    o6 = bootstrap;
                    ((api.com.adguard.dnslibs.proxy.OutboundProxySettings) o2).$init(o3, o4, i5, o6, o7, i8);
                    return outboundProxyConfig;
            }
        }
    }

    /** i(Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List; */
    public static Object i(Object self, Object upstreams, Object bootstrap, Object ids) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.util.SparseArray) ids).size();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(upstreams, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    upstreams = ((api.java.lang.Iterable) upstreams).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) upstreams).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) upstreams).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.com.adguard.dnslibs.proxy.UpstreamSettings.$allocate();
                    i0 = i0 + 1;
                    i4 = 0;
                    o4 = null;
                    ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o3).$init(o2, bootstrap, o4, i0);
                    o4 = api.V0.DnsProxyCreator.log;
                    i5 = ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o3).getId();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Upstream ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    o7 = " has been added to UpstreamSettings with id ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o4).debug(o5);
                    i4 = ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o3).getId();
                    ((api.android.util.SparseArray) ids).append(i4, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** k(Ljava/util/List;)Ljava/util/List; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.G5.Networker.n;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i2 = api.G5.NetworkerCommonPart.f(o3, o2, i6, i4, o5);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** l(LI0/c;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxy) arg1).getSettings();
                    o0 = ((api.I0.OutboundProxy$a) o0).getProxyMode();
                    o1 = api.com.adguard.corelibs.network.OutboundProxyMode.DIRECT;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    block = 14; continue;
                case 2:
                    o0 = ((api.I0.OutboundProxy) arg1).getSettings();
                    o0 = ((api.I0.OutboundProxy$a) o0).getProxyMode();
                    o1 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTPS_CONNECT;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o2 = api.com.adguard.dnslibs.proxy.OutboundProxySettings$Protocol.HTTPS_CONNECT;
                    block = 14; continue;
                case 4:
                    o0 = ((api.I0.OutboundProxy) arg1).getSettings();
                    o0 = ((api.I0.OutboundProxy$a) o0).getProxyMode();
                    o1 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTP_CONNECT;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o2 = api.com.adguard.dnslibs.proxy.OutboundProxySettings$Protocol.HTTP_CONNECT;
                    block = 14; continue;
                case 6:
                    o0 = ((api.I0.OutboundProxy) arg1).getSettings();
                    o0 = ((api.I0.OutboundProxy$a) o0).getProxyMode();
                    o1 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS4;
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    o2 = api.com.adguard.dnslibs.proxy.OutboundProxySettings$Protocol.SOCKS4;
                    block = 14; continue;
                case 8:
                    o0 = ((api.I0.OutboundProxy) arg1).getSettings();
                    o0 = ((api.I0.OutboundProxy$a) o0).getProxyMode();
                    o1 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    if (o0 != o1) { block = 11; continue; }
                case 9:
                    o0 = ((api.I0.OutboundProxy) arg1).getSettings();
                    i0 = ((api.I0.OutboundProxy$a) o0).getUdpThroughSocks5Enabled();
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o2 = api.com.adguard.dnslibs.proxy.OutboundProxySettings$Protocol.SOCKS5;
                    block = 14; continue;
                case 11:
                    o0 = ((api.I0.OutboundProxy) arg1).getSettings();
                    o0 = ((api.I0.OutboundProxy$a) o0).getProxyMode();
                    if (o0 != o1) { block = 14; continue; }
                case 12:
                    arg1 = ((api.I0.OutboundProxy) arg1).getSettings();
                    iA1 = ((api.I0.OutboundProxy$a) arg1).getUdpThroughSocks5Enabled();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    o2 = api.com.adguard.dnslibs.proxy.OutboundProxySettings$Protocol.SOCKS5_UDP;
                case 14:
                    return o2;
            }
        }
    }

    /** m(LI0/c;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.I0.OutboundProxy) arg1).getSettings();
                    o1 = ((api.I0.OutboundProxy$a) o1).getProxyMode();
                    o2 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    if (o1 == o2) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o1 = ((api.I0.OutboundProxy) arg1).getSettings();
                    i1 = ((api.I0.OutboundProxy$a) o1).getUdpThroughSocks5Enabled();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    arg1 = ((api.I0.OutboundProxy) arg1).getSettings();
                    iA1 = ((api.I0.OutboundProxy$a) arg1).getFilterDnsRequests();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** n(Ljava/util/List;ZZLjava/util/List;)Ljava/util/List; */
    public static Object n(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.G5.Networker.n;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i1 = api.G5.NetworkerCommonPart.l(o2, o1, i5, i3, o4);
                    if (i1 != 0) { block = 4; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    if (arg3 == 0) { block = 11; continue; }
                case 8:
                    if (arg2 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    return arg1;
                case 11:
                    return arg4;
            }
        }
    }
}
