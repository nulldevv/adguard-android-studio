package lowered.y1;

/** y1.h */
public final class h {
    /** Ly1/h$a; */
    public static Object l;
    /** LC3/n; */
    public static Object m;
    /** Lt/c; */
    public Object a;
    /** Ly1/b; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    /** LT0/f; */
    public Object d;
    /** LT3/a; */
    public Object e;
    /** LG/n; */
    public Object f;
    /** LH/x; */
    public Object g;
    /** Lc1/n; */
    public Object h;
    /** Ljava/util/HashMap; */
    public Object i;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object j;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y1.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y1.h$a) o0).$init(o1);
        api.y1.h.l = o0;
        o0 = api.C3.q.a;
        o1 = api.y1.h.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.y1.h.m = o0;
        return;
    }

    /** <init>(Lt/c;Ly1/b;Ljava/util/List;LT0/f;LT3/a;LG/n;LH/x;Lc1/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        o0 = "connectionsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "connectionFilter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "networkRules";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "permissionsChecker";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "bypassQuicPackageExclusions";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y1.h) self).a = arg1;
        ((api.y1.h) self).b = arg2;
        ((api.y1.h) self).c = arg3;
        ((api.y1.h) self).d = arg4;
        ((api.y1.h) self).e = arg5;
        ((api.y1.h) self).f = arg6;
        ((api.y1.h) self).g = arg7;
        ((api.y1.h) self).h = arg8;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.y1.h) self).i = arg1;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.y1.h) self).j = arg1;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.y1.h) self).k = arg1;
        return;
    }

    /** a(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ly1/i; */
    public static Object a(Object self, long arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, iA2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.h) self).d;
                    i1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    i0 = ((api.T0.f) o0).d(i1);
                    o1 = "com.adguard.dns";
                    i1 = api.kotlin.jvm.internal.p.b(arg5, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.y1.h) self).c(arg3, arg2, i0);
                    if (oA1 != null) { block = 3; continue; }
                case 2:
                    oA1 = api.y1.i$g.c;
                case 3:
                    return oA1;
                case 4:
                    o1 = ((api.y1.h) self).d;
                    i2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    i1 = ((api.T0.f) o1).c(i2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    oA1 = api.y1.i$m.$allocate();
                    ((api.y1.i$m) oA1).$init(i0);
                    return oA1;
                case 6:
                    o1 = ((api.y1.h) self).g;
                    i2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    o1 = ((api.H.x) o1).Z6(i2);
                    i2 = (o1 instanceof api.H.w ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    oA1 = api.y1.i$j.$allocate();
                    iA2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    o1 = bridge.Runtime.cast(o1, api.H.w.class);
                    ((api.y1.i$j) oA1).$init(iA2, o1);
                    return oA1;
                case 8:
                    o1 = ((api.y1.h) self).d;
                    i2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    o3 = api.g.d.a(arg6);
                    i1 = ((api.T0.f) o1).a(i2, o3);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    oA1 = api.y1.i$a.$allocate();
                    ((api.y1.i$a) oA1).$init(i0);
                    return oA1;
                case 10:
                    arg6 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getDstAddress();
                    if (arg6 != null) { block = 12; continue; }
                case 11:
                    oA1 = api.y1.i$i.$allocate();
                    ((api.y1.i$i) oA1).$init(i0);
                    return oA1;
                case 12:
                    o2 = self;
                    l3 = arg1;
                    o5 = arg4;
                    o6 = arg5;
                    i7 = i0;
                    oA1 = ((api.y1.h) o2).b(l3, o5, o6, i7);
                    if (oA1 == null) { block = 14; continue; }
                case 13:
                    return oA1;
                case 14:
                    oA1 = ((api.y1.h) self).c(arg3, arg2, i0);
                    if (oA1 == null) { block = 16; continue; }
                case 15:
                    return oA1;
                case 16:
                    oA1 = api.y1.i$k.$allocate();
                    ((api.y1.i$k) oA1).$init(i0);
                    return oA1;
            }
        }
    }

    /** b(JLjava/lang/String;Ljava/lang/String;Z)Ly1/i; */
    public static Object b(Object self, long arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.h) self).b;
                    arg2 = ((api.y1.b) o0).f(arg2, arg3);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    iA4 = ((api.com.adguard.filter.NativeFilterRule) arg2).isBlockingRule();
                    if (iA4 != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.Long.valueOf(arg1);
                    oA2 = ((api.y1.h) self).k;
                    ((api.java.util.Map) oA2).put(oA1, arg2);
                    oA1 = api.y1.i$h.$allocate();
                    ((api.y1.i$h) oA1).$init(arg2, arg4);
                    return oA1;
                case 4:
                    oA1 = api.y1.i$d.$allocate();
                    ((api.y1.i$d) oA1).$init(arg2);
                    return oA1;
            }
        }
    }

    /** c(Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Ly1/i; */
    public static Object c(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.h) self).c;
                    arg1 = ((api.y1.h) self).f(o0, arg1, arg2);
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.T0.b) arg1).b();
                    block = 3; continue;
                case 2:
                    o0 = arg2;
                case 3:
                    o1 = api.T0.b$a.Redirect;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    arg2 = api.y1.i$f.$allocate();
                    arg1 = ((api.T0.b) arg1).f();
                    arg3 = arg3 ^ 1;
                    arg1 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.redirect(arg1, arg3);
                    oA3 = "redirect(...)";
                    api.kotlin.jvm.internal.p.f(arg1, oA3);
                    ((api.y1.i$f) arg2).$init(arg1);
                case 5:
                    return arg2;
            }
        }
    }

    /** d(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ly1/i; */
    public static Object d(Object self, long arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.h) self).a;
                    i1 = 1;
                    i0 = ((api.t.c) o0).n(i1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.y1.i$l.c;
                    return oA1;
                case 2:
                    oA1 = ((api.y1.h) self).a(arg1, arg2, arg3, arg4, arg5, arg6);
                    return oA1;
            }
        }
    }

    /** e(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ly1/i; */
    public static Object e(Object self, long arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.h) self).a;
                    i1 = 1;
                    i0 = ((api.t.c) o0).n(i1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.y1.i$l.c;
                    return oA1;
                case 2:
                    o0 = api.com.adguard.corelibs.network.Protocol.UDP;
                    if (arg2 != o0) { block = 5; continue; }
                case 3:
                    i0 = ((api.java.net.InetSocketAddress) arg3).getPort();
                    i2 = 443;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o0 = ((api.y1.h) self).d;
                    i2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    i0 = ((api.T0.f) o0).d(i2);
                    o2 = api.com.adguard.corelibs.network.Protocol.GQUIC;
                    if (arg2 == o2) { block = 18; continue; }
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o1 = api.com.adguard.corelibs.network.Protocol.IQUIC;
                    if (arg2 != o1) { block = 31; continue; }
                case 10:
                    o1 = ((api.y1.h) self).e;
                    o1 = ((api.T3.a) o1).a();
                    i1 = ((api.java.util.Map) o1).containsKey(arg5);
                    if (i1 == 0) { block = 31; continue; }
                case 11:
                    oA1 = ((api.y1.h) self).g;
                    iA2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    oA1 = ((api.H.x) oA1).Z6(iA2);
                    iA2 = (oA1 instanceof api.H.w ? 1 : 0);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    oA2 = api.y1.i$j.$allocate();
                    iA3 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    oA1 = bridge.Runtime.cast(oA1, api.H.w.class);
                    ((api.y1.i$j) oA2).$init(iA3, oA1);
                    return oA2;
                case 13:
                    iA2 = (oA1 instanceof api.H.v ? 1 : 0);
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    if (oA1 != null) { block = 17; continue; }
                case 16:
                    oA1 = api.y1.i$e.$allocate();
                    ((api.y1.i$e) oA1).$init(arg5, i0);
                    return oA1;
                case 17:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
                case 18:
                    o3 = ((api.y1.h) self).g;
                    i4 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    o3 = ((api.H.x) o3).Z6(i4);
                    i4 = (o3 instanceof api.H.w ? 1 : 0);
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    oA1 = api.y1.i$j.$allocate();
                    iA2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    o3 = bridge.Runtime.cast(o3, api.H.w.class);
                    ((api.y1.i$j) oA1).$init(iA2, o3);
                    return oA1;
                case 20:
                    i4 = (o3 instanceof api.H.v ? 1 : 0);
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    oA1 = api.y1.i$e.$allocate();
                    ((api.y1.i$e) oA1).$init(arg5, i0);
                    return oA1;
                case 22:
                    if (o3 != null) { block = 31; continue; }
                case 23:
                    o3 = ((api.y1.h) self).g;
                    i4 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg6).getUid();
                    i3 = ((api.H.x) o3).m7(i4);
                    if (i3 == 0) { block = 25; continue; }
                case 24:
                    oA1 = api.y1.i$e.$allocate();
                    ((api.y1.i$e) oA1).$init(arg5, i0);
                    return oA1;
                case 25:
                    o3 = ((api.y1.h) self).e;
                    o3 = ((api.T3.a) o3).a();
                    i3 = ((api.java.util.Map) o3).containsKey(arg5);
                    if (i3 == 0) { block = 27; continue; }
                case 26:
                    oA1 = api.y1.i$e.$allocate();
                    ((api.y1.i$e) oA1).$init(arg5, i0);
                    return oA1;
                case 27:
                    if (arg2 != o2) { block = 29; continue; }
                case 28:
                    oA1 = api.y1.i$b.c;
                    return oA1;
                case 29:
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    oA1 = api.y1.i$c.c;
                    return oA1;
                case 31:
                    oA1 = ((api.y1.h) self).a(arg1, arg2, arg3, arg4, arg5, arg6);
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
                    o2 = bridge.Runtime.cast(o2, api.T0.b.class);
                    api.kotlin.jvm.internal.p.d(o0);
                    i2 = ((api.T0.b) o2).a(o0, iA2, arg3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.T0.b.class);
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
                    o0 = ((api.y1.h) self).a;
                    o1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getLocalAddress();
                    o2 = "getLocalAddress(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o2 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getRemoteAddress();
                    o3 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getProtocol();
                    o4 = "getProtocol(...)";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    o0 = ((api.t.c) o0).f(o1, o2, o3);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.y1.h.m;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Can\'t detect connection info [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = "], using System instead";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).n(o1);
                    o0 = ((api.y1.h) self).a;
                    o1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getLocalAddress();
                    o2 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg1).getRemoteAddress();
                    o0 = ((api.t.c) o0).b(o1, o2);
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
    public static void h(Object self, long arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        long l2 = 0L;
        o0 = api.y1.h.m;
        o8 = api.y1.h$c.$allocate();
        o1 = o8;
        l2 = arg1;
        o4 = arg2;
        o5 = arg5;
        o6 = arg3;
        o7 = arg4;
        ((api.y1.h$c) o1).$init(l2, o4, o5, o6, o7);
        ((api.C3.n) o0).d(o8);
        return;
    }

    /** i(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Ly1/i;)V */
    public static void i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.y1.i$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.y1.h) self).f;
                    arg3 = bridge.Runtime.cast(arg3, api.y1.i$j.class);
                    arg3 = ((api.y1.i$j) arg3).c();
                    ((api.G.n) o0).dc(arg1, arg2, arg3);
                    block = 8; continue;
                case 2:
                    i0 = (arg3 instanceof api.y1.i$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.y1.h) self).f;
                    arg3 = bridge.Runtime.cast(arg3, api.y1.i$d.class);
                    arg3 = ((api.y1.i$d) arg3).c();
                    ((api.G.n) o0).ec(arg1, arg3, arg2);
                    block = 8; continue;
                case 4:
                    i0 = (arg3 instanceof api.y1.i$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg3 = ((api.y1.h) self).f;
                    ((api.G.n) arg3).Yb(arg1, arg2);
                    block = 8; continue;
                case 6:
                    iA3 = (arg3 instanceof api.y1.i$c ? 1 : 0);
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    arg3 = ((api.y1.h) self).f;
                    ((api.G.n) arg3).Yb(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** j(JLcom/adguard/corelibs/network/Protocol;)V */
    public static void j(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0;
        long l1 = 0L, l5 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = arg1;
                    o3 = ((api.y1.h) o0).a;
                    i3 = ((api.t.c) o3).o(l1);
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.y1.h) o0).a;
                    o3 = ((api.t.c) o3).l(l1);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o4 = ((api.y1.h) o0).j;
                    o5 = api.java.lang.Long.valueOf(arg1);
                    o4 = ((api.java.util.concurrent.ConcurrentHashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.y1.h$b.class);
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    o4 = api.y1.h$b.$allocate();
                    l5 = 0L;
                    ((api.y1.h$b) o4).$init(l5, l5);
                case 6:
                    l12 = ((api.y1.h$b) o4).a();
                    l14 = ((api.y1.h$b) o4).b();
                    o4 = ((api.y1.h) o0).k;
                    o1 = api.java.lang.Long.valueOf(arg1);
                    o1 = ((api.java.util.concurrent.ConcurrentHashMap) o4).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.filter.NativeFilterRule.class);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o4 = ((api.y1.h) o0).f;
                    o5 = o3;
                    o6 = arg2;
                    o7 = o1;
                    l8 = l12;
                    l10 = l14;
                    ((api.G.n) o4).gc(o5, o6, o7, l8, l10);
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    o4 = ((api.y1.h) o0).f;
                    o5 = o3;
                    o6 = arg2;
                    l7 = l12;
                    l9 = l14;
                    ((api.G.n) o4).fc(o5, o6, l7, l9);
                case 11:
                    return;
            }
        }
    }

    /** k(J)V */
    public static void k(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.h) self).a;
                    ((api.t.c) o0).r(arg1);
                    o0 = ((api.y1.h) self).a;
                    i1 = 1;
                    ((api.t.c) o0).e(i1);
                    o0 = ((api.y1.h) self).j;
                    o1 = api.java.lang.Long.valueOf(arg1);
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).remove(o1);
                    o0 = ((api.y1.h) self).k;
                    o1 = api.java.lang.Long.valueOf(arg1);
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).remove(o1);
                    o0 = ((api.y1.h) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.y1.h) self).i;
                        oA1 = api.java.lang.Long.valueOf(arg1);
                        oA1 = ((api.java.util.HashMap) o1).remove(oA1);
                        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Long.class);
                        if (oA1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        oA2 = ((api.y1.h) self).h;
                        api.kotlin.jvm.internal.p.d(oA1);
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
    public static void l(Object self, long arg1, long arg2, long arg3) throws Throwable {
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
                        l5 = api.java.lang.Math.max(l0, arg2);
                        l7 = api.java.lang.Math.max(l0, arg3);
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
                        oA3 = ((api.y1.h) self).j;
                        oA4 = api.java.lang.Long.valueOf(arg1);
                        oA5 = api.y1.h$b.$allocate();
                        ((api.y1.h$b) oA5).$init(l0, l0);
                        oA3 = ((api.java.util.concurrent.ConcurrentHashMap) oA3).putIfAbsent(oA4, oA5);
                        oA3 = bridge.Runtime.cast(oA3, api.y1.h$b.class);
                        if (oA3 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        lA4 = ((api.y1.h$b) oA3).d();
                        lA4 = lA4 + l5;
                        ((api.y1.h$b) oA3).f(lA4);
                        lA4 = ((api.y1.h$b) oA3).c();
                        lA4 = lA4 + l7;
                        ((api.y1.h$b) oA3).e(lA4);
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
                        oA3 = ((api.y1.h) self).a;
                        iA3 = ((api.t.c) oA3).p(arg1);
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
                        oA3 = ((api.y1.h) self).i;
                        bridge.Runtime.lock(oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        oA4 = ((api.y1.h) self).i;
                        oA1 = api.java.lang.Long.valueOf(arg1);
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
                        api.kotlin.jvm.internal.p.d(oA1);
                        l3 = ((api.java.lang.Number) oA1).longValue();
                        o2 = ((api.y1.h) self).h;
                        ((api.c1.n) o2).e0(l3, l5, l7);
                        oA1 = api.e7.E.a;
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
    public static void m(Object self, long arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o18 = null;
        int i0 = 0, i3 = 0, i17 = 0, i18 = 0;
        long l4 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg4;
                    o2 = ((api.y1.h) o1).i;
                    bridge.Runtime.lock(o2);
                case 1:
                    try {
                        i3 = (o0 instanceof api.y1.i$d ? 1 : 0);
                        if (i3 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.lang.Long.valueOf(arg1);
                        o3 = ((api.y1.h) o1).i;
                        o4 = ((api.y1.h) o1).h;
                        i17 = 112;
                        i18 = 0;
                        o18 = null;
                        l7 = 1L;
                        l9 = 0L;
                        l11 = 0L;
                        l13 = 0L;
                        l15 = 0L;
                        o5 = arg2;
                        o6 = arg3;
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
                        i3 = (o0 instanceof api.y1.i$g ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$e ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$m ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$a ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$i ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$h ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$k ? 1 : 0);
                        if (i3 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        o0 = api.java.lang.Long.valueOf(arg1);
                        o3 = ((api.y1.h) o1).i;
                        o4 = ((api.y1.h) o1).h;
                        o5 = arg2;
                        o6 = arg3;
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
                        i3 = (o0 instanceof api.y1.i$b ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$c ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$j ? 1 : 0);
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
                        i3 = (o0 instanceof api.y1.i$l ? 1 : 0);
                        if (i3 != 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 25:
                    try {
                        i0 = (o0 instanceof api.y1.i$f ? 1 : 0);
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
                        o0 = api.e7.l.$allocate();
                        ((api.e7.l) o0).$init();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 28:
                    try {
                        o0 = api.e7.E.a;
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
                    o1 = api.y1.h.m;
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).debug(o2);
                        o2 = api.com.adguard.corelibs.network.Protocol.TCP;
                        ((api.y1.h) self).j(arg1, o2);
                        ((api.y1.h) self).k(arg1);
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
                    ((api.C3.n) o1).error(oA1, o2);
                case 4:
                    return;
            }
        }
    }

    /** onTcpConnectRequest(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult; */
    public static Object onTcpConnectRequest(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        long l2 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    l10 = arg1;
                    o0 = arg2;
                    o1 = "getRemoteAddress(...)";
                    o2 = "info";
                    api.kotlin.jvm.internal.p.g(o0, o2);
                    o12 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.BYPASS;
                    o13 = api.y1.h.m;
                case 1:
                    try {
                        o14 = api.com.adguard.corelibs.network.Protocol.TCP;
                        o15 = ((api.y1.h) o9).g(o0);
                        o16 = api.g.d.a(o15);
                        o2 = api.G5.e.n;
                        o3 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg2).getRemoteAddress();
                        api.kotlin.jvm.internal.p.f(o3, o1);
                        o17 = ((api.G5.e) o2).z(o3);
                        o5 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg2).getRemoteAddress();
                        api.kotlin.jvm.internal.p.f(o5, o1);
                        o1 = self;
                        l2 = arg1;
                        o4 = o14;
                        o6 = o17;
                        o7 = o16;
                        o8 = o15;
                        o0 = ((api.y1.h) o1).d(l2, o4, o5, o6, o7, o8);
                        o1 = ((api.y1.h) o9).a;
                        o2 = ((api.y1.i) o0).b();
                        ((api.t.c) o1).t(l10, o15, o2);
                        o1 = self;
                        l2 = arg1;
                        o4 = o14;
                        o5 = o17;
                        o6 = o15;
                        o7 = o0;
                        ((api.y1.h) o1).h(l2, o4, o5, o6, o7);
                        o1 = self;
                        l2 = arg1;
                        o4 = o16;
                        o5 = o17;
                        o6 = o0;
                        ((api.y1.h) o1).m(l2, o4, o5, o6);
                        ((api.y1.h) o9).i(o15, o14, o0);
                        o0 = ((api.y1.i) o0).b();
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
                    ((api.C3.n) o13).error(o1, o0);
                    api.kotlin.jvm.internal.p.d(o12);
                    return o12;
            }
        }
    }

    /** onTcpStatistics(JJJ)V */
    public static void onTcpStatistics(Object self, long arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA3 = null, oA4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\'TCP statistics\': id=";
                    o1 = api.y1.h.m;
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o3 = " sent=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg2);
                        o3 = " received=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).debug(o2);
                        ((api.y1.h) self).l(arg1, arg2, arg3);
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
                    ((api.C3.n) o1).error(oA1, oA3);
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
                    o1 = api.y1.h.m;
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).debug(o2);
                        o2 = api.com.adguard.corelibs.network.Protocol.UDP;
                        ((api.y1.h) self).j(arg1, o2);
                        ((api.y1.h) self).k(arg1);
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
                    ((api.C3.n) o1).error(oA1, o2);
                case 4:
                    return;
            }
        }
    }

    /** onUdpConnectRequest(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult; */
    public static Object onUdpConnectRequest(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        long l2 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    l10 = arg1;
                    o12 = arg2;
                    o0 = "getRemoteAddress(...)";
                    o1 = "info";
                    api.kotlin.jvm.internal.p.g(o12, o1);
                    o13 = api.com.adguard.corelibs.tcpip.ConnectionRequestResult.BYPASS;
                    o14 = api.y1.h.m;
                case 1:
                    try {
                        o15 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg2).getProtocol();
                        o8 = ((api.y1.h) o9).g(o12);
                        o16 = api.g.d.a(o8);
                        o1 = api.G5.e.n;
                        o2 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg2).getRemoteAddress();
                        api.kotlin.jvm.internal.p.f(o2, o0);
                        o17 = ((api.G5.e) o1).z(o2);
                        api.kotlin.jvm.internal.p.d(o15);
                        o5 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg2).getRemoteAddress();
                        api.kotlin.jvm.internal.p.f(o5, o0);
                        o1 = self;
                        l2 = arg1;
                        o4 = o15;
                        o6 = o17;
                        o7 = o16;
                        o0 = o8;
                        o8 = ((api.y1.h) o1).e(l2, o4, o5, o6, o7, o8);
                        o1 = ((api.y1.h) o9).a;
                        o2 = ((api.y1.i) o8).b();
                        ((api.t.c) o1).t(l10, o0, o2);
                        o1 = self;
                        l2 = arg1;
                        o4 = o15;
                        o5 = o17;
                        o6 = o0;
                        o7 = o8;
                        ((api.y1.h) o1).h(l2, o4, o5, o6, o7);
                        o1 = self;
                        l2 = arg1;
                        o4 = o16;
                        o5 = o17;
                        o6 = o8;
                        ((api.y1.h) o1).m(l2, o4, o5, o6);
                        ((api.y1.h) o9).i(o0, o15, o8);
                        o0 = ((api.y1.i) o8).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.com.adguard.corelibs.tcpip.TcpIpConnectionInfo) arg2).getProtocol();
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
                    ((api.C3.n) o14).error(o1, o0);
                    api.kotlin.jvm.internal.p.d(o13);
                    return o13;
            }
        }
    }

    /** onUdpStatistics(JJJ)V */
    public static void onUdpStatistics(Object self, long arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA3 = null, oA4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\'UDP statistics\': id=";
                    o1 = api.y1.h.m;
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o3 = " sent=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg2);
                        o3 = " received=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).debug(o2);
                        ((api.y1.h) self).l(arg1, arg2, arg3);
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
                    ((api.C3.n) o1).error(oA1, oA3);
                case 4:
                    return;
            }
        }
    }
}
