package lowered.n;

/** n.a */
public final class a {
    /** Ln/a$c; */
    public static Object p;
    /** LF2/n; */
    public static Object q;
    /** Lp1/a; */
    public Object a;
    /** Lcom/adguard/android/management/ApplicationLifecycleManager; */
    public Object b;
    /** LI2/e; */
    public Object c;
    /** Lp2/e; */
    public Object d;
    /** LT2/d; */
    public Object e;
    /** Lp2/M; */
    public Object f;
    /** Lo/a; */
    public Object g;
    public long h;
    /** Landroid/os/health/SystemHealthManager; */
    public Object i;
    public long j;
    public long k;
    public int l;
    public int m;
    public double n;
    /** Lp2/K; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n.a$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n.a$c) o0).$init(o1);
        api.n.a.p = o0;
        o0 = api.F2.q.a;
        o1 = api.n.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.n.a.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lp1/a;Lcom/adguard/android/management/ApplicationLifecycleManager;LI2/e;Lp2/e;LT2/d;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA4 = 0, iA6 = 0;
        long l0 = 0L, lA2 = 0L, lA3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "storage";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "applicationLifecycleManager";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "connectivityManager";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    o0 = "bus";
                    api.kotlin.jvm.internal.p.f(arg5, o0);
                    o0 = "httpDataUsageMonitor";
                    api.kotlin.jvm.internal.p.f(arg6, o0);
                    o0 = "threading";
                    api.kotlin.jvm.internal.p.f(arg7, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.n.a) self).a = arg2;
                    ((api.n.a) self).b = arg3;
                    ((api.n.a) self).c = arg4;
                    ((api.n.a) self).d = arg5;
                    ((api.n.a) self).e = arg6;
                    ((api.n.a) self).f = arg7;
                    iA2 = api.android.system.OsConstants._SC_CLK_TCK;
                    lA2 = api.android.system.Os.sysconf(iA2);
                    ((api.n.a) self).h = lA2;
                    arg4 = "systemhealth";
                    arg4 = ((api.android.content.Context) arg1).getSystemService(arg4);
                    iA6 = (arg4 instanceof api.android.os.health.SystemHealthManager ? 1 : 0);
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg4 = bridge.Runtime.cast(arg4, api.android.os.health.SystemHealthManager.class);
                    block = 3; continue;
                case 2:
                    iA4 = 0;
                    arg4 = null;
                case 3:
                    ((api.n.a) self).i = arg4;
                    lA2 = Double.doubleToRawLongBits((double) lA2);
                    l0 = 4652007308841189376L;
                    lA2 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA2) / Double.longBitsToDouble(l0));
                    ((api.n.a) self).n = Double.longBitsToDouble(lA2);
                    arg2 = "battery-manager";
                    arg2 = ((api.p2.M) arg7).b(arg2);
                    ((api.n.a) self).o = arg2;
                    o5 = api.n.a$a.$allocate();
                    ((api.n.a$a) o5).$init(self);
                    arg2 = api.com.adguard.android.management.ApplicationLifecycleManager$b.class;
                    o1 = api.kotlin.jvm.internal.G.b(arg2);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = 1;
                    o0 = arg5;
                    ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
                case 4:
                    try {
                        arg2 = api.android.content.res.Resources.getSystem();
                        arg3 = "power_profile";
                        arg4 = "xml";
                        arg5 = "android";
                        iA2 = ((api.android.content.res.Resources) arg2).getIdentifier(arg3, arg4, arg5);
                        arg3 = api.o.c.$allocate();
                        ((api.o.c) arg3).$init(arg1, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.n.a.q;
                    arg2 = "Failed to create PowerProfileProxy, using fallback instead";
                    ((api.F2.n) arg1).warn(arg2);
                    arg3 = api.o.b.$allocate();
                    ((api.o.b) arg3).$init();
                case 7:
                    ((api.n.a) self).g = arg3;
                    ((api.n.a) self).i();
                    arg1 = ((api.n.a) self).f;
                    arg1 = ((api.p2.M) arg1).getBackground();
                    arg2 = api.n.a$b.$allocate();
                    ((api.n.a$b) arg2).$init(self);
                    lA3 = 600000L;
                    ((api.p2.O) arg1).d(lA3, arg2);
                    return;
            }
        }
    }

    /** a(Ln/a;)Lcom/adguard/android/management/ApplicationLifecycleManager; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.n.a) arg1).b;
        return arg1;
    }

    /** b(Ln/a;Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.n.a) arg1).j(arg2);
        return;
    }

    /** c(Ln/a;J)V */
    public static void c(Object arg1, long arg2) throws Throwable {
        ((api.n.a) arg1).l(arg2);
        return;
    }

    /** d(Ln/a;Z)V */
    public static void d(Object arg1, int arg2) throws Throwable {
        ((api.n.a) arg1).o(arg2);
        return;
    }

    /** e(Ln/a;J)V */
    public static void e(Object arg1, long arg2) throws Throwable {
        ((api.n.a) arg1).p(arg2);
        return;
    }

    /** f(Ln/b;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n.a.q;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.n.a) self).i;
                        if (o2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.android.os.health.SystemHealthManager) o2).takeMyUidSnapshot();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = caughtError;
                    o3 = "Failed to get health stats for current snapshot";
                    ((api.F2.n) o0).error(o3, o2);
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 7:
                    i0 = 10063;
                    i2 = ((api.android.os.health.HealthStats) o1).hasMeasurement(i0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    l2 = ((api.android.os.health.HealthStats) o1).getMeasurement(i0);
                    block = 10; continue;
                case 9:
                    l2 = 0L;
                case 10:
                    i0 = 10062;
                    i4 = ((api.android.os.health.HealthStats) o1).hasMeasurement(i0);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    l0 = ((api.android.os.health.HealthStats) o1).getMeasurement(i0);
                    l2 = l2 + l0;
                case 12:
                    l0 = Double.doubleToRawLongBits((double) l2);
                    l2 = Double.doubleToRawLongBits(((api.n.a) self).n);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    ((api.n.b) arg1).f(l0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** g(Z)Ln/b; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i14 = 0, i16 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o15 = api.n.b.$allocate();
                    i14 = 127;
                    i16 = 0;
                    o16 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    l4 = 0L;
                    l6 = 0L;
                    l8 = 0L;
                    l10 = 0L;
                    l12 = 0L;
                    o1 = o15;
                    o0 = o15;
                    o15 = o16;
                    ((api.n.b) o1).$init(i2, i3, l4, l6, l8, l10, l12, i14, o15);
                    i1 = arg1;
                    ((api.n.b) o0).g(i1);
                    i1 = api.android.os.Process.myPid();
                    ((api.n.b) o0).i(i1);
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.n.b) o0).j(l1);
                    o1 = o0;
                    o0 = self;
                    i2 = ((api.n.a) o0).f(o1);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    return o1;
                case 2:
                    l2 = ((api.n.b) o1).c();
                    l4 = ((api.n.a) o0).j;
                    i2 = Long.compare(l2, l4);
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    l2 = ((api.n.b) o1).c();
                    ((api.n.a) o0).j = l2;
                    l2 = ((api.n.b) o1).b();
                    ((api.n.a) o0).k = l2;
                case 4:
                    l2 = ((api.n.a) o0).j;
                    l4 = 0L;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    l2 = ((api.n.b) o1).c();
                    ((api.n.a) o0).j = l2;
                case 6:
                    l2 = ((api.n.a) o0).k;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    l2 = ((api.n.b) o1).b();
                    ((api.n.a) o0).k = l2;
                case 8:
                    l2 = ((api.n.b) o1).c();
                    l4 = ((api.n.a) o0).j;
                    l2 = l2 - l4;
                    ((api.n.b) o1).f(l2);
                    l2 = ((api.n.b) o1).b();
                    l4 = ((api.n.a) o0).k;
                    l2 = l2 - l4;
                    ((api.n.b) o1).e(l2);
                    i2 = ((api.n.a) o0).m;
                    l2 = (long) i2;
                    ((api.n.b) o1).k(l2);
                    i2 = ((api.n.a) o0).l;
                    l2 = (long) i2;
                    ((api.n.b) o1).h(l2);
                    i2 = 0;
                    o2 = null;
                    ((api.n.a) o0).m = i2;
                    ((api.n.a) o0).l = i2;
                    l2 = ((api.n.a) o0).j;
                    l4 = ((api.n.b) o1).c();
                    l2 = l2 + l4;
                    ((api.n.a) o0).j = l2;
                    l2 = ((api.n.a) o0).k;
                    l4 = ((api.n.b) o1).b();
                    l2 = l2 + l4;
                    ((api.n.a) o0).k = l2;
                    return o1;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.n.a) self).a;
        ((api.p1.a) o0).b();
        o0 = ((api.n.a) self).d;
        o1 = api.h3.b.$allocate();
        o2 = api.o1.p.BatteryStatistics;
        ((api.h3.b) o1).$init(o2);
        o2 = api.h3.b.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        ((api.p2.e) o0).b(o2, o1);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n.a) self).e;
        o1 = api.n.a$e.$allocate();
        ((api.n.a$e) o1).$init(self);
        ((api.T2.d) o0).a(o1);
        return;
    }

    /** j(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n.a) self).o;
        o1 = api.n.a$f.$allocate();
        ((api.n.a$f) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** k(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.com.adguard.corelibs.proxy.BrowserApiRequestEvent) arg1).getRemoteBytesSent();
                    l0 = (long) i0;
                    i2 = ((api.com.adguard.corelibs.proxy.BrowserApiRequestEvent) arg1).getRemoteBytesReceived();
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    ((api.n.a) self).l(l0);
                case 2:
                    l2 = 512000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o0 = api.n.a.q;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Bytes count is too huge, most likely this is a bug: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1);
                case 4:
                    return;
            }
        }
    }

    /** l(J)V */
    public static void l(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.n.a) self).c;
                        o0 = ((api.I2.e) o0).a();
                        o0 = ((api.I2.f) o0).b();
                        o1 = api.n.a$d.a;
                        i0 = ((api.java.lang.Enum) o0).ordinal();
                        i0 = ((int[]) o1)[i0];
                        i1 = 1;
                        if (i0 != i1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.n.a) self).m;
                        iA1 = (int) arg1;
                        i0 = i0 + iA1;
                        ((api.n.a) self).m = i0;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.n.a) self).l;
                        iA1 = (int) arg1;
                        i0 = i0 + iA1;
                        ((api.n.a) self).l = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        iA1 = ((api.n.a) self).m;
                        iA2 = 0x7d000;
                        if (iA1 > iA2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.n.a) self).l;
                        if (iA1 <= iA2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.n.a) self).n();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** m()Lp2/r; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.n.a.q;
        o1 = "Request \'save statistics\' received";
        ((api.F2.n) o0).info(o1);
        o0 = ((api.n.a) self).o;
        o1 = api.n.a$g.$allocate();
        ((api.n.a$g) o1).$init(self);
        o0 = api.p2.P.a(o0, o1);
        return o0;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.n.a.q;
        o1 = "Request \'save statistics\' received";
        ((api.F2.n) o0).info(o1);
        o0 = ((api.n.a) self).o;
        o1 = api.n.a$h.$allocate();
        ((api.n.a$h) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.n.a) self).g(arg1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.n.a.q;
                    o0 = "Cannot calculate battery usage";
                    ((api.F2.n) oA1).warn(o0);
                    return;
                case 2:
                    o0 = api.n.a.q;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Calculated battery usage: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(oA1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).info(o1);
                    o0 = ((api.n.a) self).a;
                    i1 = 48;
                    ((api.p1.a) o0).a(i1, oA1);
                    oA1 = ((api.n.a) self).d;
                    o0 = api.h3.b.$allocate();
                    o1 = api.o1.p.BatteryStatistics;
                    ((api.h3.b) o0).$init(o1);
                    o1 = api.h3.b.class;
                    o1 = api.kotlin.jvm.internal.G.b(o1);
                    ((api.p2.e) oA1).b(o1, o0);
                    return;
            }
        }
    }

    /** p(J)V */
    public static void p(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n.a) self).f;
        o0 = ((api.p2.M) o0).getBackground();
        o1 = api.n.a$i.$allocate();
        ((api.n.a$i) o1).$init(self);
        ((api.p2.O) o0).d(arg1, o1);
        return;
    }
}
