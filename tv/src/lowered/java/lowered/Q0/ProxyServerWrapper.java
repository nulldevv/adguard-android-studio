package lowered.Q0;

/** ProxyServerWrapper.kt (Q0.c) */
public final class ProxyServerWrapper {
    /** LQ0/c$a; */
    public static Object o;
    public static int p;
    /** LF2/n; */
    public static Object q;
    /** Landroid/content/Context; */
    public Object context;
    /** Ln1/l; */
    public Object socketProtectorHolder;
    /** Lcom/adguard/corelibs/proxy/ProxyServer; */
    public Object proxyServer;
    /** Ljava/lang/Object; */
    public Object sync;
    public boolean started;
    /** Ljava/util/concurrent/ExecutorService; */
    public Object eventsSingleThread;
    /** LQ0/a; */
    public Object eventsListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.Q0.ProxyServerWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Q0.ProxyServerWrapper$a) o0).$init(o1);
        api.Q0.ProxyServerWrapper.o = o0;
        o0 = api.java.lang.Runtime.getRuntime();
        i0 = ((api.java.lang.Runtime) o0).availableProcessors();
        i1 = 2;
        i0 = i0 / i1;
        i0 = api.java.lang.Math.max(i1, i0);
        api.Q0.ProxyServerWrapper.p = i0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.Q0.ProxyServerWrapper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.Q0.ProxyServerWrapper.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lcom/adguard/android/storage/RoutingMode;Lc1/g;Lr/c;Lj0/a;Lp/a;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LH/i;LN0/f;LE/l;LW0/d;LF/x;Lc1/h;Ln/a;LN0/g;Ln1/l;Ln1/c;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object routingMode, Object ipv6RoutingStrategy, Object connectionsManager, Object processInfoProvider, Object browsersManager, Object proxyServerConfiguration, Object httpsFilteringState, Object permissionsChecker, Object filteringLogManager, Object statisticsManager, Object firewallManager, Object routingManager, Object batteryManager, Object protectionManager, Object socketProtectorHolder, Object connectionIdFinderHolder, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        o6 = self;
        o0 = context;
        o1 = socketProtectorHolder;
        o2 = threading;
        o3 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
        o3 = "routingMode";
        o4 = routingMode;
        api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
        o3 = "ipv6RoutingStrategy";
        o5 = ipv6RoutingStrategy;
        api.kotlin.jvm.internal.Intrinsics.f(o5, o3);
        o3 = "connectionsManager";
        o9 = connectionsManager;
        api.kotlin.jvm.internal.Intrinsics.f(o9, o3);
        o3 = "processInfoProvider";
        o10 = processInfoProvider;
        api.kotlin.jvm.internal.Intrinsics.f(o10, o3);
        o3 = "browsersManager";
        o11 = browsersManager;
        api.kotlin.jvm.internal.Intrinsics.f(o11, o3);
        o3 = "proxyServerConfiguration";
        o15 = proxyServerConfiguration;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o3);
        o3 = "permissionsChecker";
        o13 = permissionsChecker;
        api.kotlin.jvm.internal.Intrinsics.f(o13, o3);
        o3 = "filteringLogManager";
        o14 = filteringLogManager;
        api.kotlin.jvm.internal.Intrinsics.f(o14, o3);
        o3 = "statisticsManager";
        o12 = statisticsManager;
        api.kotlin.jvm.internal.Intrinsics.f(o12, o3);
        o3 = "firewallManager";
        o8 = firewallManager;
        api.kotlin.jvm.internal.Intrinsics.f(o8, o3);
        o3 = "routingManager";
        o7 = routingManager;
        api.kotlin.jvm.internal.Intrinsics.f(o7, o3);
        o3 = "batteryManager";
        o4 = batteryManager;
        api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
        o3 = "protectionManager";
        o4 = protectionManager;
        api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
        o3 = "socketProtectorHolder";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
        o3 = "connectionIdFinderHolder";
        o4 = connectionIdFinderHolder;
        api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
        o3 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        ((api.java.lang.Object) self).$init();
        ((api.Q0.ProxyServerWrapper) o6).context = o0;
        ((api.Q0.ProxyServerWrapper) o6).socketProtectorHolder = o1;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.Q0.ProxyServerWrapper) o6).sync = o0;
        o0 = "proxy-server";
        o0 = ((api.p2.Threading) o2).b(o0);
        o0 = api.p2.JavaExecutorServiceView$t.a(o0);
        ((api.Q0.ProxyServerWrapper) o6).eventsSingleThread = o0;
        o3 = api.Q0.ProxyServerEventsListener.$allocate();
        o7 = o3;
        o8 = routingMode;
        o12 = httpsFilteringState;
        o15 = statisticsManager;
        o16 = firewallManager;
        o17 = batteryManager;
        o18 = protectionManager;
        o19 = connectionIdFinderHolder;
        ((api.Q0.ProxyServerEventsListener) o7).$init(o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19);
        o0 = self;
        o1 = routingMode;
        o2 = ipv6RoutingStrategy;
        o3 = proxyServerConfiguration;
        o4 = o7;
        o5 = routingManager;
        o0 = ((api.Q0.ProxyServerWrapper) o0).o(o1, o2, o3, o4, o5);
        ((api.Q0.ProxyServerWrapper) o6).proxyServer = o0;
        ((api.Q0.ProxyServerWrapper) o6).eventsListener = o7;
        return;
    }

    /** f(Lkotlin/jvm/internal/E;Ljava/lang/String;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        api.Q0.ProxyServerWrapper.u(arg1, arg2);
        return;
    }

    /** i()LF2/n; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.Q0.ProxyServerWrapper.q;
        return o0;
    }

    /** u(Lkotlin/jvm/internal/E;Ljava/lang/String;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$seLinuxEnforced";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = api.V7.o.m(arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) arg2).intValue();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    ((api.kotlin.jvm.internal.Ref$E) arg1).e = iA1;
                    arg1 = api.Q0.ProxyServerWrapper.q;
                    i0 = 1;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    arg2 = "enforced";
                    block = 6; continue;
                case 5:
                    arg2 = "not enforced";
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SELinux is ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) arg1).debug(arg2);
                    return;
            }
        }
    }

    /** B()Ljava/lang/Integer; */
    public static Object getListenPort(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q0.ProxyServerWrapper) self).proxyServer;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.corelibs.proxy.ProxyServer) o0).getRuntimeProperties();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.adguard.corelibs.proxy.ProxyServerProperties) o0).getProxyListenPort();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** J(JS[B)V */
    public static void J(Object self, long sessionId, int requestId, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.Q0.ProxyServerWrapper.q;
                case 1:
                    try {
                        o1 = ((api.Q0.ProxyServerWrapper) self).proxyServer;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.com.adguard.corelibs.proxy.ProxyServer) o1).handleDnsMessage(sessionId, requestId, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    oA2 = "Failed to handle DNS message";
                    ((api.F2.Logger) o0).error(oA2, oA1);
                case 5:
                    return;
            }
        }
    }

    /** N(Ljava/net/InetSocketAddress;)Z */
    public static int N(Object self, Object addressToStart) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "addressToStart";
                    api.kotlin.jvm.internal.Intrinsics.f(addressToStart, o0);
                    o0 = ((api.Q0.ProxyServerWrapper) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        iA1 = ((api.Q0.ProxyServerWrapper) self).S(addressToStart);
                        ((api.Q0.ProxyServerWrapper) self).started = iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return iA1;
                case 3:
                    addressToStart = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) addressToStart;
            }
        }
    }

    /** S(Ljava/net/InetSocketAddress;)Z */
    public static int S(Object self, Object addressToStart) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Q0.ProxyServerWrapper.q;
                    o1 = "Request \'start a proxy server\' received";
                    ((api.F2.Logger) o0).info(o1);
                    o1 = ((api.Q0.ProxyServerWrapper) self).proxyServer;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    addressToStart = "Can\'t start proxy server, it has not been created";
                    ((api.F2.Logger) o0).info(addressToStart);
                    return i2;
                case 2:
                    try {
                        o3 = ((api.java.net.InetSocketAddress) addressToStart).getAddress();
                        o3 = ((api.java.net.InetAddress) o3).getAddress();
                        i4 = ((api.java.net.InetSocketAddress) addressToStart).getPort();
                        o1 = ((api.com.adguard.corelibs.proxy.ProxyServer) o1).start(o3, i4);
                        if (o1 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = api.g.ProxyServerStartStatusExtensions.getExplanation(o1);
                        if (o3 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o3 = "Unknown";
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "The proxy server start status: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.Logger) o0).info(o3);
                        i3 = -1;
                        if (o1 != null) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        iA1 = i3;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o4 = api.Q0.ProxyServerWrapper$c.a;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        iA1 = ((int[]) o4)[i1];
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    if (iA1 == i3) { block = 14; continue; }
                case 11:
                    i1 = 2;
                    if (iA1 == i1) { block = 14; continue; }
                case 12:
                    i1 = 3;
                    if (iA1 == i1) { block = 14; continue; }
                case 13:
                    addressToStart = ((api.Q0.ProxyServerWrapper) self).context;
                    api.com.adguard.corelibs.CoreLibs.refreshNetworkParams(addressToStart);
                    addressToStart = "Proxy server is started successfully";
                    ((api.F2.Logger) o0).info(addressToStart);
                    iA1 = 1;
                    return iA1;
                case 14:
                    return i2;
                case 15:
                    o1 = api.Q0.ProxyServerWrapper.q;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The error occurred while starting a proxy server on the ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(addressToStart);
                    addressToStart = " address";
                    ((api.java.lang.StringBuilder) o3).append(addressToStart);
                    addressToStart = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).error(addressToStart, o0);
                    return i2;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q0.ProxyServerWrapper) self).sync;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.Q0.ProxyServerWrapper) self).started = i1;
                        o1 = api.Q0.ProxyServerWrapper.q;
                        o2 = "Request \'close a proxy server\' received";
                        ((api.F2.Logger) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    try {
                        o3 = ((api.Q0.ProxyServerWrapper) self).proxyServer;
                        if (o3 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        api.A2.CloseableExtensions.a(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = caughtError;
                    block = 10; continue;
                case 7:
                    try {
                        ((api.Q0.ProxyServerWrapper) self).proxyServer = o2;
                        ((api.Q0.ProxyServerWrapper) self).eventsListener = o2;
                        o2 = ((api.Q0.ProxyServerWrapper) self).eventsSingleThread;
                        ((api.java.util.concurrent.ExecutorService) o2).shutdown();
                        o2 = "Proxy server is stopped successfully";
                        ((api.F2.Logger) o1).info(o2);
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return;
                case 9:
                    o1 = caughtError;
                    block = 11; continue;
                case 10:
                    try {
                        ((api.Q0.ProxyServerWrapper) self).proxyServer = o2;
                        ((api.Q0.ProxyServerWrapper) self).eventsListener = o2;
                        o2 = ((api.Q0.ProxyServerWrapper) self).eventsSingleThread;
                        ((api.java.util.concurrent.ExecutorService) o2).shutdown();
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** m()Lcom/adguard/filter/NativeNetworkFilter; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q0.ProxyServerWrapper) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.Q0.ProxyServerWrapper) self).started;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 24; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    try {
                        o2 = ((api.Q0.ProxyServerWrapper) self).proxyServer;
                        if (o2 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.com.adguard.corelibs.proxy.ProxyServer) o2).openProxyFilter();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.com.adguard.corelibs.proxy.ProxyFilter) o2).cloneNetworkFilter();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 7:
                    try {
                        o4 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 8:
                    try {
                        api.y6.Closeable.a(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    bridge.Runtime.unlock(o0);
                    return o3;
                case 11:
                    try {
                        o1 = "Required value was null.";
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        o1 = ((api.java.lang.Object) o1).$toString();
                        ((api.java.lang.IllegalStateException) o2).$init(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o1 = caughtError;
                    block = 20; continue;
                case 13:
                    o1 = caughtError;
                    block = 15; continue;
                case 14:
                    o3 = caughtError;
                    o5 = o3;
                    o3 = o1;
                    o1 = o5;
                case 15:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    o4 = caughtError;
                case 17:
                    try {
                        api.y6.Closeable.a(o2, o1);
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    o2 = caughtError;
                    o3 = o1;
                    o1 = o2;
                    block = 20; continue;
                case 19:
                    try {
                        o2 = "Required value was null.";
                        o3 = api.java.lang.IllegalStateException.$allocate();
                        o2 = ((api.java.lang.Object) o2).$toString();
                        ((api.java.lang.IllegalStateException) o3).$init(o2);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 20:
                    if (o3 == null) { block = 23; continue; }
                case 21:
                    try {
                        ((api.java.io.Closeable) o3).close();
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o1 = caughtError;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 23:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 24:
                    try {
                        o1 = "Proxy server is not running";
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        o1 = ((api.java.lang.Object) o1).$toString();
                        ((api.java.lang.IllegalStateException) o2).$init(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 25:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** o(Lcom/adguard/android/storage/RoutingMode;Lc1/g;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LQ0/a;Lc1/h;)Lcom/adguard/corelibs/proxy/ProxyServer; */
    public static Object o(Object self, Object routingMode, Object iPv6RoutingStrategy, Object proxyServerConfiguration, Object eventsListener, Object routingManager) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = routingMode;
                    o3 = iPv6RoutingStrategy;
                    o4 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o4).$init();
                    i5 = 1;
                    ((api.kotlin.jvm.internal.Ref$E) o4).e = i5;
                    o0 = api.com.adguard.android.storage.RoutingMode.AutoProxy;
                    if (o2 != o0) { block = 5; continue; }
                case 1:
                    o6 = api.Q0.ProxyServerWrapper.q;
                case 2:
                    try {
                        o0 = api.E4.Scp343.a;
                        o7 = "cat /sys/fs/selinux/enforce";
                        o7 = new api.java.lang.String[] {(api.java.lang.String) o7};
                        o8 = api.Q0.b.$allocate();
                        ((api.Q0.b) o8).$init(o4);
                        ((api.E4.Scp343) o0).c(o7, o8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o7 = "Failed to get SELinux \'enforced\' state";
                    ((api.F2.Logger) o6).error(o7, o0);
                case 5:
                    o15 = api.Q0.ProxyServerWrapper$d.$allocate();
                    ((api.Q0.ProxyServerWrapper$d) o15).$init(o2, o3, o4);
                    o0 = api.Q0.ProxyServerWrapper$c.b;
                    i2 = ((api.java.lang.Enum) routingMode).ordinal();
                    i0 = ((int[]) o0)[i2];
                    if (i0 == i5) { block = 12; continue; }
                case 6:
                    i2 = 2;
                    if (i0 == i2) { block = 11; continue; }
                case 7:
                    i2 = 3;
                    if (i0 != i2) { block = 10; continue; }
                case 8:
                    o0 = api.R0.FileDescriptorProtector$a.$allocate();
                    o2 = api.Q0.ProxyServerWrapper$e.e;
                    o4 = routingManager;
                    ((api.R0.FileDescriptorProtector$a) o0).$init(o4, o3, o2);
                case 9:
                    o14 = o0;
                    block = 13; continue;
                case 10:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 11:
                    o0 = api.R0.FileDescriptorProtector$b.$allocate();
                    ((api.R0.FileDescriptorProtector$b) o0).$init();
                    block = 9; continue;
                case 12:
                    o0 = api.R0.FileDescriptorProtector$c.$allocate();
                    o3 = ((api.Q0.ProxyServerWrapper) o1).socketProtectorHolder;
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    l4 = 0L;
                    o2 = o0;
                    ((api.R0.FileDescriptorProtector$c) o2).$init(o3, l4, i6, o7);
                    block = 9; continue;
                case 13:
                    o0 = api.Q0.ProxyServerWrapper$b.$allocate();
                    o9 = ((api.Q0.ProxyServerWrapper) o1).context;
                    i10 = api.Q0.ProxyServerWrapper.p;
                    o13 = ((api.Q0.ProxyServerWrapper) o1).eventsSingleThread;
                    o8 = o0;
                    o11 = proxyServerConfiguration;
                    o12 = eventsListener;
                    ((api.Q0.ProxyServerWrapper$b) o8).$init(o9, i10, o11, o12, o13, o14, o15);
                    return o0;
            }
        }
    }
}
