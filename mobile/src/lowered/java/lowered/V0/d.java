package lowered.V0;

/** V0.d */
public final class d {
    /** LV0/d$a; */
    public static Object t;
    /** LC3/n; */
    public static Object u;
    /** Landroid/content/Context; */
    public Object e;
    /** Ly/c$e; */
    public Object i;
    /** LI0/c; */
    public Object j;
    public boolean k;
    /** LG/n; */
    public Object l;
    /** Lc1/n; */
    public Object m;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object n;
    public int o;
    public int p;
    /** Ljava/lang/Object; */
    public Object q;
    /** Lcom/adguard/dnslibs/proxy/DnsProxy; */
    public Object r;
    public boolean s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.V0.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.V0.d$a) o0).$init(o1);
        api.V0.d.t = o0;
        o0 = api.C3.q.a;
        o1 = api.V0.d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.V0.d.u = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ly/c$e;LI0/c;ZLG/n;Lc1/n;Lcom/adguard/android/storage/RoutingMode;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "paramsFromDnsFiltering";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "routingMode";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.V0.d) self).e = arg1;
        ((api.V0.d) self).i = arg2;
        ((api.V0.d) self).j = arg3;
        ((api.V0.d) self).k = arg4;
        ((api.V0.d) self).l = arg5;
        ((api.V0.d) self).m = arg6;
        ((api.V0.d) self).n = arg7;
        arg1 = api.N3.a.a;
        iA2 = ((api.N3.a) arg1).b();
        ((api.V0.d) self).o = iA2;
        iA1 = ((api.N3.a) arg1).b();
        ((api.V0.d) self).p = iA1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.V0.d) self).q = arg1;
        return;
    }

    /** D(Lkotlin/jvm/functions/Function1;[B)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$payload";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        api.kotlin.jvm.internal.p.d(arg2);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return;
    }

    /** f(Lkotlin/jvm/functions/Function1;[B)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        api.V0.d.D(arg1, arg2);
        return;
    }

    /** K(Ly/c$e;LI0/c;Lcom/adguard/android/storage/RoutingMode;Z)Z */
    public static int K(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "paramsFromDnsFiltering";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "routingMode";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = ((api.V0.d) self).q;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.V0.d.u;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        o2 = "Request \'restart a DnsProxy\' received";
                        ((api.C3.n) o1).info(o2);
                        ((api.V0.d) self).i = arg1;
                        ((api.V0.d) self).j = arg2;
                        ((api.V0.d) self).n = arg3;
                        ((api.V0.d) self).k = arg4;
                        iA1 = ((api.V0.d) self).s;
                        iA2 = 1;
                        if (iA1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = "DnsProxy is not started, doing nothing";
                        ((api.C3.n) o1).info(arg1);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.V0.d) self).r;
                        if (arg1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        api.x3.f.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        ((api.V0.d) self).r = arg1;
                        arg1 = ((api.V0.d) self).i();
                        ((api.V0.d) self).r = arg1;
                        arg1 = "DnsProxy has been restarted";
                        ((api.C3.n) o1).info(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    try {
                        arg2 = "Failed to restart DnsProxy";
                        ((api.C3.n) o1).error(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    iA2 = 0;
                    arg2 = null;
                case 11:
                    bridge.Runtime.unlock(o0);
                    return iA2;
                case 12:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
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
                    o0 = ((api.V0.d) self).q;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.V0.d.u;
                        o2 = "Request \'start a DnsProxy\' received";
                        ((api.C3.n) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.V0.d) self).s;
                        i3 = 1;
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = "DnsProxy is already started, do nothing";
                        ((api.C3.n) o1).info(o2);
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
                        o1 = ((api.V0.d) self).i();
                        ((api.V0.d) self).r = o1;
                        ((api.V0.d) self).s = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    try {
                        o2 = api.V0.d.u;
                        o3 = "Failed to start DnsProxy";
                        ((api.C3.n) o2).warn(o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        i3 = ((api.V0.d) self).s;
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
                    o0 = ((api.V0.d) self).q;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.V0.d.u;
                        o2 = "Request \'stop a DnsProxy\' received";
                        ((api.C3.n) o1).info(o2);
                        i2 = ((api.V0.d) self).s;
                        if (i2 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = "DnsProxy is stopped already";
                        ((api.C3.n) o1).info(o2);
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
                        ((api.C3.n) o1).info(o2);
                        i2 = 0;
                        o2 = null;
                        ((api.V0.d) self).s = i2;
                        o2 = ((api.V0.d) self).r;
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.x3.f.a(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                        ((api.V0.d) self).r = o2;
                        o2 = "DnsProxy has been stopped";
                        ((api.C3.n) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.e7.E.a;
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
        o0 = api.V0.a.a;
        o1 = ((api.V0.d) self).e;
        i2 = ((api.V0.d) self).o;
        i3 = ((api.V0.d) self).p;
        o4 = ((api.V0.d) self).i;
        o5 = ((api.V0.d) self).j;
        i6 = ((api.V0.d) self).k;
        o7 = ((api.V0.d) self).l;
        o8 = ((api.V0.d) self).m;
        o9 = ((api.V0.d) self).n;
        o0 = ((api.V0.a) o0).c(o1, i2, i3, o4, o5, i6, o7, o8, o9);
        return o0;
    }

    /** n()I */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V0.d) self).p;
        return i0;
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V0.d) self).o;
        return i0;
    }

    /** v([BLkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "payload";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.V0.d) self).q;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.java.lang.Boolean.FALSE;
                        o2 = api.V0.d.u;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.V0.d) self).r;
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
                        o5 = api.e7.E.a;
                        o5 = api.V0.c.$allocate();
                        ((api.V0.c) o5).$init(arg2);
                        ((api.com.adguard.dnslibs.proxy.DnsProxy) o3).handleMessageAsync(arg1, o4, o5);
                        arg1 = api.e7.E.a;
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
                        arg2 = "Failed to handle Dns message";
                        ((api.C3.n) o2).error(arg2, arg1);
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
