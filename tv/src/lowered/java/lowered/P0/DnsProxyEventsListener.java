package lowered.P0;

/** DnsProxyEventsListener.kt (P0.b) */
public final class DnsProxyEventsListener {
    /** LP0/b$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Landroid/util/SparseArray; */
    public Object upstreams;
    /** LE/l; */
    public Object filteringLogManager;
    /** LW0/d; */
    public Object statisticsManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P0.DnsProxyEventsListener$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P0.DnsProxyEventsListener$a) o0).$init(o1);
        api.P0.DnsProxyEventsListener.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.P0.DnsProxyEventsListener.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.P0.DnsProxyEventsListener.e = o0;
        return;
    }

    /** <init>(Landroid/util/SparseArray;LE/l;LW0/d;)V */
    public static void initialize(Object self, Object upstreams, Object filteringLogManager, Object statisticsManager) throws Throwable {
        Object o0 = null;
        o0 = "upstreams";
        api.kotlin.jvm.internal.Intrinsics.f(upstreams, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.f(filteringLogManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.f(statisticsManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.P0.DnsProxyEventsListener) self).upstreams = upstreams;
        ((api.P0.DnsProxyEventsListener) self).filteringLogManager = filteringLogManager;
        ((api.P0.DnsProxyEventsListener) self).statisticsManager = statisticsManager;
        return;
    }

    /** onRequestProcessed(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;)V */
    public static void onRequestProcessed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o14 = null, o15 = null, o16 = null, o19 = null, o20 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i12 = 0, i13 = 0, i17 = 0, i18 = 0, i19 = 0;
        long l4 = 0L, l5 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l20 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = arg1;
                    o3 = api.P0.DnsProxyEventsListener.e;
                    if (o2 != null) { block = 3; continue; }
                case 1:
                    try {
                        o0 = "DNS request processed: nothing to post, received event is null";
                        ((api.F2.Logger) o3).warn(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        o1 = o3;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getRules();
                        o4 = "getRules(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                        i0 = ((api.java.util.Collection) o0).isEmpty();
                        i4 = 1;
                        i0 = i0 ^ i4;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).isWhitelist();
                        if (i0 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        i4 = 0;
                        o4 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        o5 = ((api.P0.DnsProxyEventsListener) o1).statisticsManager;
                        o6 = "com.adguard.dns";
                        o7 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getDomain();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        l8 = 1L;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        l8 = 0L;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        i0 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getBytesSent();
                        l14 = (long) i0;
                        i0 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getBytesReceived();
                        l12 = (long) i0;
                        i18 = 24;
                        i19 = 0;
                        o19 = null;
                        l10 = 0L;
                        l16 = 0L;
                        l20 = l12;
                        l12 = l16;
                        l16 = l20;
                        l4 = api.W0.d.K(o5, o6, o7, l8, l10, l12, l14, l16, i18, o19);
                        o0 = ((api.P0.DnsProxyEventsListener) o1).statisticsManager;
                        ((api.W0.d) o0).A(l4);
                        o0 = ((api.P0.DnsProxyEventsListener) o1).filteringLogManager;
                        o4 = ((api.P0.DnsProxyEventsListener) o1).upstreams;
                        ((api.E.FilteringLogManager) o0).k2(o2, o4);
                        o0 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getDomain();
                        o4 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getType();
                        l5 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getStartTime();
                        i7 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getElapsed();
                        o8 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getStatus();
                        o9 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getAnswer();
                        o10 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getOriginalAnswer();
                        o11 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getUpstreamId();
                        i12 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getBytesSent();
                        i13 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getBytesReceived();
                        o14 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getRules();
                        o15 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getFilterListIds();
                        i1 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).isWhitelist();
                        o2 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getError();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    o16 = o3;
                case 12:
                    try {
                        i3 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).isCacheHit();
                        i17 = i3;
                        i3 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).isDNSSEC();
                        i18 = i3;
                        o3 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getBlockingReason();
                        o19 = o3;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o20 = o2;
                        o2 = "DNS Request processed: [domain=";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = ", type=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o0 = ", startTime=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append(l5);
                        o0 = ", elapsed=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append(i7);
                        o0 = ", status=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append(o8);
                        o0 = ", answer=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append(o9);
                        o0 = ", originalAnswer=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append(o10);
                        o0 = ", upstreamId=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append$2(o11);
                        o0 = ", bytesSent=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append(i12);
                        o0 = ", bytesReceived=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append(i13);
                        o0 = ", rules=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append$2(o14);
                        o0 = ", filterListIds=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append$2(o15);
                        o0 = ", whitelist=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        ((api.java.lang.StringBuilder) o3).append$3(i1);
                        o0 = ", error=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = o20;
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = ", cacheHit=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        i0 = i17;
                        ((api.java.lang.StringBuilder) o3).append$3(i0);
                        o0 = ", dnssec=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        i0 = i18;
                        ((api.java.lang.StringBuilder) o3).append$3(i0);
                        o0 = ", blockingReason=";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = o19;
                        ((api.java.lang.StringBuilder) o3).append$2(o0);
                        o0 = "]";
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 13:
                    o1 = o16;
                case 14:
                    try {
                        ((api.F2.Logger) o1).debug(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 22; continue;
                case 16:
                    o0 = caughtError;
                    block = 18; continue;
                case 17:
                    o0 = caughtError;
                    o1 = o16;
                case 18:
                    if (arg1 == null) { block = 20; continue; }
                case 19:
                    o2 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getDomain();
                    block = 21; continue;
                case 20:
                    i2 = 0;
                    o2 = null;
                case 21:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "DNS request processed: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).error(o2, o0);
                case 22:
                    return;
            }
        }
    }
}
