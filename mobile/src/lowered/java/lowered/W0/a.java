package lowered.W0;

/** W0.a */
public final class a {
    /** LW0/a$a; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object a;
    /** Lt/c; */
    public Object b;
    /** Lo0/a; */
    public Object c;
    /** Lr/a; */
    public Object d;
    /** LJ/l; */
    public Object e;
    /** LT0/f; */
    public Object f;
    /** LG/n; */
    public Object g;
    /** Lc1/n; */
    public Object h;
    /** LH/x; */
    public Object i;
    /** Lp/a; */
    public Object j;
    /** LT0/g; */
    public Object k;
    /** Ly1/c; */
    public Object l;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object m;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object n;
    /** Ljava/util/HashMap; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.W0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.W0.a$a) o0).$init(o1);
        api.W0.a.p = o0;
        o0 = api.C3.q.a;
        o1 = api.W0.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.W0.a.q = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/storage/RoutingMode;Lt/c;Lo0/a;Lr/a;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Lp/a;LT0/g;Ly1/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null;
        o0 = "routingMode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "connectionsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "processInfoProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "permissionsChecker";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "batteryManager";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        o0 = "connectionIdFinderHolder";
        api.kotlin.jvm.internal.p.g(arg12, o0);
        ((api.java.lang.Object) self).$init();
        ((api.W0.a) self).a = arg1;
        ((api.W0.a) self).b = arg2;
        ((api.W0.a) self).c = arg3;
        ((api.W0.a) self).d = arg4;
        ((api.W0.a) self).e = arg5;
        ((api.W0.a) self).f = arg6;
        ((api.W0.a) self).g = arg7;
        ((api.W0.a) self).h = arg8;
        ((api.W0.a) self).i = arg9;
        ((api.W0.a) self).j = arg10;
        ((api.W0.a) self).k = arg11;
        ((api.W0.a) self).l = arg12;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.W0.a) self).m = arg1;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.W0.a) self).n = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.W0.a) self).o = arg1;
        return;
    }

    /** a(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)J */
    public static long a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).url;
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
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).csp;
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
                    arg1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).replace;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                case 9:
                    l2 = (long) i3;
                    l0 = l0 + l2;
                    return l0;
            }
        }
    }

    /** b(Lcom/adguard/corelibs/proxy/ConnectionInfo;Ljava/net/InetSocketAddress;)LW0/g; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.W0.a) self).a;
                    o0 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (arg2 == o0) { block = 3; continue; }
                case 2:
                    arg1 = api.W0.g$b.d;
                    return arg1;
                case 3:
                    arg2 = ((api.W0.a) self).i;
                    i0 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg1).getUid();
                    arg2 = ((api.H.x) arg2).Z6(i0);
                    i0 = (arg2 instanceof api.H.w ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.W0.g$c.$allocate();
                    iA1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg1).getUid();
                    arg2 = bridge.Runtime.cast(arg2, api.H.w.class);
                    ((api.W0.g$c) o0).$init(iA1, arg2);
                    return o0;
                case 5:
                    arg2 = ((api.W0.a) self).f;
                    i0 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg1).getUid();
                    iA2 = ((api.T0.f) arg2).d(i0);
                    o0 = ((api.W0.a) self).f;
                    i1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg1).getUid();
                    i0 = ((api.T0.f) o0).c(i1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.W0.g$g.$allocate();
                    ((api.W0.g$g) arg1).$init(iA2);
                    return arg1;
                case 7:
                    o0 = ((api.W0.a) self).f;
                    i1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg1).getUid();
                    o2 = api.g.d.a(arg1);
                    i0 = ((api.T0.f) o0).a(i1, o2);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.W0.g$a.$allocate();
                    ((api.W0.g$a) arg1).$init(iA2);
                    return arg1;
                case 9:
                    iA1 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) arg1).getUid();
                    iA1 = ((api.W0.a) self).i(iA1);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    arg1 = api.W0.g$d.$allocate();
                    ((api.W0.g$d) arg1).$init(iA2);
                    return arg1;
                case 11:
                    arg1 = ((api.W0.a) self).b;
                    i0 = 2;
                    iA1 = ((api.t.c) arg1).n(i0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    arg1 = api.W0.g$f.d;
                    return arg1;
                case 13:
                    arg1 = api.W0.g$e.$allocate();
                    ((api.W0.g$e) arg1).$init(iA2);
                    return arg1;
            }
        }
    }

    /** c(JLjava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = "_";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA1;
    }

    /** d(J)Ljava/util/Map; */
    public static Object d(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.a) self).o;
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
                    ((api.java.lang.StringBuilder) o4).append(arg1);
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
    public static Object e(Object self, long arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.a) self).a;
                    o1 = api.W0.a$b.a;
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
                    oA1 = ((api.W0.a) self).b;
                    oA1 = ((api.t.c) oA1).g(arg2, o1, arg3, i2);
                    block = 7; continue;
                case 4:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
                case 5:
                    o2 = ((api.W0.a) self).b;
                    i7 = 8;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = arg2;
                    o5 = arg3;
                    oA1 = api.t.c.h(o2, o3, o4, o5, i6, i7, o8);
                    block = 7; continue;
                case 6:
                    arg3 = ((api.W0.a) self).b;
                    oA1 = ((api.t.c) arg3).l(arg1);
                case 7:
                    if (oA1 != null) { block = 9; continue; }
                case 8:
                    oA1 = ((api.W0.a) self).b;
                    oA1 = ((api.t.c) oA1).b(arg2, o1);
                case 9:
                    return oA1;
            }
        }
    }

    /** f(Lcom/adguard/corelibs/proxy/CertificateEvent;Lcom/adguard/corelibs/proxy/CertificateEvent$Action;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.a) self).m;
                    l1 = ((api.com.adguard.corelibs.proxy.CertificateEvent) arg1).sessionId;
                    o1 = api.java.lang.Long.valueOf(l1);
                    o0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.W0.f.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.W0.f) o0).d();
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
                    o0 = api.W0.a.q;
                    l1 = ((api.com.adguard.corelibs.proxy.CertificateEvent) arg1).sessionId;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o3 = "Can\'t find a session with id ";
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    ((api.java.lang.StringBuilder) arg1).append(l1);
                    o1 = ", returning the default action";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.n) o0).n(arg1);
                    return arg2;
                case 6:
                    arg1 = ((api.com.adguard.corelibs.proxy.CertificateEvent) arg1).type;
                    o1 = api.com.adguard.corelibs.proxy.CertificateEvent$Type.UNKNOWN_CA;
                    if (arg1 != o1) { block = 9; continue; }
                case 7:
                    arg1 = ((api.W0.a) self).d;
                    iA1 = ((api.r.a) arg1).a(o0);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.com.adguard.corelibs.proxy.CertificateEvent$Action.IGNORE;
                    return arg1;
                case 9:
                    return arg2;
            }
        }
    }

    /** g(JLjava/net/InetSocketAddress;)J */
    public static long g(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.a) self).a;
                    o1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.W0.a) self).l;
                    o0 = ((api.y1.c) o0).a();
                    l1 = 0L;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg2 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) arg2).longValue();
                    block = 5; continue;
                case 4:
                    l3 = l1;
                case 5:
                    iA3 = Long.compare(l3, l1);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    return l3;
                case 7:
                    arg2 = api.W0.a.q;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot resolve TCP connection ID for session ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = " in the VPN mode, using the session ID instead";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).n(o0);
                    return arg1;
            }
        }
    }

    /** h(JLjava/net/InetSocketAddress;)J */
    public static long h(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.a) self).a;
                    o1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.W0.a) self).l;
                    o0 = ((api.y1.c) o0).b();
                    l1 = 0L;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg2 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) arg2).longValue();
                    block = 5; continue;
                case 4:
                    l3 = l1;
                case 5:
                    iA3 = Long.compare(l3, l1);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    return l3;
                case 7:
                    arg2 = api.W0.a.q;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot resolve UDP connection ID for session ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = " in the VPN mode, using the session ID instead";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).n(o0);
                    return arg1;
            }
        }
    }

    /** i(I)Z */
    public static int i(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W0.a) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.J.l) o0).e();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.W0.a) self).f;
                    arg1 = ((api.T0.f) o0).b(arg1);
                    return arg1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** j(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;LW0/f;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o19 = null, o20 = null;
        int i0 = 0, i8 = 0, i18 = 0, i19 = 0, i20 = 0;
        long l3 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l16 = 0L, l17 = 0L, l20 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o0 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o0).filterRule;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.com.adguard.filter.NativeFilterRule) o0).isWhitelist;
                    if (i0 != 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.W0.a) o1).o;
                    bridge.Runtime.lock(o2);
                case 3:
                    try {
                        l3 = ((api.W0.f) arg2).i();
                        i8 = 0;
                        o8 = null;
                        o0 = ((api.W0.a) o1).c(l3, o8);
                        o3 = ((api.W0.a) o1).o;
                        o3 = ((api.java.util.HashMap) o3).get(o0);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                        if (o3 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.W0.a) o1).o;
                        o5 = ((api.W0.a) o1).h;
                        i18 = 120;
                        i19 = 0;
                        o19 = null;
                        l9 = 1L;
                        l11 = 0L;
                        l13 = 0L;
                        l15 = 0L;
                        l20 = 0L;
                        o6 = arg3;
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
                        o5 = ((api.W0.a) o1).h;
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
                        o0 = api.e7.E.a;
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
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o15 = null, o18 = null, o23 = null;
        int i0 = 0, i2 = 0, i17 = 0, i18 = 0;
        long l2 = 0L, l4 = 0L, l5 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l16 = 0L, l18 = 0L, l19 = 0L, l21 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appliedRules;
                    o3 = "appliedRules";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    l8 = ((api.W0.a) o1).a(o2);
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
                    l2 = ((api.W0.f) arg2).i();
                    o2 = ((api.W0.a) o1).c(l2, o7);
                    o3 = ((api.W0.a) o1).o;
                    bridge.Runtime.lock(o3);
                case 5:
                    try {
                        o4 = ((api.W0.a) o1).o;
                        o4 = ((api.java.util.HashMap) o4).get(o2);
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Long.class);
                        if (o4 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.W0.f) arg2).d();
                        o5 = api.g.d.a(o4);
                        o15 = ((api.W0.a) o1).o;
                        o4 = ((api.W0.a) o1).h;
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
                        o2 = ((api.W0.a) o1).h;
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
                        o0 = api.e7.E.a;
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
    public static void onBeforeRequest(Object self, Object arg1) throws Throwable {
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
                    api.kotlin.jvm.internal.p.g(arg1, o2);
                    o2 = api.W0.a.q;
                case 1:
                    try {
                        o3 = ((api.W0.a) self).m;
                        l4 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) arg1).sessionId;
                        o4 = api.java.lang.Long.valueOf(l4);
                        o3 = ((api.java.util.concurrent.ConcurrentHashMap) o3).get(o4);
                        o3 = bridge.Runtime.cast(o3, api.W0.f.class);
                        if (o3 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l3 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) arg1).requestId;
                        l5 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) arg1).sessionId;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o1);
                        ((api.java.lang.StringBuilder) o7).append(l3);
                        ((api.java.lang.StringBuilder) o7).append(o0);
                        ((api.java.lang.StringBuilder) o7).append(l5);
                        o3 = ", can\'t find a session, do nothing";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.n) o2).n(o3);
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
                        api.kotlin.jvm.internal.p.d(o3);
                        o4 = ((api.W0.a) self).n;
                        l5 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) arg1).requestId;
                        o5 = api.java.lang.Long.valueOf(l5);
                        ((api.java.util.Map) o4).put(o5, arg1);
                        i4 = ((api.W0.f) o3).h();
                        i4 = i4 + 1;
                        ((api.W0.f) o3).o(i4);
                        o4 = api.W0.a$c.$allocate();
                        ((api.W0.a$c) o4).$init(arg1, o3);
                        ((api.C3.n) o2).d(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    l4 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) arg1).requestId;
                    l6 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) arg1).sessionId;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(l4);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l6);
                    o0 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.n) o2).error(arg1, o3);
                case 7:
                    return;
            }
        }
    }

    /** onBrowserApiRequest(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V */
    public static void onBrowserApiRequest(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.W0.a) self).j;
                    ((api.p.a) o0).s(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onCertificate(Lcom/adguard/corelibs/proxy/CertificateEvent;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action; */
    public static Object onCertificate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.com.adguard.corelibs.proxy.CertificateEvent$Action.ADD_EXCEPTION;
                    o1 = api.W0.a.q;
                case 1:
                    try {
                        o2 = ((api.W0.a) self).f(arg1, o0);
                        o3 = api.W0.a$d.$allocate();
                        ((api.W0.a$d) o3).$init(arg1, o2);
                        ((api.C3.n) o1).d(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o2;
                case 3:
                    o2 = caughtError;
                    l3 = ((api.com.adguard.corelibs.proxy.CertificateEvent) arg1).sessionId;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o5 = "\'On certificate\': sessionId=";
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    ((api.java.lang.StringBuilder) arg1).append(l3);
                    o3 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.n) o1).error(arg1, o2);
                    return o0;
            }
        }
    }

    /** onConnectionClosed(Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V */
    public static void onConnectionClosed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.W0.a.q;
                case 1:
                    try {
                        o1 = ((api.W0.a) self).m;
                        l2 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) arg1).id;
                        o2 = api.java.lang.Long.valueOf(l2);
                        o1 = ((api.java.util.concurrent.ConcurrentHashMap) o1).remove(o2);
                        o1 = bridge.Runtime.cast(o1, api.W0.f.class);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l1 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) arg1).id;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "\'Connection closed\': sessionId=";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(l1);
                        o1 = ", can\'t find a session, do nothing";
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.n) o0).n(o1);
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
                        api.kotlin.jvm.internal.p.d(o1);
                        o2 = ((api.W0.a) self).b;
                        i3 = 2;
                        ((api.t.c) o2).e(i3);
                        o2 = ((api.W0.a) self).o;
                        bridge.Runtime.lock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        l3 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) arg1).id;
                        o3 = ((api.W0.a) self).d(l3);
                        o4 = ((api.W0.a) self).h;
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
                        o5 = ((api.W0.a) self).o;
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
                        o3 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o2);
                        o2 = api.W0.a.q;
                        o3 = api.W0.a$e.$allocate();
                        ((api.W0.a$e) o3).$init(o1, arg1);
                        ((api.C3.n) o2).d(o3);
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
                    l2 = ((api.com.adguard.corelibs.proxy.ConnectionClosedEvent) arg1).id;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o4 = "\'Connection closed\': sessionId=";
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    o2 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.n) o0).error(arg1, o1);
                case 13:
                    return;
            }
        }
    }

    /** onCookieModified(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;)V */
    public static void onCookieModified(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.W0.a.q;
                case 1:
                    try {
                        l1 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) arg1).requestId;
                        l3 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) arg1).sessionId;
                        o5 = ((api.W0.a) self).n;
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
                        o5 = api.W0.a$g.$allocate();
                        ((api.W0.a$g) o5).$init(l1, l3);
                        ((api.C3.n) o0).k(o5);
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
                        api.kotlin.jvm.internal.p.d(o5);
                        o6 = ((api.W0.a) self).m;
                        o7 = api.java.lang.Long.valueOf(l3);
                        o6 = ((api.java.util.concurrent.ConcurrentHashMap) o6).get(o7);
                        o6 = bridge.Runtime.cast(o6, api.W0.f.class);
                        if (o6 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o5 = api.W0.a$h.$allocate();
                        ((api.W0.a$h) o5).$init(l1, l3);
                        ((api.C3.n) o0).k(o5);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        api.kotlin.jvm.internal.p.d(o6);
                        o7 = ((api.W0.a) self).g;
                        o6 = ((api.W0.f) o6).d();
                        o6 = api.g.d.a(o6);
                        ((api.G.n) o7).Wb(arg1, o5, o6);
                        o5 = api.W0.a$f.$allocate();
                        ((api.W0.a$f) o5).$init(l1, l3);
                        ((api.C3.n) o0).d(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    l2 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) arg1).requestId;
                    l4 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) arg1).sessionId;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o6 = "\'Cookie modified\': requestId=";
                    ((api.java.lang.StringBuilder) arg1).append(o6);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    o2 = " sessionId=";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    ((api.java.lang.StringBuilder) arg1).append(l4);
                    o2 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.n) o0).error(arg1, o1);
                case 9:
                    return;
            }
        }
    }

    /** onDnsMessage(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V */
    public static void onDnsMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        long l1 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W0.a.q;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    try {
                        l1 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) arg1).sessionId;
                        o3 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) arg1).message;
                        if (o3 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.W0.a$j.$allocate();
                        ((api.W0.a$j) o1).$init(arg1);
                        ((api.C3.n) o0).k(o1);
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
                        api.kotlin.jvm.internal.p.d(o3);
                        o4 = ((api.W0.a) self).k;
                        i5 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) arg1).requestId;
                        ((api.T0.g) o4).v0(l1, i5, o3);
                        o3 = ((api.W0.a) self).m;
                        o1 = api.java.lang.Long.valueOf(l1);
                        o1 = ((api.java.util.concurrent.ConcurrentHashMap) o3).get(o1);
                        o1 = bridge.Runtime.cast(o1, api.W0.f.class);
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
                        ((api.W0.f) o1).m(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.W0.a$i.$allocate();
                        ((api.W0.a$i) o1).$init(arg1);
                        ((api.C3.n) o0).d(o1);
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o1 = api.W0.a$k.$allocate();
                        ((api.W0.a$k) o1).$init(arg1);
                        ((api.C3.n) o0).k(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    return;
                case 10:
                    i2 = 0;
                    o2 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    i3 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) arg1).requestId;
                    o3 = api.java.lang.Short.valueOf(i3);
                    block = 13; continue;
                case 12:
                    o3 = o2;
                case 13:
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    l4 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) arg1).sessionId;
                    o4 = api.java.lang.Long.valueOf(l4);
                    block = 16; continue;
                case 15:
                    o4 = o2;
                case 16:
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    o2 = ((api.com.adguard.corelibs.proxy.DnsMessageEvent) arg1).message;
                case 18:
                    arg1 = api.java.util.Arrays.$toString$2(o2);
                    o2 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o2);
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
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).error(arg1, o1);
                case 19:
                    return;
            }
        }
    }

    /** onHtmlElementRemoved(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V */
    public static void onHtmlElementRemoved(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        long l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.W0.a.q;
                case 1:
                    try {
                        l4 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) arg1).requestId;
                        l2 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) arg1).sessionId;
                        o1 = ((api.W0.a) self).n;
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
                        o1 = api.W0.a$m.$allocate();
                        ((api.W0.a$m) o1).$init(l4, l2);
                        ((api.C3.n) o0).k(o1);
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
                        api.kotlin.jvm.internal.p.d(o1);
                        o6 = ((api.W0.a) self).m;
                        o7 = api.java.lang.Long.valueOf(l2);
                        o6 = ((api.java.util.concurrent.ConcurrentHashMap) o6).get(o7);
                        o6 = bridge.Runtime.cast(o6, api.W0.f.class);
                        if (o6 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.W0.a$n.$allocate();
                        ((api.W0.a$n) o1).$init(l4, l2);
                        ((api.C3.n) o0).k(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        api.kotlin.jvm.internal.p.d(o6);
                        o7 = ((api.W0.f) o6).d();
                        o7 = api.g.d.a(o7);
                        ((api.W0.a) self).j(arg1, o6, o7);
                        o6 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) arg1).htmlElement;
                        if (o6 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o6 = ((api.W0.a) self).g;
                        ((api.G.n) o6).Zb(arg1, o1, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o7 = api.W0.a$l.$allocate();
                        o1 = o7;
                        o6 = arg1;
                        ((api.W0.a$l) o1).$init(l2, l4, o6);
                        ((api.C3.n) o0).d(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    l2 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) arg1).requestId;
                    l4 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) arg1).sessionId;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o6 = "\'HTML element removed\': requestId=";
                    ((api.java.lang.StringBuilder) arg1).append(o6);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    o2 = " sessionId=";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    ((api.java.lang.StringBuilder) arg1).append(l4);
                    o2 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.n) o0).error(arg1, o1);
                case 11:
                    return;
            }
        }
    }

    /** onNewConnection(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;J)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object onNewConnection(Object self, Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o16 = null, o17 = null, o18 = null;
        int i2 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l11 = 0L, l14 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    o10 = arg2;
                    l11 = arg4;
                    o2 = "protocol";
                    api.kotlin.jvm.internal.p.g(o0, o2);
                    o2 = "serverLocalAddress";
                    o3 = arg3;
                    api.kotlin.jvm.internal.p.g(o3, o2);
                    o13 = api.W0.a.q;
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
                        l2 = ((api.W0.a) o1).g(l11, o10);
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
                        l2 = ((api.W0.a) o1).h(l11, o10);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o9 = ((api.W0.a) o1).e(l14, o10, o0);
                        o2 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o9).getDstAddress();
                        o16 = ((api.W0.a) o1).b(o9, o2);
                        o2 = ((api.W0.g) o16).a();
                        ((api.com.adguard.corelibs.proxy.ConnectionInfo) o9).setFilterAction(o2);
                        i2 = ((api.W0.g) o16).c();
                        i2 = i2 ^ 1;
                        ((api.com.adguard.corelibs.proxy.ConnectionInfo) o9).setForceDirectConnection(i2);
                        o8 = api.java.lang.Long.valueOf(arg4);
                        o6 = ((api.W0.a) o1).m;
                        o7 = api.W0.f.$allocate();
                        o17 = ((api.W0.g) o16).a();
                        o2 = o7;
                        o3 = arg1;
                        l4 = arg4;
                        o0 = o6;
                        o10 = o7;
                        l6 = l14;
                        o1 = o8;
                        o8 = o9;
                        o18 = o9;
                        o9 = o17;
                        ((api.W0.f) o2).$init(o3, l4, l6, o8, o9);
                        ((api.java.util.Map) o0).put(o1, o10);
                        o0 = api.W0.a$o.$allocate();
                        o2 = o0;
                        o3 = arg1;
                        l4 = arg4;
                        l6 = l14;
                        o8 = o16;
                        o9 = o18;
                        ((api.W0.a$o) o2).$init(o3, l4, l6, o8, o9);
                        ((api.C3.n) o13).d(o0);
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
                    ((api.C3.n) o13).error(o1, o0);
                    o1 = self;
                    o0 = ((api.W0.a) o1).b;
                    i2 = 0;
                    o2 = null;
                    o3 = arg2;
                    o0 = ((api.t.c) o0).b(o3, o2);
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
                    api.kotlin.jvm.internal.p.g(arg1, o3);
                    o3 = api.W0.a.q;
                case 1:
                    try {
                        o4 = ((api.W0.a) self).m;
                        l5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).sessionId;
                        o5 = api.java.lang.Long.valueOf(l5);
                        o4 = ((api.java.util.concurrent.ConcurrentHashMap) o4).get(o5);
                        o4 = bridge.Runtime.cast(o4, api.W0.f.class);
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
                        ((api.C3.n) o3).n(o4);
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
                        api.kotlin.jvm.internal.p.d(o4);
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
                        o4 = api.W0.a$p.$allocate();
                        ((api.W0.a$p) o4).$init(arg1);
                        ((api.C3.n) o3).k(o4);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o5 = ((api.W0.a) self).m;
                        l6 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).sessionId;
                        o6 = api.java.lang.Long.valueOf(l6);
                        o5 = ((api.java.util.concurrent.ConcurrentHashMap) o5).get(o6);
                        o5 = bridge.Runtime.cast(o5, api.W0.f.class);
                        if (o5 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o5 = ((api.W0.f) o5).j();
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
                        i6 = ((api.W0.f) o4).g();
                        i6 = i6 + 1;
                        ((api.W0.f) o4).n(i6);
                        l6 = ((api.W0.f) o4).b();
                        l8 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).bytesSent;
                        l6 = l6 + l8;
                        ((api.W0.f) o4).l(l6);
                        l6 = ((api.W0.f) o4).a();
                        l8 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).bytesReceived;
                        l6 = l6 + l8;
                        ((api.W0.f) o4).k(l6);
                        ((api.W0.a) self).k(arg1, o4);
                        o6 = ((api.W0.a) self).g;
                        ((api.G.n) o6).cc(arg1, o5);
                        o5 = ((api.W0.a) self).n;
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
                        ((api.C3.n) o3).n(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o5 = api.W0.a$q.$allocate();
                        ((api.W0.a$q) o5).$init(arg1, o4);
                        ((api.C3.n) o3).d(o5);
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
                    ((api.C3.n) o3).error(arg1, o4);
                case 15:
                    return;
            }
        }
    }

    /** onTlsInfo(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V */
    public static void onTlsInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        long l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W0.a.q;
                    o1 = "\'Tls Info\': sessionId=";
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    try {
                        l2 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) arg1).sessionId;
                        o4 = ((api.W0.a) self).m;
                        o2 = api.java.lang.Long.valueOf(l2);
                        o2 = ((api.java.util.concurrent.ConcurrentHashMap) o4).get(o2);
                        o2 = bridge.Runtime.cast(o2, api.W0.f.class);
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
                        ((api.W0.f) o2).p(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        l2 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) arg1).sessionId;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        ((api.java.lang.StringBuilder) o4).append(l2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.n) o0).debug(o2);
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
                        o2 = api.W0.a$r.$allocate();
                        ((api.W0.a$r) o2).$init(arg1);
                        ((api.C3.n) o0).k(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    return;
                case 8:
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    l3 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) arg1).sessionId;
                    arg1 = api.java.lang.Long.valueOf(l3);
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                case 11:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = ", unexpected exception";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o0).error(arg1, o2);
                case 12:
                    return;
            }
        }
    }
}
