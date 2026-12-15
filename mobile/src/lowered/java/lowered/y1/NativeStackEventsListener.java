package lowered.y1;

/** NativeStackEventsListener.kt (y1.h) */
public final class NativeStackEventsListener {
    /** Ly1/h$a; */
    public static Object l;
    /** LC3/n; */
    public static Object m;
    /** Lt/c; */
    public Object connectionsManager;
    /** Ly1/b; */
    public Object connectionFilter;
    /** Ljava/util/List; */
    public Object networkRules;
    /** LT0/f; */
    public Object permissionsChecker;
    /** LT3/a; */
    public Object bypassQuicPackageExclusions;
    /** LG/n; */
    public Object filteringLogManager;
    /** LH/x; */
    public Object firewallManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** Ljava/util/HashMap; */
    public Object connectionIdsWithStatisticsIds;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object connectionIdsWithStatistics;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object whitelistedByRuleConnectionUIDs;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y1.NativeStackEventsListener$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y1.NativeStackEventsListener$a) o0).$init(o1);
        api.y1.NativeStackEventsListener.l = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.y1.NativeStackEventsListener.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.y1.NativeStackEventsListener.m = o0;
        return;
    }

    /** <init>(Lt/c;Ly1/b;Ljava/util/List;LT0/f;LT3/a;LG/n;LH/x;Lc1/n;)V */
    public static void initialize(Object self, Object connectionsManager, Object connectionFilter, Object networkRules, Object permissionsChecker, Object bypassQuicPackageExclusions, Object filteringLogManager, Object firewallManager, Object statisticsManager) throws Throwable {
        Object o0 = null;
        o0 = "connectionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(connectionsManager, o0);
        o0 = "connectionFilter";
        api.kotlin.jvm.internal.Intrinsics.g(connectionFilter, o0);
        o0 = "networkRules";
        api.kotlin.jvm.internal.Intrinsics.g(networkRules, o0);
        o0 = "permissionsChecker";
        api.kotlin.jvm.internal.Intrinsics.g(permissionsChecker, o0);
        o0 = "bypassQuicPackageExclusions";
        api.kotlin.jvm.internal.Intrinsics.g(bypassQuicPackageExclusions, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringLogManager, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y1.NativeStackEventsListener) self).connectionsManager = connectionsManager;
        ((api.y1.NativeStackEventsListener) self).connectionFilter = connectionFilter;
        ((api.y1.NativeStackEventsListener) self).networkRules = networkRules;
        ((api.y1.NativeStackEventsListener) self).permissionsChecker = permissionsChecker;
        ((api.y1.NativeStackEventsListener) self).bypassQuicPackageExclusions = bypassQuicPackageExclusions;
        ((api.y1.NativeStackEventsListener) self).filteringLogManager = filteringLogManager;
        ((api.y1.NativeStackEventsListener) self).firewallManager = firewallManager;
        ((api.y1.NativeStackEventsListener) self).statisticsManager = statisticsManager;
        connectionsManager = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) connectionsManager).$init();
        ((api.y1.NativeStackEventsListener) self).connectionIdsWithStatisticsIds = connectionsManager;
        connectionsManager = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) connectionsManager).$init();
        ((api.y1.NativeStackEventsListener) self).connectionIdsWithStatistics = connectionsManager;
        connectionsManager = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) connectionsManager).$init();
        ((api.y1.NativeStackEventsListener) self).whitelistedByRuleConnectionUIDs = connectionsManager;
        return;
    }

    /** a(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ly1/i; */
    public static Object a(Object self, long id, Object protocol, Object destAddress, Object destAddressAsString, Object packageName, Object connectionInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, iA2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.NativeStackEventsListener) self).permissionsChecker;
                    i1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    i0 = ((api.T0.PermissionsChecker) o0).d(i1);
                    o1 = "com.adguard.dns";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(packageName, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.y1.NativeStackEventsListener) self).c(destAddress, protocol, i0);
                    if (oA1 != null) { block = 3; continue; }
                case 2:
                    oA1 = api.y1.StrategiesForNativeStack$g.c;
                case 3:
                    return oA1;
                case 4:
                    o1 = ((api.y1.NativeStackEventsListener) self).permissionsChecker;
                    i2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    i1 = ((api.T0.PermissionsChecker) o1).c(i2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    oA1 = api.y1.StrategiesForNativeStack$m.$allocate();
                    ((api.y1.StrategiesForNativeStack$m) oA1).$init(i0);
                    return oA1;
                case 6:
                    o1 = ((api.y1.NativeStackEventsListener) self).firewallManager;
                    i2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    o1 = ((api.H.FirewallManager) o1).Z6(i2);
                    i2 = (o1 instanceof api.H.FirewallStrategies$w ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    oA1 = api.y1.StrategiesForNativeStack$j.$allocate();
                    iA2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    o1 = bridge.Runtime.cast(o1, api.H.FirewallStrategies$w.class);
                    ((api.y1.StrategiesForNativeStack$j) oA1).$init(iA2, o1);
                    return oA1;
                case 8:
                    o1 = ((api.y1.NativeStackEventsListener) self).permissionsChecker;
                    i2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    o3 = api.g.ConnectionInfoExtensions.a(connectionInfo);
                    i1 = ((api.T0.PermissionsChecker) o1).a(i2, o3);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    oA1 = api.y1.StrategiesForNativeStack$a.$allocate();
                    ((api.y1.StrategiesForNativeStack$a) oA1).$init(i0);
                    return oA1;
                case 10:
                    connectionInfo = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getDstAddress();
                    if (connectionInfo != null) { block = 12; continue; }
                case 11:
                    oA1 = api.y1.StrategiesForNativeStack$i.$allocate();
                    ((api.y1.StrategiesForNativeStack$i) oA1).$init(i0);
                    return oA1;
                case 12:
                    o2 = self;
                    l3 = id;
                    o5 = destAddressAsString;
                    o6 = packageName;
                    i7 = i0;
                    oA1 = ((api.y1.NativeStackEventsListener) o2).b(l3, o5, o6, i7);
                    if (oA1 == null) { block = 14; continue; }
                case 13:
                    return oA1;
                case 14:
                    oA1 = ((api.y1.NativeStackEventsListener) self).c(destAddress, protocol, i0);
                    if (oA1 == null) { block = 16; continue; }
                case 15:
                    return oA1;
                case 16:
                    oA1 = api.y1.StrategiesForNativeStack$k.$allocate();
                    ((api.y1.StrategiesForNativeStack$k) oA1).$init(i0);
                    return oA1;
            }
        }
    }

    /** b(JLjava/lang/String;Ljava/lang/String;Z)Ly1/i; */
    public static Object b(Object self, long id, Object destAddress, Object packageName, int throughOutboundProxy) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionFilter;
                    destAddress = ((api.y1.ConnectionFilter) o0).f(destAddress, packageName);
                    if (destAddress != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    iA4 = ((api.com.adguard.filter.NativeFilterRule) destAddress).isBlockingRule();
                    if (iA4 != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.Long.valueOf(id);
                    oA2 = ((api.y1.NativeStackEventsListener) self).whitelistedByRuleConnectionUIDs;
                    ((api.java.util.Map) oA2).put(oA1, destAddress);
                    oA1 = api.y1.StrategiesForNativeStack$h.$allocate();
                    ((api.y1.StrategiesForNativeStack$h) oA1).$init(destAddress, throughOutboundProxy);
                    return oA1;
                case 4:
                    oA1 = api.y1.StrategiesForNativeStack$d.$allocate();
                    ((api.y1.StrategiesForNativeStack$d) oA1).$init(destAddress);
                    return oA1;
            }
        }
    }

    /** c(Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Ly1/i; */
    public static Object c(Object self, Object destAddress, Object protocol, int throughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.NativeStackEventsListener) self).networkRules;
                    destAddress = ((api.y1.NativeStackEventsListener) self).f(o0, destAddress, protocol);
                    iA2 = 0;
                    protocol = null;
                    if (destAddress == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.T0.NetworkRule) destAddress).b();
                    block = 3; continue;
                case 2:
                    o0 = protocol;
                case 3:
                    o1 = api.T0.NetworkRule$a.Redirect;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    protocol = api.y1.StrategiesForNativeStack$f.$allocate();
                    destAddress = ((api.T0.NetworkRule) destAddress).f();
                    throughOutboundProxy = throughOutboundProxy ^ 1;
                    destAddress = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.redirect(destAddress, throughOutboundProxy);
                    oA3 = "redirect(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(destAddress, oA3);
                    ((api.y1.StrategiesForNativeStack$f) protocol).$init(destAddress);
                case 5:
                    return protocol;
            }
        }
    }

    /** d(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ly1/i; */
    public static Object d(Object self, long id, Object protocol, Object destAddress, Object destAddressAsString, Object packageName, Object connectionInfo) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionsManager;
                    i1 = 1;
                    i0 = ((api.t.ConnectionsManager) o0).n(i1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.y1.StrategiesForNativeStack$l.c;
                    return oA1;
                case 2:
                    oA1 = ((api.y1.NativeStackEventsListener) self).a(id, protocol, destAddress, destAddressAsString, packageName, connectionInfo);
                    return oA1;
            }
        }
    }

    /** e(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ly1/i; */
    public static Object e(Object self, long id, Object protocol, Object destAddress, Object destAddressAsString, Object packageName, Object connectionInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionsManager;
                    i1 = 1;
                    i0 = ((api.t.ConnectionsManager) o0).n(i1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.y1.StrategiesForNativeStack$l.c;
                    return oA1;
                case 2:
                    o0 = api.com.adguard.corelibs.network.Protocol.UDP;
                    if (protocol != o0) { block = 5; continue; }
                case 3:
                    i0 = ((api.java.net.InetSocketAddress) destAddress).getPort();
                    i2 = 443;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o0 = ((api.y1.NativeStackEventsListener) self).permissionsChecker;
                    i2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    i0 = ((api.T0.PermissionsChecker) o0).d(i2);
                    o2 = api.com.adguard.corelibs.network.Protocol.GQUIC;
                    if (protocol == o2) { block = 18; continue; }
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o1 = api.com.adguard.corelibs.network.Protocol.IQUIC;
                    if (protocol != o1) { block = 31; continue; }
                case 10:
                    o1 = ((api.y1.NativeStackEventsListener) self).bypassQuicPackageExclusions;
                    o1 = ((api.T3.ExcludedApps) o1).getAppsMap();
                    i1 = ((api.java.util.Map) o1).containsKey(packageName);
                    if (i1 == 0) { block = 31; continue; }
                case 11:
                    oA1 = ((api.y1.NativeStackEventsListener) self).firewallManager;
                    iA2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    oA1 = ((api.H.FirewallManager) oA1).Z6(iA2);
                    iA2 = (oA1 instanceof api.H.FirewallStrategies$w ? 1 : 0);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    oA2 = api.y1.StrategiesForNativeStack$j.$allocate();
                    iA3 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    oA1 = bridge.Runtime.cast(oA1, api.H.FirewallStrategies$w.class);
                    ((api.y1.StrategiesForNativeStack$j) oA2).$init(iA3, oA1);
                    return oA2;
                case 13:
                    iA2 = (oA1 instanceof api.H.FirewallStrategies$v ? 1 : 0);
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    if (oA1 != null) { block = 17; continue; }
                case 16:
                    oA1 = api.y1.StrategiesForNativeStack$e.$allocate();
                    ((api.y1.StrategiesForNativeStack$e) oA1).$init(packageName, i0);
                    return oA1;
                case 17:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 18:
                    o3 = ((api.y1.NativeStackEventsListener) self).firewallManager;
                    i4 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    o3 = ((api.H.FirewallManager) o3).Z6(i4);
                    i4 = (o3 instanceof api.H.FirewallStrategies$w ? 1 : 0);
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    oA1 = api.y1.StrategiesForNativeStack$j.$allocate();
                    iA2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    o3 = bridge.Runtime.cast(o3, api.H.FirewallStrategies$w.class);
                    ((api.y1.StrategiesForNativeStack$j) oA1).$init(iA2, o3);
                    return oA1;
                case 20:
                    i4 = (o3 instanceof api.H.FirewallStrategies$v ? 1 : 0);
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    oA1 = api.y1.StrategiesForNativeStack$e.$allocate();
                    ((api.y1.StrategiesForNativeStack$e) oA1).$init(packageName, i0);
                    return oA1;
                case 22:
                    if (o3 != null) { block = 31; continue; }
                case 23:
                    o3 = ((api.y1.NativeStackEventsListener) self).firewallManager;
                    i4 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    i3 = ((api.H.FirewallManager) o3).m7(i4);
                    if (i3 == 0) { block = 25; continue; }
                case 24:
                    oA1 = api.y1.StrategiesForNativeStack$e.$allocate();
                    ((api.y1.StrategiesForNativeStack$e) oA1).$init(packageName, i0);
                    return oA1;
                case 25:
                    o3 = ((api.y1.NativeStackEventsListener) self).bypassQuicPackageExclusions;
                    o3 = ((api.T3.ExcludedApps) o3).getAppsMap();
                    i3 = ((api.java.util.Map) o3).containsKey(packageName);
                    if (i3 == 0) { block = 27; continue; }
                case 26:
                    oA1 = api.y1.StrategiesForNativeStack$e.$allocate();
                    ((api.y1.StrategiesForNativeStack$e) oA1).$init(packageName, i0);
                    return oA1;
                case 27:
                    if (protocol != o2) { block = 29; continue; }
                case 28:
                    oA1 = api.y1.StrategiesForNativeStack$b.c;
                    return oA1;
                case 29:
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    oA1 = api.y1.StrategiesForNativeStack$c.c;
                    return oA1;
                case 31:
                    oA1 = ((api.y1.NativeStackEventsListener) self).a(id, protocol, destAddress, destAddressAsString, packageName, connectionInfo);
                    return oA1;
            }
        }
    }

    /** f(Ljava/util/List;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)LT0/b; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.net.InetSocketAddress) arg2).getAddress();
                    o0 = ((api.java.net.InetAddress) o0).getHostAddress();
                    iA2 = ((api.java.net.InetSocketAddress) arg2).getPort();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.T0.NetworkRule.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i2 = ((api.T0.NetworkRule) o2).a(o0, iA2, arg3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.T0.NetworkRule.class);
                    return o1;
            }
        }
    }

    /** g(Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getRemoteAddress();
                    i0 = ((api.java.net.InetSocketAddress) o0).getPort();
                    i1 = 53;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.corelibs.proxy.ConnectionInfo.$allocate();
                    o1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getLocalAddress();
                    arg1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getRemoteAddress();
                    i2 = 0;
                    o2 = null;
                    o3 = "com.adguard.dns";
                    ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).$init(o1, arg1, i2, o3);
                    return o0;
                case 2:
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionsManager;
                    o1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getLocalAddress();
                    o2 = "getLocalAddress(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getRemoteAddress();
                    o3 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getProtocol();
                    o4 = "getProtocol(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o0 = ((api.t.ConnectionsManager) o0).f(o1, o2, o3);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.y1.NativeStackEventsListener.m;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Can\'t detect connection info [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = "], using System instead";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).n(o1);
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionsManager;
                    o1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getLocalAddress();
                    o2 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getRemoteAddress();
                    o0 = ((api.t.ConnectionsManager) o0).b(o1, o2);
                case 4:
                    o1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getProtocol();
                    o2 = api.com.adguard.corelibs.network.Protocol.UDP;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.corelibs.proxy.ConnectionInfo.$allocate();
                    o2 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getLocalAddress();
                    arg1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getRemoteAddress();
                    i3 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getUid();
                    o0 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getAppName();
                    ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).$init(o2, arg1, i3, o0);
                    o0 = o1;
                case 6:
                    return o0;
            }
        }
    }

    /** h(JLcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;Ly1/i;)V */
    public static void h(Object self, long id, Object protocol, Object destAddress, Object connectionInfo, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        long l2 = 0L;
        o0 = api.y1.NativeStackEventsListener.m;
        o8 = api.y1.NativeStackEventsListener$c.$allocate();
        o1 = o8;
        l2 = id;
        o4 = protocol;
        o5 = strategy;
        o6 = destAddress;
        o7 = connectionInfo;
        ((api.y1.NativeStackEventsListener$c) o1).$init(l2, o4, o5, o6, o7);
        ((api.C3.Logger) o0).d(o8);
        return;
    }

    /** i(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Ly1/i;)V */
    public static void i(Object self, Object connectionInfo, Object protocol, Object strategy) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (strategy instanceof api.y1.StrategiesForNativeStack$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.y1.NativeStackEventsListener) self).filteringLogManager;
                    strategy = bridge.Runtime.cast(strategy, api.y1.StrategiesForNativeStack$j.class);
                    strategy = ((api.y1.StrategiesForNativeStack$j) strategy).getFirewallBlockingStrategy();
                    ((api.G.FilteringLogManager) o0).dc(connectionInfo, protocol, strategy);
                    block = 8; continue;
                case 2:
                    i0 = (strategy instanceof api.y1.StrategiesForNativeStack$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.y1.NativeStackEventsListener) self).filteringLogManager;
                    strategy = bridge.Runtime.cast(strategy, api.y1.StrategiesForNativeStack$d.class);
                    strategy = ((api.y1.StrategiesForNativeStack$d) strategy).getFilterRule();
                    ((api.G.FilteringLogManager) o0).ec(connectionInfo, strategy, protocol);
                    block = 8; continue;
                case 4:
                    i0 = (strategy instanceof api.y1.StrategiesForNativeStack$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    strategy = ((api.y1.NativeStackEventsListener) self).filteringLogManager;
                    ((api.G.FilteringLogManager) strategy).Yb(connectionInfo, protocol);
                    block = 8; continue;
                case 6:
                    iA3 = (strategy instanceof api.y1.StrategiesForNativeStack$c ? 1 : 0);
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    strategy = ((api.y1.NativeStackEventsListener) self).filteringLogManager;
                    ((api.G.FilteringLogManager) strategy).Yb(connectionInfo, protocol);
                case 8:
                    return;
            }
        }
    }

    /** j(JLcom/adguard/corelibs/network/Protocol;)V */
    public static void j(Object self, long id, Object protocol) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0;
        long l1 = 0L, l5 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = id;
                    o3 = ((api.y1.NativeStackEventsListener) o0).connectionsManager;
                    i3 = ((api.t.ConnectionsManager) o3).o(l1);
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.y1.NativeStackEventsListener) o0).connectionsManager;
                    o3 = ((api.t.ConnectionsManager) o3).l(l1);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o4 = ((api.y1.NativeStackEventsListener) o0).connectionIdsWithStatistics;
                    o5 = api.java.lang.Long.valueOf(id);
                    o4 = ((api.java.util.concurrent.ConcurrentHashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.y1.NativeStackEventsListener$b.class);
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    o4 = api.y1.NativeStackEventsListener$b.$allocate();
                    l5 = 0L;
                    ((api.y1.NativeStackEventsListener$b) o4).$init(l5, l5);
                case 6:
                    l12 = ((api.y1.NativeStackEventsListener$b) o4).a();
                    l14 = ((api.y1.NativeStackEventsListener$b) o4).b();
                    o4 = ((api.y1.NativeStackEventsListener) o0).whitelistedByRuleConnectionUIDs;
                    o1 = api.java.lang.Long.valueOf(id);
                    o1 = ((api.java.util.concurrent.ConcurrentHashMap) o4).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.filter.NativeFilterRule.class);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o4 = ((api.y1.NativeStackEventsListener) o0).filteringLogManager;
                    o5 = o3;
                    o6 = protocol;
                    o7 = o1;
                    l8 = l12;
                    l10 = l14;
                    ((api.G.FilteringLogManager) o4).gc(o5, o6, o7, l8, l10);
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    o4 = ((api.y1.NativeStackEventsListener) o0).filteringLogManager;
                    o5 = o3;
                    o6 = protocol;
                    l7 = l12;
                    l9 = l14;
                    ((api.G.FilteringLogManager) o4).fc(o5, o6, l7, l9);
                case 11:
                    return;
            }
        }
    }

    /** k(J)V */
    public static void k(Object self, long id) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionsManager;
                    ((api.t.ConnectionsManager) o0).r(id);
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionsManager;
                    i1 = 1;
                    ((api.t.ConnectionsManager) o0).e(i1);
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionIdsWithStatistics;
                    o1 = api.java.lang.Long.valueOf(id);
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).remove(o1);
                    o0 = ((api.y1.NativeStackEventsListener) self).whitelistedByRuleConnectionUIDs;
                    o1 = api.java.lang.Long.valueOf(id);
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).remove(o1);
                    o0 = ((api.y1.NativeStackEventsListener) self).connectionIdsWithStatisticsIds;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.y1.NativeStackEventsListener) self).connectionIdsWithStatisticsIds;
                        oA1 = api.java.lang.Long.valueOf(id);
                        oA1 = ((api.java.util.HashMap) o1).remove(oA1);
                        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Long.class);
                        if (oA1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        oA2 = ((api.y1.NativeStackEventsListener) self).statisticsManager;
                        api.kotlin.jvm.internal.Intrinsics.d(oA1);
                        l1 = ((api.java.lang.Long) oA1).longValue();
                        ((api.c1.n) oA2).L(l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** l(JJJ)V */
    public static void l(Object self, long id, long bytesSent, long bytesReceived) throws Throwable {
        Object o2 = null, oA1 = null, oA3 = null, oA4 = null, oA5 = null;
        int iA3 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, lA4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    l0 = 0L;
                case 1:
                    try {
                        l5 = api.java.lang.Math.max(l0, bytesSent);
                        l7 = api.java.lang.Math.max(l0, bytesReceived);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    iA3 = Long.compare(l5, l0);
                    if (iA3 != 0) { block = 5; continue; }
                case 3:
                    iA3 = Long.compare(l7, l0);
                    if (iA3 != 0) { block = 5; continue; }
                case 4:
                    bridge.Runtime.unlock(self);
                    return;
                case 5:
                    try {
                        oA3 = ((api.y1.NativeStackEventsListener) self).connectionIdsWithStatistics;
                        oA4 = api.java.lang.Long.valueOf(id);
                        oA5 = api.y1.NativeStackEventsListener$b.$allocate();
                        ((api.y1.NativeStackEventsListener$b) oA5).$init(l0, l0);
                        oA3 = ((api.java.util.concurrent.ConcurrentHashMap) oA3).putIfAbsent(oA4, oA5);
                        oA3 = bridge.Runtime.cast(oA3, api.y1.NativeStackEventsListener$b.class);
                        if (oA3 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        lA4 = ((api.y1.NativeStackEventsListener$b) oA3).d();
                        lA4 = lA4 + l5;
                        ((api.y1.NativeStackEventsListener$b) oA3).f(lA4);
                        lA4 = ((api.y1.NativeStackEventsListener$b) oA3).c();
                        lA4 = lA4 + l7;
                        ((api.y1.NativeStackEventsListener$b) oA3).e(lA4);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        oA1 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        oA3 = ((api.y1.NativeStackEventsListener) self).connectionsManager;
                        iA3 = ((api.t.ConnectionsManager) oA3).p(id);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    if (iA3 == 0) { block = 11; continue; }
                case 10:
                    bridge.Runtime.unlock(self);
                    return;
                case 11:
                    try {
                        oA3 = ((api.y1.NativeStackEventsListener) self).connectionIdsWithStatisticsIds;
                        bridge.Runtime.lock(oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        oA4 = ((api.y1.NativeStackEventsListener) self).connectionIdsWithStatisticsIds;
                        oA1 = api.java.lang.Long.valueOf(id);
                        oA1 = ((api.java.util.HashMap) oA4).get(oA1);
                        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Long.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 13:
                    if (oA1 != null) { block = 16; continue; }
                case 14:
                    try {
                        bridge.Runtime.unlock(oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    bridge.Runtime.unlock(self);
                    return;
                case 16:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(oA1);
                        l3 = ((api.java.lang.Number) oA1).longValue();
                        o2 = ((api.y1.NativeStackEventsListener) self).statisticsManager;
                        ((api.c1.n) o2).e0(l3, l5, l7);
                        oA1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 17:
                    try {
                        bridge.Runtime.unlock(oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(self);
                    return;
                case 19:
                    oA1 = caughtError;
                case 20:
                    try {
                        bridge.Runtime.unlock(oA3);
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** m(JLjava/lang/String;Ljava/lang/String;Ly1/i;)V */
    public static void m(Object self, long id, Object packageName, Object destAddress, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o18 = null;
        int i0 = 0, i3 = 0, i17 = 0, i18 = 0;
        long l4 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = strategy;
                    o2 = ((api.y1.NativeStackEventsListener) o1).connectionIdsWithStatisticsIds;
                    bridge.Runtime.lock(o2);
                case 1:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$d ? 1 : 0);
                        if (i3 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.lang.Long.valueOf(id);
                        o3 = ((api.y1.NativeStackEventsListener) o1).connectionIdsWithStatisticsIds;
                        o4 = ((api.y1.NativeStackEventsListener) o1).statisticsManager;
                        i17 = 112;
                        i18 = 0;
                        o18 = null;
                        l7 = 1L;
                        l9 = 0L;
                        l11 = 0L;
                        l13 = 0L;
                        l15 = 0L;
                        o5 = packageName;
                        o6 = destAddress;
                        l4 = api.c1.n.b0(o4, o5, o6, l7, l9, l11, l13, l15, i17, o18);
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.Map) o3).put(o0, o4);
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$g ? 1 : 0);
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$e ? 1 : 0);
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$m ? 1 : 0);
                        if (i3 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$a ? 1 : 0);
                        if (i3 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$i ? 1 : 0);
                        if (i3 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$h ? 1 : 0);
                        if (i3 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$k ? 1 : 0);
                        if (i3 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        o0 = api.java.lang.Long.valueOf(id);
                        o3 = ((api.y1.NativeStackEventsListener) o1).connectionIdsWithStatisticsIds;
                        o4 = ((api.y1.NativeStackEventsListener) o1).statisticsManager;
                        o5 = packageName;
                        o6 = destAddress;
                        l4 = ((api.c1.n) o4).Z(o5, o6);
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.Map) o3).put(o0, o4);
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$b ? 1 : 0);
                        if (i3 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$c ? 1 : 0);
                        if (i3 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    try {
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$j ? 1 : 0);
                        if (i3 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 23:
                    try {
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 24:
                    try {
                        i3 = (o0 instanceof api.y1.StrategiesForNativeStack$l ? 1 : 0);
                        if (i3 != 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 25:
                    try {
                        i0 = (o0 instanceof api.y1.StrategiesForNativeStack$f ? 1 : 0);
                        if (i0 == 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 26:
                    try {
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 27:
                    try {
                        o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                        ((api.e7.NoWhenBranchMatchedException) o0).$init();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 28:
                    try {
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 29:
                    bridge.Runtime.unlock(o2);
                    return;
                case 30:
                    bridge.Runtime.unlock(o2);
                    throw (Throwable) o0;
            }
        }
    }

    /** onTcpClosed(J)V */
    public static void onTcpClosed(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\'TCP connect closed\': id=";
                    o1 = api.y1.NativeStackEventsListener.m;
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o1).debug(o2);
                        o2 = api.com.adguard.corelibs.network.Protocol.TCP;
                        ((api.y1.NativeStackEventsListener) self).j(arg1, o2);
                        ((api.y1.NativeStackEventsListener) self).k(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = caughtError;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    oA1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o3).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).error(oA1, o2);
                case 4:
                    return;
            }
        }
    }

    /** onTcpConnectRequest(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult; */
    public static Object onTcpConnectRequest(Object self, long arg1, Object info) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        long l2 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    l10 = arg1;
                    o0 = info;
                    o1 = "getRemoteAddress(...)";
                    o2 = "info";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    o12 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.BYPASS;
                    o13 = api.y1.NativeStackEventsListener.m;
                case 1:
                    try {
                        o14 = api.com.adguard.corelibs.network.Protocol.TCP;
                        o15 = ((api.y1.NativeStackEventsListener) o9).g(o0);
                        o16 = api.g.ConnectionInfoExtensions.a(o15);
                        o2 = api.G5.Networker.n;
                        o3 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) info).getRemoteAddress();
                        api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                        o17 = ((api.G5.Networker) o2).z(o3);
                        o5 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) info).getRemoteAddress();
                        api.kotlin.jvm.internal.Intrinsics.f(o5, o1);
                        o1 = self;
                        l2 = arg1;
                        o4 = o14;
                        o6 = o17;
                        o7 = o16;
                        o8 = o15;
                        o0 = ((api.y1.NativeStackEventsListener) o1).d(l2, o4, o5, o6, o7, o8);
                        o1 = ((api.y1.NativeStackEventsListener) o9).connectionsManager;
                        o2 = ((api.y1.StrategiesForNativeStack) o0).b();
                        ((api.t.ConnectionsManager) o1).t(l10, o15, o2);
                        o1 = self;
                        l2 = arg1;
                        o4 = o14;
                        o5 = o17;
                        o6 = o15;
                        o7 = o0;
                        ((api.y1.NativeStackEventsListener) o1).h(l2, o4, o5, o6, o7);
                        o1 = self;
                        l2 = arg1;
                        o4 = o16;
                        o5 = o17;
                        o6 = o0;
                        ((api.y1.NativeStackEventsListener) o1).m(l2, o4, o5, o6);
                        ((api.y1.NativeStackEventsListener) o9).i(o15, o14, o0);
                        o0 = ((api.y1.StrategiesForNativeStack) o0).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = api.com.adguard.corelibs.network.Protocol.TCP;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "\'Connect request\': id=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(l10);
                    o3 = " protocol=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o13).error(o1, o0);
                    api.kotlin.jvm.internal.Intrinsics.d(o12);
                    return o12;
            }
        }
    }

    /** onTcpStatistics(JJJ)V */
    public static void onTcpStatistics(Object self, long arg1, long bytesSent, long bytesReceived) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA3 = null, oA4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\'TCP statistics\': id=";
                    o1 = api.y1.NativeStackEventsListener.m;
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o3 = " sent=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(bytesSent);
                        o3 = " received=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(bytesReceived);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o1).debug(o2);
                        ((api.y1.NativeStackEventsListener) self).l(arg1, bytesSent, bytesReceived);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA3 = caughtError;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    oA1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) oA4).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.C3.Logger) o1).error(oA1, oA3);
                case 4:
                    return;
            }
        }
    }

    /** onUdpClosed(J)V */
    public static void onUdpClosed(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\'UDP connect closed\': id=";
                    o1 = api.y1.NativeStackEventsListener.m;
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o1).debug(o2);
                        o2 = api.com.adguard.corelibs.network.Protocol.UDP;
                        ((api.y1.NativeStackEventsListener) self).j(arg1, o2);
                        ((api.y1.NativeStackEventsListener) self).k(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = caughtError;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    oA1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o3).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).error(oA1, o2);
                case 4:
                    return;
            }
        }
    }

    /** onUdpConnectRequest(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult; */
    public static Object onUdpConnectRequest(Object self, long arg1, Object info) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        long l2 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    l10 = arg1;
                    o12 = info;
                    o0 = "getRemoteAddress(...)";
                    o1 = "info";
                    api.kotlin.jvm.internal.Intrinsics.g(o12, o1);
                    o13 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.BYPASS;
                    o14 = api.y1.NativeStackEventsListener.m;
                case 1:
                    try {
                        o15 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) info).getProtocol();
                        o8 = ((api.y1.NativeStackEventsListener) o9).g(o12);
                        o16 = api.g.ConnectionInfoExtensions.a(o8);
                        o1 = api.G5.Networker.n;
                        o2 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) info).getRemoteAddress();
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                        o17 = ((api.G5.Networker) o1).z(o2);
                        api.kotlin.jvm.internal.Intrinsics.d(o15);
                        o5 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) info).getRemoteAddress();
                        api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                        o1 = self;
                        l2 = arg1;
                        o4 = o15;
                        o6 = o17;
                        o7 = o16;
                        o0 = o8;
                        o8 = ((api.y1.NativeStackEventsListener) o1).e(l2, o4, o5, o6, o7, o8);
                        o1 = ((api.y1.NativeStackEventsListener) o9).connectionsManager;
                        o2 = ((api.y1.StrategiesForNativeStack) o8).b();
                        ((api.t.ConnectionsManager) o1).t(l10, o0, o2);
                        o1 = self;
                        l2 = arg1;
                        o4 = o15;
                        o5 = o17;
                        o6 = o0;
                        o7 = o8;
                        ((api.y1.NativeStackEventsListener) o1).h(l2, o4, o5, o6, o7);
                        o1 = self;
                        l2 = arg1;
                        o4 = o16;
                        o5 = o17;
                        o6 = o8;
                        ((api.y1.NativeStackEventsListener) o1).m(l2, o4, o5, o6);
                        ((api.y1.NativeStackEventsListener) o9).i(o0, o15, o8);
                        o0 = ((api.y1.StrategiesForNativeStack) o8).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) info).getProtocol();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "\'Connect request\': id=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(l10);
                    o3 = " protocol=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o14).error(o1, o0);
                    api.kotlin.jvm.internal.Intrinsics.d(o13);
                    return o13;
            }
        }
    }

    /** onUdpStatistics(JJJ)V */
    public static void onUdpStatistics(Object self, long arg1, long bytesSent, long bytesReceived) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA3 = null, oA4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\'UDP statistics\': id=";
                    o1 = api.y1.NativeStackEventsListener.m;
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o3 = " sent=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(bytesSent);
                        o3 = " received=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(bytesReceived);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o1).debug(o2);
                        ((api.y1.NativeStackEventsListener) self).l(arg1, bytesSent, bytesReceived);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA3 = caughtError;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    oA1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) oA4).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.C3.Logger) o1).error(oA1, oA3);
                case 4:
                    return;
            }
        }
    }
}
