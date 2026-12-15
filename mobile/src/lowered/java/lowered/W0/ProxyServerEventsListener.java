package lowered.W0;

/** ProxyServerEventsListener.kt (W0.a) */
public final class ProxyServerEventsListener {
    /** LW0/a$a; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object routingMode;
    /** Lt/c; */
    public Object connectionsManager;
    /** Lo0/a; */
    public Object processInfoProvider;
    /** Lr/a; */
    public Object browsersManager;
    /** LJ/l; */
    public Object httpsFilteringState;
    /** LT0/f; */
    public Object permissionsChecker;
    /** LG/n; */
    public Object filteringLogManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** LH/x; */
    public Object firewallManager;
    /** Lp/a; */
    public Object batteryManager;
    /** LT0/g; */
    public Object protectionManager;
    /** Ly1/c; */
    public Object connectionIdFinderHolder;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object sessions;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object beforeRequestEvents;
    /** Ljava/util/HashMap; */
    public Object syntheticIdsWithStatisticsIds;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.W0.ProxyServerEventsListener$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.W0.ProxyServerEventsListener$a) o0).$init(o1);
        api.W0.ProxyServerEventsListener.p = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.W0.ProxyServerEventsListener.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.W0.ProxyServerEventsListener.q = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/storage/RoutingMode;Lt/c;Lo0/a;Lr/a;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Lp/a;LT0/g;Ly1/c;)V */
    public static void initialize(Object self, Object routingMode, Object connectionsManager, Object processInfoProvider, Object browsersManager, Object httpsFilteringState, Object permissionsChecker, Object filteringLogManager, Object statisticsManager, Object firewallManager, Object batteryManager, Object protectionManager, Object connectionIdFinderHolder) throws Throwable {
        Object o0 = null;
        o0 = "routingMode";
        api.kotlin.jvm.internal.Intrinsics.g(routingMode, o0);
        o0 = "connectionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(connectionsManager, o0);
        o0 = "processInfoProvider";
        api.kotlin.jvm.internal.Intrinsics.g(processInfoProvider, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.Intrinsics.g(browsersManager, o0);
        o0 = "permissionsChecker";
        api.kotlin.jvm.internal.Intrinsics.g(permissionsChecker, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringLogManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "batteryManager";
        api.kotlin.jvm.internal.Intrinsics.g(batteryManager, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionManager, o0);
        o0 = "connectionIdFinderHolder";
        api.kotlin.jvm.internal.Intrinsics.g(connectionIdFinderHolder, o0);
        ((api.java.lang.Object) self).$init();
        ((api.W0.ProxyServerEventsListener) self).routingMode = routingMode;
        ((api.W0.ProxyServerEventsListener) self).connectionsManager = connectionsManager;
        ((api.W0.ProxyServerEventsListener) self).processInfoProvider = processInfoProvider;
        ((api.W0.ProxyServerEventsListener) self).browsersManager = browsersManager;
        ((api.W0.ProxyServerEventsListener) self).httpsFilteringState = httpsFilteringState;
        ((api.W0.ProxyServerEventsListener) self).permissionsChecker = permissionsChecker;
        ((api.W0.ProxyServerEventsListener) self).filteringLogManager = filteringLogManager;
        ((api.W0.ProxyServerEventsListener) self).statisticsManager = statisticsManager;
        ((api.W0.ProxyServerEventsListener) self).firewallManager = firewallManager;
        ((api.W0.ProxyServerEventsListener) self).batteryManager = batteryManager;
        ((api.W0.ProxyServerEventsListener) self).protectionManager = protectionManager;
        ((api.W0.ProxyServerEventsListener) self).connectionIdFinderHolder = connectionIdFinderHolder;
        routingMode = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) routingMode).$init();
        ((api.W0.ProxyServerEventsListener) self).sessions = routingMode;
        routingMode = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) routingMode).$init();
        ((api.W0.ProxyServerEventsListener) self).beforeRequestEvents = routingMode;
        routingMode = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) routingMode).$init();
        ((api.W0.ProxyServerEventsListener) self).syntheticIdsWithStatisticsIds = routingMode;
        return;
    }

    /** a(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)J */
    public static long a(Object self, Object appliedRules) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) appliedRules).url;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isWhitelist;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    l0 = 1L;
                    block = 4; continue;
                case 3:
                    l0 = 0L;
                case 4:
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) appliedRules).csp;
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    i2 = java.lang.reflect.Array.getLength(o2);
                    block = 7; continue;
                case 6:
                    i2 = i3;
                case 7:
                    l4 = (long) i2;
                    l0 = l0 + l4;
                    appliedRules = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) appliedRules).replace;
                    if (appliedRules == null) { block = 9; continue; }
                case 8:
                    i3 = java.lang.reflect.Array.getLength(appliedRules);
                case 9:
                    l2 = (long) i3;
                    l0 = l0 + l2;
                    return l0;
            }
        }
    }

    /** b(Lcom/adguard/corelibs/proxy/ConnectionInfo;Ljava/net/InetSocketAddress;)LW0/g; */
    public static Object b(Object self, Object connectionInfo, Object destination) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (destination != null) { block = 3; continue; }
                case 1:
                    destination = ((api.W0.ProxyServerEventsListener) self).routingMode;
                    o0 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (destination == o0) { block = 3; continue; }
                case 2:
                    connectionInfo = api.W0.StrategiesForProxyServer$b.d;
                    return connectionInfo;
                case 3:
                    destination = ((api.W0.ProxyServerEventsListener) self).firewallManager;
                    i0 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    destination = ((api.H.FirewallManager) destination).Z6(i0);
                    i0 = (destination instanceof api.H.FirewallStrategies$w ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.W0.StrategiesForProxyServer$c.$allocate();
                    iA1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    destination = bridge.Runtime.cast(destination, api.H.FirewallStrategies$w.class);
                    ((api.W0.StrategiesForProxyServer$c) o0).$init(iA1, destination);
                    return o0;
                case 5:
                    destination = ((api.W0.ProxyServerEventsListener) self).permissionsChecker;
                    i0 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    iA2 = ((api.T0.PermissionsChecker) destination).d(i0);
                    o0 = ((api.W0.ProxyServerEventsListener) self).permissionsChecker;
                    i1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    i0 = ((api.T0.PermissionsChecker) o0).c(i1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    connectionInfo = api.W0.StrategiesForProxyServer$g.$allocate();
                    ((api.W0.StrategiesForProxyServer$g) connectionInfo).$init(iA2);
                    return connectionInfo;
                case 7:
                    o0 = ((api.W0.ProxyServerEventsListener) self).permissionsChecker;
                    i1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    o2 = api.g.ConnectionInfoExtensions.a(connectionInfo);
                    i0 = ((api.T0.PermissionsChecker) o0).a(i1, o2);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    connectionInfo = api.W0.StrategiesForProxyServer$a.$allocate();
                    ((api.W0.StrategiesForProxyServer$a) connectionInfo).$init(iA2);
                    return connectionInfo;
                case 9:
                    iA1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) connectionInfo).getUid();
                    iA1 = ((api.W0.ProxyServerEventsListener) self).i(iA1);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    connectionInfo = api.W0.StrategiesForProxyServer$d.$allocate();
                    ((api.W0.StrategiesForProxyServer$d) connectionInfo).$init(iA2);
                    return connectionInfo;
                case 11:
                    connectionInfo = ((api.W0.ProxyServerEventsListener) self).connectionsManager;
                    i0 = 2;
                    iA1 = ((api.t.ConnectionsManager) connectionInfo).n(i0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    connectionInfo = api.W0.StrategiesForProxyServer$f.d;
                    return connectionInfo;
                case 13:
                    connectionInfo = api.W0.StrategiesForProxyServer$e.$allocate();
                    ((api.W0.StrategiesForProxyServer$e) connectionInfo).$init(iA2);
                    return connectionInfo;
            }
        }
    }

    /** c(JLjava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, long sessionId, Object serverAddress) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(sessionId);
        oA1 = "_";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        ((api.java.lang.StringBuilder) o0).append(serverAddress);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA1;
    }

    /** d(J)Ljava/util/Map; */
    public static Object d(Object self, long sessionId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.ProxyServerEventsListener) self).syntheticIdsWithStatisticsIds;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(sessionId);
                    o5 = "_";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i3 = api.N8.o.K(o3, o4, i7, i5, o6);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** e(JLjava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object e(Object self, long id, Object clientAddress, Object protocol) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.ProxyServerEventsListener) self).routingMode;
                    o1 = api.W0.ProxyServerEventsListener$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 6; continue; }
                case 1:
                    iA1 = 2;
                    if (i0 == iA1) { block = 5; continue; }
                case 2:
                    iA1 = 3;
                    if (i0 != iA1) { block = 4; continue; }
                case 3:
                    oA1 = ((api.W0.ProxyServerEventsListener) self).connectionsManager;
                    oA1 = ((api.t.ConnectionsManager) oA1).g(clientAddress, o1, protocol, i2);
                    block = 7; continue;
                case 4:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 5:
                    o2 = ((api.W0.ProxyServerEventsListener) self).connectionsManager;
                    i7 = 8;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = clientAddress;
                    o5 = protocol;
                    oA1 = api.t.ConnectionsManager.h(o2, o3, o4, o5, i6, i7, o8);
                    block = 7; continue;
                case 6:
                    protocol = ((api.W0.ProxyServerEventsListener) self).connectionsManager;
                    oA1 = ((api.t.ConnectionsManager) protocol).l(id);
                case 7:
                    if (oA1 != null) { block = 9; continue; }
                case 8:
                    oA1 = ((api.W0.ProxyServerEventsListener) self).connectionsManager;
                    oA1 = ((api.t.ConnectionsManager) oA1).b(clientAddress, o1);
                case 9:
                    return oA1;
            }
        }
    }

    /** f(Lcom/adguard/corelibs/proxy/CertificateEvent;Lcom/adguard/corelibs/proxy/CertificateEvent$Action;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action; */
    public static Object f(Object self, Object event, Object defaultAction) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.ProxyServerEventsListener) self).sessions;
                    l1 = ((api.com.adguard.corelibs.proxy.CertificateEvent) event).sessionId;
                    o1 = api.java.lang.Long.valueOf(l1);
                    o0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.W0.SessionInfo.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.W0.SessionInfo) o0).d();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getAppName();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.W0.ProxyServerEventsListener.q;
                    l1 = ((api.com.adguard.corelibs.proxy.CertificateEvent) event).sessionId;
                    event = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) event).$init();
                    o3 = "Can\'t find a session with id ";
                    ((api.java.lang.StringBuilder) event).append(o3);
                    ((api.java.lang.StringBuilder) event).append(l1);
                    o1 = ", returning the default action";
                    ((api.java.lang.StringBuilder) event).append(o1);
                    event = ((api.java.lang.StringBuilder) event).$toString();
                    ((api.C3.Logger) o0).n(event);
                    return defaultAction;
                case 6:
                    event = ((api.com.adguard.corelibs.proxy.CertificateEvent) event).type;
                    o1 = api.com.adguard.corelibs.proxy.CertificateEvent$Type.UNKNOWN_CA;
                    if (event != o1) { block = 9; continue; }
                case 7:
                    event = ((api.W0.ProxyServerEventsListener) self).browsersManager;
                    iA1 = ((api.r.BrowsersManager) event).a(o0);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    event = api.com.adguard.corelibs.proxy.CertificateEvent$Action.IGNORE;
                    return event;
                case 9:
                    return defaultAction;
            }
        }
    }

    /** g(JLjava/net/InetSocketAddress;)J */
    public static long g(Object self, long sessionId, Object clientAddress) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.ProxyServerEventsListener) self).routingMode;
                    o1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return sessionId;
                case 2:
                    o0 = ((api.W0.ProxyServerEventsListener) self).connectionIdFinderHolder;
                    o0 = ((api.y1.ConnectionIdFinderHolder) o0).a();
                    l1 = 0L;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    clientAddress = ((api.kotlin.jvm.functions.Function1) o0).invoke(clientAddress);
                    clientAddress = bridge.Runtime.cast(clientAddress, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) clientAddress).longValue();
                    block = 5; continue;
                case 4:
                    l3 = l1;
                case 5:
                    iA3 = Long.compare(l3, l1);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    return l3;
                case 7:
                    clientAddress = api.W0.ProxyServerEventsListener.q;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot resolve TCP connection ID for session ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(sessionId);
                    o1 = " in the VPN mode, using the session ID instead";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) clientAddress).n(o0);
                    return sessionId;
            }
        }
    }

    /** h(JLjava/net/InetSocketAddress;)J */
    public static long h(Object self, long sessionId, Object clientAddress) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.ProxyServerEventsListener) self).routingMode;
                    o1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return sessionId;
                case 2:
                    o0 = ((api.W0.ProxyServerEventsListener) self).connectionIdFinderHolder;
                    o0 = ((api.y1.ConnectionIdFinderHolder) o0).b();
                    l1 = 0L;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    clientAddress = ((api.kotlin.jvm.functions.Function1) o0).invoke(clientAddress);
                    clientAddress = bridge.Runtime.cast(clientAddress, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) clientAddress).longValue();
                    block = 5; continue;
                case 4:
                    l3 = l1;
                case 5:
                    iA3 = Long.compare(l3, l1);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    return l3;
                case 7:
                    clientAddress = api.W0.ProxyServerEventsListener.q;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot resolve UDP connection ID for session ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(sessionId);
                    o1 = " in the VPN mode, using the session ID instead";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) clientAddress).n(o0);
                    return sessionId;
            }
        }
    }

    /** i(I)Z */
    public static int i(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.ProxyServerEventsListener) self).httpsFilteringState;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.J.HttpsFilteringState) o0).getHttpsFilteringAvailable();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.W0.ProxyServerEventsListener) self).permissionsChecker;
                    uid = ((api.T0.PermissionsChecker) o0).b(uid);
                    return uid;
                case 3:
                    uid = 0;
                    oA1 = null;
                    return uid;
            }
        }
    }

    /** j(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;LW0/f;Ljava/lang/String;)V */
    public static void j(Object self, Object event, Object sessionInfo, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o19 = null, o20 = null;
        int i0 = 0, i8 = 0, i18 = 0, i19 = 0, i20 = 0;
        long l3 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l16 = 0L, l17 = 0L, l20 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = event;
                    o0 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o0).filterRule;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isWhitelist;
                    if (i0 != 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.W0.ProxyServerEventsListener) o1).syntheticIdsWithStatisticsIds;
                    bridge.Runtime.lock(o2);
                case 3:
                    try {
                        l3 = ((api.W0.SessionInfo) sessionInfo).i();
                        i8 = 0;
                        o8 = null;
                        o0 = ((api.W0.ProxyServerEventsListener) o1).c(l3, o8);
                        o3 = ((api.W0.ProxyServerEventsListener) o1).syntheticIdsWithStatisticsIds;
                        o3 = ((api.java.util.HashMap) o3).get(o0);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                        if (o3 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.W0.ProxyServerEventsListener) o1).syntheticIdsWithStatisticsIds;
                        o5 = ((api.W0.ProxyServerEventsListener) o1).statisticsManager;
                        i18 = 120;
                        i19 = 0;
                        o19 = null;
                        l9 = 1L;
                        l11 = 0L;
                        l13 = 0L;
                        l15 = 0L;
                        l20 = 0L;
                        o6 = packageName;
                        o7 = o8;
                        l8 = l9;
                        l10 = l11;
                        l12 = l13;
                        l14 = l15;
                        l16 = l20;
                        l4 = api.c1.n.b0(o5, o6, o7, l8, l10, l12, l14, l16, i18, o19);
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.Map) o3).put(o0, o4);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.W0.ProxyServerEventsListener) o1).statisticsManager;
                        l6 = ((api.java.lang.Long) o3).longValue();
                        i19 = 120;
                        i20 = 0;
                        o20 = null;
                        l9 = 1L;
                        l11 = 0L;
                        l13 = 0L;
                        l15 = 0L;
                        l17 = 0L;
                        api.c1.n.g0(o5, l6, o8, l9, l11, l13, l15, l17, i19, o20);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o2);
                    return;
                case 9:
                    bridge.Runtime.unlock(o2);
                    throw (Throwable) o0;
                case 10:
                    return;
            }
        }
    }

    /** k(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LW0/f;)V */
    public static void k(Object self, Object event, Object sessionInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o15 = null, o18 = null, o23 = null;
        int i0 = 0, i2 = 0, i17 = 0, i18 = 0;
        long l2 = 0L, l4 = 0L, l5 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l16 = 0L, l18 = 0L, l19 = 0L, l21 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = event;
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appliedRules;
                    o3 = "appliedRules";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    l8 = ((api.W0.ProxyServerEventsListener) o1).a(o2);
                    i2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).safebrowsingHit;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    l2 = 1L;
                case 2:
                    l10 = l2;
                    block = 4; continue;
                case 3:
                    l2 = 0L;
                    block = 2; continue;
                case 4:
                    o7 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).host;
                    l2 = ((api.W0.SessionInfo) sessionInfo).i();
                    o2 = ((api.W0.ProxyServerEventsListener) o1).c(l2, o7);
                    o3 = ((api.W0.ProxyServerEventsListener) o1).syntheticIdsWithStatisticsIds;
                    bridge.Runtime.lock(o3);
                case 5:
                    try {
                        o4 = ((api.W0.ProxyServerEventsListener) o1).syntheticIdsWithStatisticsIds;
                        o4 = ((api.java.util.HashMap) o4).get(o2);
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Long.class);
                        if (o4 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.W0.SessionInfo) sessionInfo).d();
                        o5 = api.g.ConnectionInfoExtensions.a(o4);
                        o15 = ((api.W0.ProxyServerEventsListener) o1).syntheticIdsWithStatisticsIds;
                        o4 = ((api.W0.ProxyServerEventsListener) o1).statisticsManager;
                        l13 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).bytesSent;
                        l16 = l13;
                        l12 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).bytesReceived;
                        i0 = 16;
                        i18 = 0;
                        o18 = null;
                        l19 = 0L;
                        o6 = o7;
                        l7 = l8;
                        l9 = l10;
                        l21 = l12;
                        l11 = l19;
                        l13 = l16;
                        o23 = o15;
                        l15 = l21;
                        i17 = i0;
                        l4 = api.c1.n.b0(o4, o5, o6, l7, l9, l11, l13, l15, i17, o18);
                        o0 = api.java.lang.Long.valueOf(l4);
                        o4 = o23;
                        ((api.java.util.Map) o4).put(o2, o0);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.W0.ProxyServerEventsListener) o1).statisticsManager;
                        l5 = ((api.java.lang.Long) o4).longValue();
                        l14 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).bytesSent;
                        l12 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).bytesReceived;
                        l16 = 1L;
                        o4 = o2;
                        l18 = l12;
                        l12 = l16;
                        l16 = l18;
                        ((api.c1.n) o4).f0(l5, o7, l8, l10, l12, l14, l16);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o3);
                    return;
                case 11:
                    bridge.Runtime.unlock(o3);
                    throw (Throwable) o0;
            }
        }
    }

    /** onBeforeRequest(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V */
    public static void onBeforeRequest(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = " sessionId=";
                    o1 = "\'Before request\': requestId=";
                    o2 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o2);
                    o2 = api.W0.ProxyServerEventsListener.q;
                case 1:
                    try {
                        o3 = ((api.W0.ProxyServerEventsListener) self).sessions;
                        l4 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) event).sessionId;
                        o4 = api.java.lang.Long.valueOf(l4);
                        o3 = ((api.java.util.concurrent.ConcurrentHashMap) o3).get(o4);
                        o3 = bridge.Runtime.cast(o3, api.W0.SessionInfo.class);
                        if (o3 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l3 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) event).requestId;
                        l5 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) event).sessionId;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o1);
                        ((api.java.lang.StringBuilder) o7).append(l3);
                        ((api.java.lang.StringBuilder) o7).append(o0);
                        ((api.java.lang.StringBuilder) o7).append(l5);
                        o3 = ", can\'t find a session, do nothing";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o2).n(o3);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o3 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o3);
                        o4 = ((api.W0.ProxyServerEventsListener) self).beforeRequestEvents;
                        l5 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) event).requestId;
                        o5 = api.java.lang.Long.valueOf(l5);
                        ((api.java.util.Map) o4).put(o5, event);
                        i4 = ((api.W0.SessionInfo) o3).h();
                        i4 = i4 + 1;
                        ((api.W0.SessionInfo) o3).o(i4);
                        o4 = api.W0.ProxyServerEventsListener$c.$allocate();
                        ((api.W0.ProxyServerEventsListener$c) o4).$init(event, o3);
                        ((api.C3.Logger) o2).d(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    l4 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) event).requestId;
                    l6 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) event).sessionId;
                    event = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) event).$init();
                    ((api.java.lang.StringBuilder) event).append(o1);
                    ((api.java.lang.StringBuilder) event).append(l4);
                    ((api.java.lang.StringBuilder) event).append(o0);
                    ((api.java.lang.StringBuilder) event).append(l6);
                    o0 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) event).append(o0);
                    event = ((api.java.lang.StringBuilder) event).$toString();
                    ((api.C3.Logger) o2).error(event, o3);
                case 7:
                    return;
            }
        }
    }

    /** onBrowserApiRequest(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V */
    public static void onBrowserApiRequest(Object self, Object event) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (event == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.W0.ProxyServerEventsListener) self).batteryManager;
                    ((api.p.BatteryManager) o0).s(event);
                case 2:
                    return;
            }
        }
    }

    /** onCertificate(Lcom/adguard/corelibs/proxy/CertificateEvent;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action; */
    public static Object onCertificate(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = api.com.adguard.corelibs.proxy.CertificateEvent$Action.ADD_EXCEPTION;
                    o1 = api.W0.ProxyServerEventsListener.q;
                case 1:
                    try {
                        o2 = ((api.W0.ProxyServerEventsListener) self).f(event, o0);
                        o3 = api.W0.ProxyServerEventsListener$d.$allocate();
                        ((api.W0.ProxyServerEventsListener$d) o3).$init(event, o2);
                        ((api.C3.Logger) o1).d(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o2;
                case 3:
                    o2 = caughtError;
                    l3 = ((api.com.adguard.corelibs.proxy.CertificateEvent) event).sessionId;
                    event = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) event).$init();
                    o5 = "\'On certificate\': sessionId=";
                    ((api.java.lang.StringBuilder) event).append(o5);
                    ((api.java.lang.StringBuilder) event).append(l3);
                    o3 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) event).append(o3);
                    event = ((api.java.lang.StringBuilder) event).$toString();
                    ((api.C3.Logger) o1).error(event, o2);
                    return o0;
            }
        }
    }

    /** onConnectionClosed(Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V */
    public static void onConnectionClosed(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = api.W0.ProxyServerEventsListener.q;
                case 1:
                    try {
                        o1 = ((api.W0.ProxyServerEventsListener) self).sessions;
                        l2 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) event).id;
                        o2 = api.java.lang.Long.valueOf(l2);
                        o1 = ((api.java.util.concurrent.ConcurrentHashMap) o1).remove(o2);
                        o1 = bridge.Runtime.cast(o1, api.W0.SessionInfo.class);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l1 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) event).id;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "\'Connection closed\': sessionId=";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(l1);
                        o1 = ", can\'t find a session, do nothing";
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.Logger) o0).n(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o1);
                        o2 = ((api.W0.ProxyServerEventsListener) self).connectionsManager;
                        i3 = 2;
                        ((api.t.ConnectionsManager) o2).e(i3);
                        o2 = ((api.W0.ProxyServerEventsListener) self).syntheticIdsWithStatisticsIds;
                        bridge.Runtime.lock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        l3 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) event).id;
                        o3 = ((api.W0.ProxyServerEventsListener) self).d(l3);
                        o4 = ((api.W0.ProxyServerEventsListener) self).statisticsManager;
                        o5 = ((api.java.util.Map) o3).values();
                        ((api.c1.n) o4).M(o5);
                        o3 = ((api.java.util.Map) o3).keySet();
                        o3 = ((api.java.lang.Iterable) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        o5 = ((api.W0.ProxyServerEventsListener) self).syntheticIdsWithStatisticsIds;
                        ((api.java.util.HashMap) o5).remove(o4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o3 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o2);
                        o2 = api.W0.ProxyServerEventsListener.q;
                        o3 = api.W0.ProxyServerEventsListener$e.$allocate();
                        ((api.W0.ProxyServerEventsListener$e) o3).$init(o1, event);
                        ((api.C3.Logger) o2).d(o3);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    l2 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) event).id;
                    event = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) event).$init();
                    o4 = "\'Connection closed\': sessionId=";
                    ((api.java.lang.StringBuilder) event).append(o4);
                    ((api.java.lang.StringBuilder) event).append(l2);
                    o2 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) event).append(o2);
                    event = ((api.java.lang.StringBuilder) event).$toString();
                    ((api.C3.Logger) o0).error(event, o1);
                case 13:
                    return;
            }
        }
    }

    /** onCookieModified(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;)V */
    public static void onCookieModified(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = api.W0.ProxyServerEventsListener.q;
                case 1:
                    try {
                        l1 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) event).requestId;
                        l3 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) event).sessionId;
                        o5 = ((api.W0.ProxyServerEventsListener) self).beforeRequestEvents;
                        o6 = api.java.lang.Long.valueOf(l1);
                        o5 = ((api.java.util.concurrent.ConcurrentHashMap) o5).get(o6);
                        o5 = bridge.Runtime.cast(o5, api.com.adguard.corelibs.proxy.BeforeRequestEvent.class);
                        if (o5 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o5 = api.W0.ProxyServerEventsListener$g.$allocate();
                        ((api.W0.ProxyServerEventsListener$g) o5).$init(l1, l3);
                        ((api.C3.Logger) o0).k(o5);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o5);
                        o6 = ((api.W0.ProxyServerEventsListener) self).sessions;
                        o7 = api.java.lang.Long.valueOf(l3);
                        o6 = ((api.java.util.concurrent.ConcurrentHashMap) o6).get(o7);
                        o6 = bridge.Runtime.cast(o6, api.W0.SessionInfo.class);
                        if (o6 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o5 = api.W0.ProxyServerEventsListener$h.$allocate();
                        ((api.W0.ProxyServerEventsListener$h) o5).$init(l1, l3);
                        ((api.C3.Logger) o0).k(o5);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o6);
                        o7 = ((api.W0.ProxyServerEventsListener) self).filteringLogManager;
                        o6 = ((api.W0.SessionInfo) o6).d();
                        o6 = api.g.ConnectionInfoExtensions.a(o6);
                        ((api.G.FilteringLogManager) o7).Wb(event, o5, o6);
                        o5 = api.W0.ProxyServerEventsListener$f.$allocate();
                        ((api.W0.ProxyServerEventsListener$f) o5).$init(l1, l3);
                        ((api.C3.Logger) o0).d(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    l2 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) event).requestId;
                    l4 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) event).sessionId;
                    event = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) event).$init();
                    o6 = "\'Cookie modified\': requestId=";
                    ((api.java.lang.StringBuilder) event).append(o6);
                    ((api.java.lang.StringBuilder) event).append(l2);
                    o2 = " sessionId=";
                    ((api.java.lang.StringBuilder) event).append(o2);
                    ((api.java.lang.StringBuilder) event).append(l4);
                    o2 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) event).append(o2);
                    event = ((api.java.lang.StringBuilder) event).$toString();
                    ((api.C3.Logger) o0).error(event, o1);
                case 9:
                    return;
            }
        }
    }

    /** onDnsMessage(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V */
    public static void onDnsMessage(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        long l1 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W0.ProxyServerEventsListener.q;
                    if (event == null) { block = 8; continue; }
                case 1:
                    try {
                        l1 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) event).sessionId;
                        o3 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) event).message;
                        if (o3 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.W0.ProxyServerEventsListener$j.$allocate();
                        ((api.W0.ProxyServerEventsListener$j) o1).$init(event);
                        ((api.C3.Logger) o0).k(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o3);
                        o4 = ((api.W0.ProxyServerEventsListener) self).protectionManager;
                        i5 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) event).requestId;
                        ((api.T0.ProtectionManager) o4).v0(l1, i5, o3);
                        o3 = ((api.W0.ProxyServerEventsListener) self).sessions;
                        o1 = api.java.lang.Long.valueOf(l1);
                        o1 = ((api.java.util.concurrent.ConcurrentHashMap) o3).get(o1);
                        o1 = bridge.Runtime.cast(o1, api.W0.SessionInfo.class);
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.W0.SessionInfo) o1).m(event);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.W0.ProxyServerEventsListener$i.$allocate();
                        ((api.W0.ProxyServerEventsListener$i) o1).$init(event);
                        ((api.C3.Logger) o0).d(o1);
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o1 = api.W0.ProxyServerEventsListener$k.$allocate();
                        ((api.W0.ProxyServerEventsListener$k) o1).$init(event);
                        ((api.C3.Logger) o0).k(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    return;
                case 10:
                    i2 = 0;
                    o2 = null;
                    if (event == null) { block = 12; continue; }
                case 11:
                    i3 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) event).requestId;
                    o3 = api.java.lang.Short.valueOf(i3);
                    block = 13; continue;
                case 12:
                    o3 = o2;
                case 13:
                    if (event == null) { block = 15; continue; }
                case 14:
                    l4 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) event).sessionId;
                    o4 = api.java.lang.Long.valueOf(l4);
                    block = 16; continue;
                case 15:
                    o4 = o2;
                case 16:
                    if (event == null) { block = 18; continue; }
                case 17:
                    o2 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) event).message;
                case 18:
                    event = api.java.util.Arrays.$toString$2(o2);
                    o2 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(event, o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o5 = "\'DnsMessage\': requestId=";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o3 = " sessionId=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o4);
                    o3 = " message=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(event);
                    event = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o2).append(event);
                    event = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(event, o1);
                case 19:
                    return;
            }
        }
    }

    /** onHtmlElementRemoved(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V */
    public static void onHtmlElementRemoved(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        long l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = api.W0.ProxyServerEventsListener.q;
                case 1:
                    try {
                        l4 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) event).requestId;
                        l2 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) event).sessionId;
                        o1 = ((api.W0.ProxyServerEventsListener) self).beforeRequestEvents;
                        o6 = api.java.lang.Long.valueOf(l4);
                        o1 = ((api.java.util.concurrent.ConcurrentHashMap) o1).get(o6);
                        o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.proxy.BeforeRequestEvent.class);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.W0.ProxyServerEventsListener$m.$allocate();
                        ((api.W0.ProxyServerEventsListener$m) o1).$init(l4, l2);
                        ((api.C3.Logger) o0).k(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o1);
                        o6 = ((api.W0.ProxyServerEventsListener) self).sessions;
                        o7 = api.java.lang.Long.valueOf(l2);
                        o6 = ((api.java.util.concurrent.ConcurrentHashMap) o6).get(o7);
                        o6 = bridge.Runtime.cast(o6, api.W0.SessionInfo.class);
                        if (o6 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.W0.ProxyServerEventsListener$n.$allocate();
                        ((api.W0.ProxyServerEventsListener$n) o1).$init(l4, l2);
                        ((api.C3.Logger) o0).k(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o6);
                        o7 = ((api.W0.SessionInfo) o6).d();
                        o7 = api.g.ConnectionInfoExtensions.a(o7);
                        ((api.W0.ProxyServerEventsListener) self).j(event, o6, o7);
                        o6 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) event).htmlElement;
                        if (o6 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o6 = ((api.W0.ProxyServerEventsListener) self).filteringLogManager;
                        ((api.G.FilteringLogManager) o6).Zb(event, o1, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o7 = api.W0.ProxyServerEventsListener$l.$allocate();
                        o1 = o7;
                        o6 = event;
                        ((api.W0.ProxyServerEventsListener$l) o1).$init(l2, l4, o6);
                        ((api.C3.Logger) o0).d(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    l2 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) event).requestId;
                    l4 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) event).sessionId;
                    event = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) event).$init();
                    o6 = "\'HTML element removed\': requestId=";
                    ((api.java.lang.StringBuilder) event).append(o6);
                    ((api.java.lang.StringBuilder) event).append(l2);
                    o2 = " sessionId=";
                    ((api.java.lang.StringBuilder) event).append(o2);
                    ((api.java.lang.StringBuilder) event).append(l4);
                    o2 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) event).append(o2);
                    event = ((api.java.lang.StringBuilder) event).$toString();
                    ((api.C3.Logger) o0).error(event, o1);
                case 11:
                    return;
            }
        }
    }

    /** onNewConnection(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;J)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object onNewConnection(Object self, Object protocol, Object clientAddress, Object serverLocalAddress, long arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o16 = null, o17 = null, o18 = null;
        int i2 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l11 = 0L, l14 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = protocol;
                    o10 = clientAddress;
                    l11 = arg4;
                    o2 = "protocol";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    o2 = "serverLocalAddress";
                    o3 = serverLocalAddress;
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
                    o13 = api.W0.ProxyServerEventsListener.q;
                case 1:
                    try {
                        o2 = api.com.adguard.corelibs.network.Protocol.TCP;
                        if (o0 != o2) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        l2 = ((api.W0.ProxyServerEventsListener) o1).g(l11, o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        l14 = l2;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        l2 = ((api.W0.ProxyServerEventsListener) o1).h(l11, o10);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o9 = ((api.W0.ProxyServerEventsListener) o1).e(l14, o10, o0);
                        o2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o9).getDstAddress();
                        o16 = ((api.W0.ProxyServerEventsListener) o1).b(o9, o2);
                        o2 = ((api.W0.StrategiesForProxyServer) o16).a();
                        ((api.com.adguard.corelibs.proxy.ConnectionInfo) o9).setFilterAction(o2);
                        i2 = ((api.W0.StrategiesForProxyServer) o16).c();
                        i2 = i2 ^ 1;
                        ((api.com.adguard.corelibs.proxy.ConnectionInfo) o9).setForceDirectConnection(i2);
                        o8 = api.java.lang.Long.valueOf(arg4);
                        o6 = ((api.W0.ProxyServerEventsListener) o1).sessions;
                        o7 = api.W0.SessionInfo.$allocate();
                        o17 = ((api.W0.StrategiesForProxyServer) o16).a();
                        o2 = o7;
                        o3 = protocol;
                        l4 = arg4;
                        o0 = o6;
                        o10 = o7;
                        l6 = l14;
                        o1 = o8;
                        o8 = o9;
                        o18 = o9;
                        o9 = o17;
                        ((api.W0.SessionInfo) o2).$init(o3, l4, l6, o8, o9);
                        ((api.java.util.Map) o0).put(o1, o10);
                        o0 = api.W0.ProxyServerEventsListener$o.$allocate();
                        o2 = o0;
                        o3 = protocol;
                        l4 = arg4;
                        l6 = l14;
                        o8 = o16;
                        o9 = o18;
                        ((api.W0.ProxyServerEventsListener$o) o2).$init(o3, l4, l6, o8, o9);
                        ((api.C3.Logger) o13).d(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    return o18;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "\'New connection\': sessionId=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(l11);
                    o2 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o13).error(o1, o0);
                    o1 = self;
                    o0 = ((api.W0.ProxyServerEventsListener) o1).connectionsManager;
                    i2 = 0;
                    o2 = null;
                    o3 = clientAddress;
                    o0 = ((api.t.ConnectionsManager) o0).b(o3, o2);
                    return o0;
            }
        }
    }

    /** onRequestProcessed(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)V */
    public static void onRequestProcessed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i5 = 0, i6 = 0, i8 = 0, iA1 = 0;
        long l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = " isOutboundProxyUsed=";
                    o1 = " sessionId=";
                    o2 = "\'Request processed\': requestId=";
                    o3 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o3);
                    o3 = api.W0.ProxyServerEventsListener.q;
                case 1:
                    try {
                        o4 = ((api.W0.ProxyServerEventsListener) self).sessions;
                        l5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).sessionId;
                        o5 = api.java.lang.Long.valueOf(l5);
                        o4 = ((api.java.util.concurrent.ConcurrentHashMap) o4).get(o5);
                        o4 = bridge.Runtime.cast(o4, api.W0.SessionInfo.class);
                        if (o4 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).requestId;
                        l6 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).sessionId;
                        i8 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).outboundProxyUsed;
                        o9 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o9).$init();
                        ((api.java.lang.StringBuilder) o9).append(o2);
                        ((api.java.lang.StringBuilder) o9).append(l4);
                        ((api.java.lang.StringBuilder) o9).append(o1);
                        ((api.java.lang.StringBuilder) o9).append(l6);
                        ((api.java.lang.StringBuilder) o9).append(o0);
                        ((api.java.lang.StringBuilder) o9).append$2(i8);
                        o4 = ", can\'t find a session, do nothing";
                        ((api.java.lang.StringBuilder) o9).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o9).$toString();
                        ((api.C3.Logger) o3).n(o4);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o4 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o4);
                        o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).remoteAddress;
                        if (o5 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).protocol;
                        o6 = api.com.adguard.corelibs.network.Protocol.HTTP1;
                        if (o5 == o6) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o4 = api.W0.ProxyServerEventsListener$p.$allocate();
                        ((api.W0.ProxyServerEventsListener$p) o4).$init(arg1);
                        ((api.C3.Logger) o3).k(o4);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o5 = ((api.W0.ProxyServerEventsListener) self).sessions;
                        l6 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).sessionId;
                        o6 = api.java.lang.Long.valueOf(l6);
                        o5 = ((api.java.util.concurrent.ConcurrentHashMap) o5).get(o6);
                        o5 = bridge.Runtime.cast(o5, api.W0.SessionInfo.class);
                        if (o5 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o5 = ((api.W0.SessionInfo) o5).j();
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        i5 = 0;
                        o5 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        i6 = ((api.W0.SessionInfo) o4).g();
                        i6 = i6 + 1;
                        ((api.W0.SessionInfo) o4).n(i6);
                        l6 = ((api.W0.SessionInfo) o4).b();
                        l8 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).bytesSent;
                        l6 = l6 + l8;
                        ((api.W0.SessionInfo) o4).l(l6);
                        l6 = ((api.W0.SessionInfo) o4).a();
                        l8 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).bytesReceived;
                        l6 = l6 + l8;
                        ((api.W0.SessionInfo) o4).k(l6);
                        ((api.W0.ProxyServerEventsListener) self).k(arg1, o4);
                        o6 = ((api.W0.ProxyServerEventsListener) self).filteringLogManager;
                        ((api.G.FilteringLogManager) o6).cc(arg1, o5);
                        o5 = ((api.W0.ProxyServerEventsListener) self).beforeRequestEvents;
                        l6 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).requestId;
                        o6 = api.java.lang.Long.valueOf(l6);
                        o5 = ((api.java.util.concurrent.ConcurrentHashMap) o5).remove(o6);
                        o5 = bridge.Runtime.cast(o5, api.com.adguard.corelibs.proxy.BeforeRequestEvent.class);
                        if (o5 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        l5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).requestId;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o2);
                        ((api.java.lang.StringBuilder) o7).append(l5);
                        o5 = ", the \'before request\' event not found, nothing to remove";
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        o5 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o3).n(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o5 = api.W0.ProxyServerEventsListener$q.$allocate();
                        ((api.W0.ProxyServerEventsListener$q) o5).$init(arg1, o4);
                        ((api.C3.Logger) o3).d(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    l5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).requestId;
                    l7 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).sessionId;
                    iA1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).outboundProxyUsed;
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(o2);
                    ((api.java.lang.StringBuilder) o9).append(l5);
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    ((api.java.lang.StringBuilder) o9).append(l7);
                    ((api.java.lang.StringBuilder) o9).append(o0);
                    ((api.java.lang.StringBuilder) o9).append$2(iA1);
                    arg1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o9).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.C3.Logger) o3).error(arg1, o4);
                case 15:
                    return;
            }
        }
    }

    /** onTlsInfo(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V */
    public static void onTlsInfo(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        long l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W0.ProxyServerEventsListener.q;
                    o1 = "\'Tls Info\': sessionId=";
                    if (event == null) { block = 6; continue; }
                case 1:
                    try {
                        l2 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) event).sessionId;
                        o4 = ((api.W0.ProxyServerEventsListener) self).sessions;
                        o2 = api.java.lang.Long.valueOf(l2);
                        o2 = ((api.java.util.concurrent.ConcurrentHashMap) o4).get(o2);
                        o2 = bridge.Runtime.cast(o2, api.W0.SessionInfo.class);
                        if (o2 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.W0.SessionInfo) o2).p(event);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        l2 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) event).sessionId;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        ((api.java.lang.StringBuilder) o4).append(l2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o0).debug(o2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o2 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o2 = api.W0.ProxyServerEventsListener$r.$allocate();
                        ((api.W0.ProxyServerEventsListener$r) o2).$init(event);
                        ((api.C3.Logger) o0).k(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    return;
                case 8:
                    if (event == null) { block = 10; continue; }
                case 9:
                    l3 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) event).sessionId;
                    event = api.java.lang.Long.valueOf(l3);
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    event = null;
                case 11:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append$2(event);
                    event = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o3).append(event);
                    event = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).error(event, o2);
                case 12:
                    return;
            }
        }
    }
}
