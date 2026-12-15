package lowered.P0;

/** DnsProxyWrapper.kt (P0.d) */
public final class DnsProxyWrapper {
    /** LP0/d$a; */
    public static Object t;
    /** LF2/n; */
    public static Object u;
    /** Landroid/content/Context; */
    public Object context;
    /** Lw/b$d; */
    public Object paramsFromDnsFiltering;
    /** LC0/c; */
    public Object outboundProxyConfig;
    public boolean activeIPv6InterfaceExist;
    /** LE/l; */
    public Object filteringLogManager;
    /** LW0/d; */
    public Object statisticsManager;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object routingMode;
    public int listenPort;
    public int blockEchListenerPort;
    /** Ljava/lang/Object; */
    public Object sync;
    /** Lcom/adguard/dnslibs/proxy/DnsProxy; */
    public Object dnsProxy;
    public boolean started;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P0.DnsProxyWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P0.DnsProxyWrapper$a) o0).$init(o1);
        api.P0.DnsProxyWrapper.t = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.P0.DnsProxyWrapper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.P0.DnsProxyWrapper.u = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lw/b$d;LC0/c;ZLE/l;LW0/d;Lcom/adguard/android/storage/RoutingMode;)V */
    public static void initialize(Object self, Object context, Object paramsFromDnsFiltering, Object outboundProxyConfig, int activeIPv6InterfaceExist, Object filteringLogManager, Object statisticsManager, Object routingMode) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "paramsFromDnsFiltering";
        api.kotlin.jvm.internal.Intrinsics.f(paramsFromDnsFiltering, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.f(filteringLogManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.f(statisticsManager, o0);
        o0 = "routingMode";
        api.kotlin.jvm.internal.Intrinsics.f(routingMode, o0);
        ((api.java.lang.Object) self).$init();
        ((api.P0.DnsProxyWrapper) self).context = context;
        ((api.P0.DnsProxyWrapper) self).paramsFromDnsFiltering = paramsFromDnsFiltering;
        ((api.P0.DnsProxyWrapper) self).outboundProxyConfig = outboundProxyConfig;
        ((api.P0.DnsProxyWrapper) self).activeIPv6InterfaceExist = activeIPv6InterfaceExist;
        ((api.P0.DnsProxyWrapper) self).filteringLogManager = filteringLogManager;
        ((api.P0.DnsProxyWrapper) self).statisticsManager = statisticsManager;
        ((api.P0.DnsProxyWrapper) self).routingMode = routingMode;
        context = api.Q2.AvailablePortFinder.a;
        iA2 = ((api.Q2.AvailablePortFinder) context).b();
        ((api.P0.DnsProxyWrapper) self).listenPort = iA2;
        iA1 = ((api.Q2.AvailablePortFinder) context).b();
        ((api.P0.DnsProxyWrapper) self).blockEchListenerPort = iA1;
        context = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) context).$init();
        ((api.P0.DnsProxyWrapper) self).sync = context;
        return;
    }

    /** B(Lkotlin/jvm/functions/Function1;[B)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$payload";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.c(arg2);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return;
    }

    /** f(Lkotlin/jvm/functions/Function1;[B)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        api.P0.DnsProxyWrapper.B(arg1, arg2);
        return;
    }

    /** J(Lw/b$d;LC0/c;Lcom/adguard/android/storage/RoutingMode;Z)Z */
    public static int J(Object self, Object paramsFromDnsFiltering, Object outboundProxyConfig, Object routingMode, int activeIPv6InterfaceExist) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "paramsFromDnsFiltering";
                    api.kotlin.jvm.internal.Intrinsics.f(paramsFromDnsFiltering, o0);
                    o0 = "routingMode";
                    api.kotlin.jvm.internal.Intrinsics.f(routingMode, o0);
                    o0 = ((api.P0.DnsProxyWrapper) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.P0.DnsProxyWrapper.u;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        o2 = "Request \'restart a DnsProxy\' received";
                        ((api.F2.Logger) o1).info(o2);
                        ((api.P0.DnsProxyWrapper) self).paramsFromDnsFiltering = paramsFromDnsFiltering;
                        ((api.P0.DnsProxyWrapper) self).outboundProxyConfig = outboundProxyConfig;
                        ((api.P0.DnsProxyWrapper) self).routingMode = routingMode;
                        ((api.P0.DnsProxyWrapper) self).activeIPv6InterfaceExist = activeIPv6InterfaceExist;
                        iA1 = ((api.P0.DnsProxyWrapper) self).started;
                        iA2 = 1;
                        if (iA1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        paramsFromDnsFiltering = "DnsProxy is not started, doing nothing";
                        ((api.F2.Logger) o1).info(paramsFromDnsFiltering);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        paramsFromDnsFiltering = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        paramsFromDnsFiltering = ((api.P0.DnsProxyWrapper) self).dnsProxy;
                        if (paramsFromDnsFiltering == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        api.A2.CloseableExtensions.a(paramsFromDnsFiltering);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        iA1 = 0;
                        paramsFromDnsFiltering = null;
                        ((api.P0.DnsProxyWrapper) self).dnsProxy = paramsFromDnsFiltering;
                        paramsFromDnsFiltering = ((api.P0.DnsProxyWrapper) self).i();
                        ((api.P0.DnsProxyWrapper) self).dnsProxy = paramsFromDnsFiltering;
                        paramsFromDnsFiltering = "DnsProxy has been restarted";
                        ((api.F2.Logger) o1).info(paramsFromDnsFiltering);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    try {
                        outboundProxyConfig = "Failed to restart DnsProxy";
                        ((api.F2.Logger) o1).error(outboundProxyConfig, paramsFromDnsFiltering);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    iA2 = 0;
                    outboundProxyConfig = null;
                case 11:
                    bridge.Runtime.unlock(o0);
                    return iA2;
                case 12:
                    paramsFromDnsFiltering = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) paramsFromDnsFiltering;
            }
        }
    }

    /** N()Z */
    public static int N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P0.DnsProxyWrapper) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.P0.DnsProxyWrapper.u;
                        o2 = "Request \'start a DnsProxy\' received";
                        ((api.F2.Logger) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.P0.DnsProxyWrapper) self).started;
                        i3 = 1;
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = "DnsProxy is already started, do nothing";
                        ((api.F2.Logger) o1).info(o2);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.P0.DnsProxyWrapper) self).i();
                        ((api.P0.DnsProxyWrapper) self).dnsProxy = o1;
                        ((api.P0.DnsProxyWrapper) self).started = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    try {
                        o2 = api.P0.DnsProxyWrapper.u;
                        o3 = "Failed to start DnsProxy";
                        ((api.F2.Logger) o2).warn(o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        i3 = ((api.P0.DnsProxyWrapper) self).started;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return i3;
                case 10:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P0.DnsProxyWrapper) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.P0.DnsProxyWrapper.u;
                        o2 = "Request \'stop a DnsProxy\' received";
                        ((api.F2.Logger) o1).info(o2);
                        i2 = ((api.P0.DnsProxyWrapper) self).started;
                        if (i2 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = "DnsProxy is stopped already";
                        ((api.F2.Logger) o1).info(o2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = "Stopping DnsProxy";
                        ((api.F2.Logger) o1).info(o2);
                        i2 = 0;
                        o2 = null;
                        ((api.P0.DnsProxyWrapper) self).started = i2;
                        o2 = ((api.P0.DnsProxyWrapper) self).dnsProxy;
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.A2.CloseableExtensions.a(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                        ((api.P0.DnsProxyWrapper) self).dnsProxy = o2;
                        o2 = "DnsProxy has been stopped";
                        ((api.F2.Logger) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return;
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** i()Lcom/adguard/dnslibs/proxy/DnsProxy; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i6 = 0;
        o0 = api.P0.DnsProxyCreator.a;
        o1 = ((api.P0.DnsProxyWrapper) self).context;
        i2 = ((api.P0.DnsProxyWrapper) self).listenPort;
        i3 = ((api.P0.DnsProxyWrapper) self).blockEchListenerPort;
        o4 = ((api.P0.DnsProxyWrapper) self).paramsFromDnsFiltering;
        o5 = ((api.P0.DnsProxyWrapper) self).outboundProxyConfig;
        i6 = ((api.P0.DnsProxyWrapper) self).activeIPv6InterfaceExist;
        o7 = ((api.P0.DnsProxyWrapper) self).filteringLogManager;
        o8 = ((api.P0.DnsProxyWrapper) self).statisticsManager;
        o9 = ((api.P0.DnsProxyWrapper) self).routingMode;
        o0 = ((api.P0.DnsProxyCreator) o0).c(o1, i2, i3, o4, o5, i6, o7, o8, o9);
        return o0;
    }

    /** m()I */
    public static int getBlockEchListenerPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.P0.DnsProxyWrapper) self).blockEchListenerPort;
        return i0;
    }

    /** o()I */
    public static int getListenPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.P0.DnsProxyWrapper) self).listenPort;
        return i0;
    }

    /** u([BLkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object u(Object self, Object arg1, Object payload) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "payload";
                    api.kotlin.jvm.internal.Intrinsics.f(payload, o0);
                    o0 = ((api.P0.DnsProxyWrapper) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.java.lang.Boolean.FALSE;
                        o2 = api.P0.DnsProxyWrapper.u;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.P0.DnsProxyWrapper) self).dnsProxy;
                        if (o3 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o4 = api.com.adguard.dnslibs.proxy.DnsMessageInfo.$allocate();
                        ((api.com.adguard.dnslibs.proxy.DnsMessageInfo) o4).$init();
                        i5 = 1;
                        ((api.com.adguard.dnslibs.proxy.DnsMessageInfo) o4).transparent = i5;
                        o5 = api.m6.Unit.a;
                        o5 = api.P0.c.$allocate();
                        ((api.P0.c) o5).$init(payload);
                        ((api.com.adguard.dnslibs.proxy.DnsProxy) o3).handleMessageAsync(arg1, o4, o5);
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o1 = arg1;
                    block = 8; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 4; continue;
                case 7:
                    try {
                        payload = "Failed to handle Dns message";
                        ((api.F2.Logger) o2).error(payload, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 9:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
