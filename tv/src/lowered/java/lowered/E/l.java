package lowered.E;

/** E.l */
public final class l {
    /** LE/l$c; */
    public static Object s;
    /** LF2/n; */
    public static Object t;
    /** Lp1/c; */
    public Object c;
    /** Lp2/e; */
    public Object d;
    /** Ls1/a; */
    public Object e;
    /** Lt3/a; */
    public Object f;
    /** Lu3/b; */
    public Object g;
    /** Lh/l; */
    public Object h;
    /** La3/c; */
    public Object i;
    /** LE/c; */
    public Object j;
    /** Lp2/M; */
    public Object k;
    /** Lp2/K; */
    public Object l;
    /** LE/l$b; */
    public Object m;
    /** Lp2/G; */
    public Object n;
    /** Lcom/adguard/corelibs/proxy/DefaultFilteringSettings; */
    public Object o;
    /** LE/b; */
    public Object p;
    /** Lm6/g; */
    public Object q;
    /** Lm6/g; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E.l$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E.l$c) o0).$init(o1);
        api.E.l.s = o0;
        o0 = api.F2.q.a;
        o1 = api.E.l.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.E.l.t = o0;
        return;
    }

    /** <init>(Lp1/c;Lp2/e;Ls1/a;Lt3/a;Lu3/b;Lh/l;La3/c;LE/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        o0 = "filterAppsStore";
        api.kotlin.jvm.internal.p.f(arg8, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E.l) self).c = arg1;
        ((api.E.l) self).d = arg2;
        ((api.E.l) self).e = arg3;
        ((api.E.l) self).f = arg4;
        ((api.E.l) self).g = arg5;
        ((api.E.l) self).h = arg6;
        ((api.E.l) self).i = arg7;
        ((api.E.l) self).j = arg8;
        ((api.E.l) self).k = arg9;
        arg1 = "filtering-log";
        arg1 = ((api.p2.M) arg9).b(arg1);
        ((api.E.l) self).l = arg1;
        arg3 = api.E.l$b.$allocate();
        ((api.E.l$b) arg3).$init();
        ((api.E.l) self).m = arg3;
        arg3 = api.com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        ((api.E.l) self).o = arg3;
        arg3 = api.E.b.$allocate();
        ((api.E.b) arg3).$init(arg2, arg6, arg8, arg9);
        ((api.E.l) self).p = arg3;
        arg2 = api.E.l$f.$allocate();
        ((api.E.l$f) arg2).$init(self);
        arg2 = api.m6.h.a(arg2);
        ((api.E.l) self).q = arg2;
        arg2 = api.E.l$h.$allocate();
        ((api.E.l$h) arg2).$init(self);
        arg2 = api.m6.h.a(arg2);
        ((api.E.l) self).r = arg2;
        arg2 = api.E.l$a.e;
        ((api.p2.O) arg1).a(arg2);
        return;
    }

    /** O0(LE/l;)Lp2/e; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.E.l) arg1).d;
        return arg1;
    }

    /** R1(LE/l;)Ljava/util/ArrayDeque; */
    public static Object R1(Object arg1) throws Throwable {
        arg1 = ((api.E.l) arg1).h2();
        return arg1;
    }

    /** S1(LE/l;)LE/l$d; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.E.l) arg1).i2();
        return arg1;
    }

    /** T1(LE/l;)La3/c; */
    public static Object T1(Object arg1) throws Throwable {
        arg1 = ((api.E.l) arg1).i;
        return arg1;
    }

    /** U1()LF2/n; */
    public static Object U1() throws Throwable {
        Object o0 = null;
        o0 = api.E.l.t;
        return o0;
    }

    /** V1(LE/l;)Lp2/K; */
    public static Object V1(Object arg1) throws Throwable {
        arg1 = ((api.E.l) arg1).l;
        return arg1;
    }

    /** W1(LE/l;)Lp1/c; */
    public static Object W1(Object arg1) throws Throwable {
        arg1 = ((api.E.l) arg1).c;
        return arg1;
    }

    /** X1(LE/l;)Lp2/G; */
    public static Object X1(Object arg1) throws Throwable {
        arg1 = ((api.E.l) arg1).n;
        return arg1;
    }

    /** Y1(LE/l;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V */
    public static void Y1(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.E.l) arg1).n2(arg2, arg3);
        return;
    }

    /** Z1(LE/l;)V */
    public static void Z1(Object arg1) throws Throwable {
        ((api.E.l) arg1).u2();
        return;
    }

    /** a2(LE/l;Lp2/G;)V */
    public static void a2(Object arg1, Object arg2) throws Throwable {
        ((api.E.l) arg1).n = arg2;
        return;
    }

    /** b2(LE/l;Ljava/util/List;)Ljava/util/List; */
    public static Object b2(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.E.l) arg1).w2(arg2);
        return arg1;
    }

    /** c2(LE/l;)V */
    public static void c2(Object arg1) throws Throwable {
        ((api.E.l) arg1).x2();
        return;
    }

    /** o2(LE/l;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void o2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 500;
                    arg2 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E.l) arg1).n2(arg2, arg3);
                    return;
            }
        }
    }

    /** z0(LE/l;Lq1/g;)LE/h; */
    public static Object z0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.E.l) arg1).f2(arg2);
        return arg1;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.l) self).e2();
        return o0;
    }

    /** d2()V */
    public static void d2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E.l) self).l;
        o1 = api.E.l$e.$allocate();
        ((api.E.l$e) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** e2()LS/a; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.S.a.$allocate();
        ((api.S.a) o0).$init();
        o1 = ((api.E.l) self).c;
        o1 = ((api.p1.c) o1).i();
        ((api.S.a) o0).n(o1);
        o1 = ((api.E.l) self).c;
        o1 = ((api.p1.c) o1).d();
        ((api.S.a) o0).m(o1);
        o1 = ((api.E.l) self).c;
        o1 = ((api.p1.c) o1).l();
        ((api.S.a) o0).l(o1);
        o1 = ((api.E.l) self).c;
        o1 = ((api.p1.c) o1).e();
        ((api.S.a) o0).o(o1);
        o1 = ((api.E.l) self).p;
        o1 = ((api.E.b) o1).b();
        ((api.S.a) o0).j(o1);
        o1 = ((api.E.l) self).c;
        o1 = ((api.p1.c) o1).g();
        ((api.S.a) o0).k(o1);
        o1 = ((api.E.l) self).c;
        o1 = ((api.p1.c) o1).b();
        ((api.S.a) o0).p(o1);
        return o0;
    }

    /** f2(Lq1/g;)LE/h; */
    public static Object f2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.l) self).i;
                    o1 = ((api.q1.g) arg1).a();
                    o2 = api.E.h.e;
                    o0 = ((api.a3.c) o0).a(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.E.h.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.E.l.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to deserialize event ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).warn(arg1);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** g2()Lp2/r; */
    public static Object g2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E.l) self).l;
        o1 = api.E.l$g.$allocate();
        ((api.E.l$g) o1).$init(self);
        o0 = api.p2.P.a(o0, o1);
        return o0;
    }

    /** h2()Ljava/util/ArrayDeque; */
    public static Object h2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.l) self).q;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.ArrayDeque.class);
        return o0;
    }

    /** i2()LE/l$d; */
    public static Object i2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.l) self).r;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.E.l$d.class);
        return o0;
    }

    /** j2(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V */
    public static void j2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requestEvent";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = ((api.E.l) self).l;
        o1 = api.E.l$i.$allocate();
        ((api.E.l$i) o1).$init(self, arg3, arg1, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** k2(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Landroid/util/SparseArray;)V */
    public static void k2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "upstreams";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.E.l) self).l;
        o1 = api.E.l$j.$allocate();
        ((api.E.l$j) o1).$init(self, arg1, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** l2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;)V */
    public static void l2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.E.l) self).l;
        o1 = api.E.l$l.$allocate();
        ((api.E.l$l) o1).$init(self, arg1, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** m2(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V */
    public static void m2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "requestEvent";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = ((api.E.l) self).l;
        o1 = api.E.l$m.$allocate();
        ((api.E.l$m) o1).$init(self, arg3, arg1, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** n2(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V */
    public static void n2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    block = 3; continue;
                case 2:
                    iA1 = i0;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = ((api.E.l) self).c;
                    o2 = ((api.p1.c) o2).j(iA1, i1);
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    if (iA1 == i0) { block = 8; continue; }
                case 7:
                    i1 = i1 + iA1;
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** p2(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V */
    public static void p2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) arg1).host;
                    o1 = ((api.E.l) self).o;
                    o1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o1).getInjectionsHost();
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.E.l) self).l;
                    o1 = api.E.l$n.$allocate();
                    ((api.E.l$n) o1).$init(self, arg1, arg2);
                    ((api.p2.O) o0).a(o1);
                    return;
            }
        }
    }

    /** q2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;LF/w;)V */
    public static void q2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "firewallBlockingStrategy";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = ((api.E.l) self).l;
        o1 = api.E.l$o.$allocate();
        ((api.E.l$o) o1).$init(self, arg1, arg2, arg3);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** r2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/filter/NativeFilterRule;Lcom/adguard/corelibs/network/Protocol;)V */
    public static void r2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = ((api.E.l) self).l;
        o1 = api.E.l$p.$allocate();
        ((api.E.l$p) o1).$init(self, arg1, arg3, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** s2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V */
    public static void s2(Object self, Object arg1, Object arg2, long arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null;
        long l5 = 0L, l7 = 0L;
        o0 = "connectionInfo";
        o3 = arg1;
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "protocol";
        o4 = arg2;
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = self;
        o9 = ((api.E.l) o0).l;
        o10 = api.E.l$q.$allocate();
        o1 = o10;
        o2 = self;
        l5 = arg3;
        l7 = arg4;
        ((api.E.l$q) o1).$init(o2, o3, o4, l5, l7);
        ((api.p2.O) o9).a(o10);
        return;
    }

    /** t2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V */
    public static void t2(Object self, Object arg1, Object arg2, Object arg3, long arg4, long arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null;
        long l6 = 0L, l8 = 0L;
        o0 = "connectionInfo";
        o3 = arg1;
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "protocol";
        o4 = arg2;
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "rule";
        o5 = arg3;
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = self;
        o10 = ((api.E.l) o0).l;
        o11 = api.E.l$r.$allocate();
        o1 = o11;
        o2 = self;
        l6 = arg4;
        l8 = arg5;
        ((api.E.l$r) o1).$init(o2, o3, o4, o5, l6, l8);
        ((api.p2.O) o10).a(o11);
        return;
    }

    /** u2()V */
    public static void u2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.l) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.E.l) self).k;
                    o0 = ((api.p2.M) o0).getBackground();
                    o1 = api.E.l$s.$allocate();
                    ((api.E.l$s) o1).$init(self);
                    l2 = 300000L;
                    o0 = ((api.p2.O) o0).d(l2, o1);
                    ((api.E.l) self).n = o0;
                    o1 = api.E.l.t;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Filtering log events saving has been scheduled. TaskID: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).debug(o0);
                    return;
            }
        }
    }

    /** v2(Lm6/n;)Lq1/g; */
    public static Object v2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m6.n) arg1).d();
                    i1 = (o0 instanceof api.a3.b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.a3.b.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.E.l) self).i;
                    o0 = ((api.a3.c) o1).c(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "";
                case 6:
                    o1 = api.q1.g.$allocate();
                    ((api.q1.g) o1).$init(o0);
                    arg1 = ((api.m6.n) arg1).c();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) arg1).longValue();
                    ((api.q1.g) o1).c(l2);
                    return o1;
            }
        }
    }

    /** w2(Ljava/util/List;)Ljava/util/List; */
    public static Object w2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.java.util.List) arg1).isEmpty();
                        if (i0 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.E.l$t.$allocate();
                        ((api.E.l$t) o0).$init();
                        o0 = api.n6.q.S0(arg1, o0);
                        o1 = api.n6.q.x0(o0);
                        o1 = bridge.Runtime.cast(o1, api.m6.n.class);
                        o1 = ((api.m6.n) o1).c();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                        l1 = ((api.java.lang.Number) o1).longValue();
                        l3 = 100000L;
                        i1 = Long.compare(l1, l3);
                        if (i1 >= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.n6.q.K0(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.java.util.Collection) o0).iterator();
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        i5 = 0;
                        o5 = null;
                        if (i4 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        i6 = ((api.java.util.Collection) o0).size();
                        i6 = i6 + -1;
                        if (i3 != i6) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        i5 = i3 + 1;
                        o5 = api.n6.q.f0(o0, i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.m6.n.class);
                        o6 = o4;
                        o6 = bridge.Runtime.cast(o6, api.m6.n.class);
                        if (o5 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o6 = ((api.m6.n) o6).c();
                        o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                        l6 = ((api.java.lang.Number) o6).longValue();
                        o5 = ((api.m6.n) o5).c();
                        o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                        l8 = ((api.java.lang.Number) o5).longValue();
                        l10 = 1L;
                        l8 = l8 - l10;
                        i5 = Long.compare(l6, l8);
                        if (i5 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o5 = o4;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        i3 = i3 + 1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.m6.n.class);
                        if (o5 != null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        arg1 = api.n6.q.K0(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        i1 = ((api.java.util.List) o0).indexOf(o5);
                        i1 = i1 + 1;
                        o2 = ((api.java.util.List) o0).subList(i2, i1);
                        i3 = ((api.java.util.List) o0).size();
                        o0 = ((api.java.util.List) o0).subList(i1, i3);
                        o0 = api.n6.q.H0(o0, o2);
                        arg1 = api.n6.q.K0(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    return arg1;
                case 18:
                    o1 = api.E.l.t;
                    o2 = "Failed to sort events with ID";
                    ((api.F2.n) o1).warn(o2, o0);
                    return arg1;
            }
        }
    }

    /** x2()V */
    public static void x2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.E.l.t;
                    o1 = "Request \'update persistent filtering log\' received";
                    ((api.F2.n) o0).info(o1);
                case 1:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                        o1 = ((api.E.l) self).h2();
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = 10;
                        i4 = api.n6.q.x(o1, i3);
                        ((api.java.util.ArrayList) o2).$init(i4);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        if (i4 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        o4 = bridge.Runtime.cast(o4, api.m6.n.class);
                        o4 = ((api.m6.n) o4).c();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        l4 = ((api.java.lang.Number) o4).longValue();
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.Collection) o2).add(o4);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.n6.q.d1(o2);
                        o2 = api.E.l$u.$allocate();
                        ((api.E.l$u) o2).$init(o1, self, o0);
                        i1 = 1;
                        i4 = 0;
                        o4 = null;
                        api.E.l.o2(self, o4, o2, i1, o4);
                        o1 = ((api.E.l) self).c;
                        ((api.p1.c) o1).h(o0);
                        o0 = ((api.E.l) self).c;
                        o1 = ((api.E.l) self).h2();
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = api.n6.q.x(o1, i3);
                        ((api.java.util.ArrayList) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.m6.n.class);
                        api.kotlin.jvm.internal.p.c(o3);
                        o3 = ((api.E.l) self).v2(o3);
                        ((api.java.util.Collection) o2).add(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.p1.c) o0).k(o2);
                        ((api.E.l) self).n = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = api.E.l.t;
                    o2 = "Can\'t update persistent filtering log";
                    ((api.F2.n) o1).error(o2, o0);
                case 11:
                    return;
            }
        }
    }
}
