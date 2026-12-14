package lowered.p;

/** p.a */
public final class a {
    /** Lp/a$d; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** LA1/a; */
    public Object a;
    /** Lcom/adguard/android/management/ApplicationLifecycleManager; */
    public Object b;
    /** LF3/e; */
    public Object c;
    /** Lm3/e; */
    public Object d;
    /** LQ3/d; */
    public Object e;
    /** Lm3/N; */
    public Object f;
    /** Lq/a; */
    public Object g;
    public long h;
    /** Landroid/os/health/SystemHealthManager; */
    public Object i;
    public long j;
    public long k;
    public int l;
    public int m;
    public double n;
    /** Lm3/L; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p.a$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p.a$d) o0).$init(o1);
        api.p.a.p = o0;
        o0 = api.C3.q.a;
        o1 = api.p.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.p.a.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LA1/a;Lcom/adguard/android/management/ApplicationLifecycleManager;LF3/e;Lm3/e;LQ3/d;Lm3/N;)V */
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "storage";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "applicationLifecycleManager";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "connectivityManager";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "bus";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    o0 = "httpDataUsageMonitor";
                    api.kotlin.jvm.internal.p.g(arg6, o0);
                    o0 = "threading";
                    api.kotlin.jvm.internal.p.g(arg7, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.p.a) self).a = arg2;
                    ((api.p.a) self).b = arg3;
                    ((api.p.a) self).c = arg4;
                    ((api.p.a) self).d = arg5;
                    ((api.p.a) self).e = arg6;
                    ((api.p.a) self).f = arg7;
                    iA2 = api.android.system.OsConstants._SC_CLK_TCK;
                    lA2 = api.android.system.Os.sysconf(iA2);
                    ((api.p.a) self).h = lA2;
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
                    ((api.p.a) self).i = arg4;
                    lA2 = Double.doubleToRawLongBits((double) lA2);
                    l0 = 4652007308841189376L;
                    lA2 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA2) / Double.longBitsToDouble(l0));
                    ((api.p.a) self).n = Double.longBitsToDouble(lA2);
                    arg2 = "battery-manager";
                    arg2 = ((api.m3.N) arg7).b(arg2);
                    ((api.p.a) self).o = arg2;
                    o5 = api.p.a$a.$allocate();
                    ((api.p.a$a) o5).$init(self);
                    arg2 = api.com.adguard.android.management.ApplicationLifecycleManager$b.class;
                    o1 = api.kotlin.jvm.internal.H.b(arg2);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = 1;
                    o0 = arg5;
                    ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
                case 4:
                    try {
                        arg2 = api.android.content.res.Resources.getSystem();
                        arg3 = "power_profile";
                        arg4 = "xml";
                        arg5 = "android";
                        iA2 = ((api.android.content.res.Resources) arg2).getIdentifier(arg3, arg4, arg5);
                        arg3 = api.q.c.$allocate();
                        ((api.q.c) arg3).$init(arg1, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.p.a.q;
                    arg2 = "Failed to create PowerProfileProxy, using fallback instead";
                    ((api.C3.n) arg1).warn(arg2);
                    arg3 = api.q.b.$allocate();
                    ((api.q.b) arg3).$init();
                case 7:
                    ((api.p.a) self).g = arg3;
                    ((api.p.a) self).q();
                    arg1 = ((api.p.a) self).f;
                    arg1 = ((api.m3.N) arg1).getBackground();
                    arg2 = api.p.a$b.$allocate();
                    ((api.p.a$b) arg2).$init(self);
                    lA3 = 600000L;
                    ((api.m3.P) arg1).a(lA3, arg2);
                    return;
            }
        }
    }

    /** a(Lp/a;)Lcom/adguard/android/management/ApplicationLifecycleManager; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.p.a) arg1).b;
        return arg1;
    }

    /** b(Lp/a;Ljava/util/Date;Ljava/util/Date;)Lp/b; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.p.a) arg1).l(arg2, arg3);
        return arg1;
    }

    /** c(Lp/a;)Lm3/e; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.p.a) arg1).d;
        return arg1;
    }

    /** d(Lp/a;Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.p.a) arg1).r(arg2);
        return;
    }

    /** e(Lp/a;J)V */
    public static void e(Object arg1, long arg2) throws Throwable {
        ((api.p.a) arg1).u(arg2);
        return;
    }

    /** f(Lp/a;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.p.a) arg1).y(arg2);
        return;
    }

    /** g(Lp/a;J)V */
    public static void g(Object arg1, long arg2) throws Throwable {
        ((api.p.a) arg1).z(arg2);
        return;
    }

    /** A(JJJJ)D */
    public static double A(Object self, long arg1, long arg2, long arg3, long arg4) throws Throwable {
        Object o0 = null;
        int i2 = 0, iA5 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        o0 = ((api.p.a) self).g;
        l0 = Double.doubleToRawLongBits(((api.q.a) o0).b());
        arg1 = Double.doubleToRawLongBits((double) arg1);
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) * Double.longBitsToDouble(l0));
        i2 = 3600;
        l2 = Double.doubleToRawLongBits((double) i2);
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) / Double.longBitsToDouble(l2));
        l4 = 0L;
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) + Double.longBitsToDouble(l4));
        arg2 = Double.doubleToRawLongBits((double) arg2);
        arg2 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg2) * Double.longBitsToDouble(l0));
        arg2 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg2) / Double.longBitsToDouble(l2));
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) + Double.longBitsToDouble(arg2));
        arg2 = Double.doubleToRawLongBits((double) arg3);
        arg3 = Double.doubleToRawLongBits(((api.p.a) self).n());
        arg2 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg2) * Double.longBitsToDouble(arg3));
        iA5 = 500;
        arg3 = Double.doubleToRawLongBits((double) iA5);
        arg2 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg2) / Double.longBitsToDouble(arg3));
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) + Double.longBitsToDouble(arg2));
        arg2 = Double.doubleToRawLongBits((double) arg4);
        arg4 = Double.doubleToRawLongBits(((api.p.a) self).p());
        arg2 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg2) * Double.longBitsToDouble(arg4));
        arg2 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg2) / Double.longBitsToDouble(arg3));
        arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) + Double.longBitsToDouble(arg2));
        return Double.longBitsToDouble(arg1);
    }

    /** h(Lp/c;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.p.a.q;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.p.a) self).i;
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
                    ((api.C3.n) o0).error(o3, o2);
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
                    l2 = Double.doubleToRawLongBits(((api.p.a) self).n);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    ((api.p.c) arg1).i(l0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** i(Lp/c;Lp/b;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p.c) arg1).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.p.b) arg2).j();
                    l2 = ((api.p.c) arg1).c();
                    l0 = l0 + l2;
                    ((api.p.b) arg2).v(l0);
                    l0 = ((api.p.b) arg2).d();
                    l2 = ((api.p.c) arg1).b();
                    l0 = l0 + l2;
                    ((api.p.b) arg2).p(l0);
                    block = 3; continue;
                case 2:
                    l0 = ((api.p.b) arg2).g();
                    l2 = ((api.p.c) arg1).c();
                    l0 = l0 + l2;
                    ((api.p.b) arg2).s(l0);
                    l0 = ((api.p.b) arg2).a();
                    l2 = ((api.p.c) arg1).b();
                    l0 = l0 + l2;
                    ((api.p.b) arg2).m(l0);
                case 3:
                    l0 = ((api.p.b) arg2).f();
                    l2 = ((api.p.c) arg1).e();
                    l0 = l0 + l2;
                    ((api.p.b) arg2).r(l0);
                    l0 = ((api.p.b) arg2).l();
                    l2 = ((api.p.c) arg1).g();
                    l0 = l0 + l2;
                    ((api.p.b) arg2).x(l0);
                    return;
            }
        }
    }

    /** j(Z)Lp/c; */
    public static Object j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i14 = 0, i16 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o15 = api.p.c.$allocate();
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
                    ((api.p.c) o1).$init(i2, i3, l4, l6, l8, l10, l12, i14, o15);
                    i1 = arg1;
                    ((api.p.c) o0).j(i1);
                    i1 = api.android.os.Process.myPid();
                    ((api.p.c) o0).l(i1);
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.p.c) o0).m(l1);
                    o1 = o0;
                    o0 = self;
                    i2 = ((api.p.a) o0).h(o1);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    return o1;
                case 2:
                    l2 = ((api.p.c) o1).c();
                    l4 = ((api.p.a) o0).j;
                    i2 = Long.compare(l2, l4);
                    if (i2 >= 0) { block = 4; continue; }
                case 3:
                    l2 = ((api.p.c) o1).c();
                    ((api.p.a) o0).j = l2;
                    l2 = ((api.p.c) o1).b();
                    ((api.p.a) o0).k = l2;
                case 4:
                    l2 = ((api.p.a) o0).j;
                    l4 = 0L;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    l2 = ((api.p.c) o1).c();
                    ((api.p.a) o0).j = l2;
                case 6:
                    l2 = ((api.p.a) o0).k;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    l2 = ((api.p.c) o1).b();
                    ((api.p.a) o0).k = l2;
                case 8:
                    l2 = ((api.p.c) o1).c();
                    l4 = ((api.p.a) o0).j;
                    l2 = l2 - l4;
                    ((api.p.c) o1).i(l2);
                    l2 = ((api.p.c) o1).b();
                    l4 = ((api.p.a) o0).k;
                    l2 = l2 - l4;
                    ((api.p.c) o1).h(l2);
                    i2 = ((api.p.a) o0).m;
                    l2 = (long) i2;
                    ((api.p.c) o1).n(l2);
                    i2 = ((api.p.a) o0).l;
                    l2 = (long) i2;
                    ((api.p.c) o1).k(l2);
                    i2 = 0;
                    o2 = null;
                    ((api.p.a) o0).m = i2;
                    ((api.p.a) o0).l = i2;
                    l2 = ((api.p.a) o0).j;
                    l4 = ((api.p.c) o1).c();
                    l2 = l2 + l4;
                    ((api.p.a) o0).j = l2;
                    l2 = ((api.p.a) o0).k;
                    l4 = ((api.p.c) o1).b();
                    l2 = l2 + l4;
                    ((api.p.a) o0).k = l2;
                    return o1;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p.a) self).a;
        ((api.A1.a) o0).b();
        o0 = ((api.p.a) self).d;
        o1 = api.e4.b.$allocate();
        o2 = api.z1.p.BatteryStatistics;
        ((api.e4.b) o1).$init(o2);
        o2 = api.e4.b.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        ((api.m3.e) o0).a(o2, o1);
        return;
    }

    /** l(Ljava/util/Date;Ljava/util/Date;)Lp/b; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o9 = null, o10 = null, o36 = null;
        int i1 = 0, i2 = 0, i35 = 0, i36 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o7 = api.p.b.$allocate();
                    o10 = o7;
                    i35 = 4095;
                    i36 = 0;
                    o36 = null;
                    l11 = 0L;
                    l13 = 0L;
                    l15 = 0L;
                    l17 = 0L;
                    l19 = 0L;
                    l21 = 0L;
                    l23 = 0L;
                    l25 = 0L;
                    l27 = 0L;
                    l29 = 0L;
                    l31 = 0L;
                    l33 = 0L;
                    ((api.p.b) o10).$init(l11, l13, l15, l17, l19, l21, l23, l25, l27, l29, Double.longBitsToDouble(l31), Double.longBitsToDouble(l33), i35, o36);
                    o0 = ((api.p.a) self).o();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.p.c.class);
                    l2 = ((api.java.util.Date) arg1).getTime();
                    l4 = ((api.java.util.Date) arg2).getTime();
                    l10 = ((api.p.c) o1).f();
                    i2 = Long.compare(l2, l10);
                    if (i2 > 0) { block = 1; continue; }
                case 3:
                    i2 = Long.compare(l10, l4);
                    if (i2 >= 0) { block = 1; continue; }
                case 4:
                    ((api.p.a) o9).i(o1, o7);
                    block = 1; continue;
                case 5:
                    l0 = ((api.p.b) o7).g();
                    l2 = ((api.p.a) o9).h;
                    l1 = l0 / l2;
                    l3 = ((api.p.b) o7).a();
                    l5 = ((api.p.a) o9).h;
                    l10 = l3 / l5;
                    l3 = ((api.p.b) o7).j();
                    l5 = ((api.p.a) o9).h;
                    l3 = l3 / l5;
                    l5 = ((api.p.b) o7).e();
                    l12 = ((api.p.a) o9).h;
                    l12 = l5 / l12;
                    ((api.p.b) o7).t(l1);
                    ((api.p.b) o7).n(l10);
                    ((api.p.b) o7).w(l3);
                    ((api.p.b) o7).q(l12);
                    l5 = ((api.p.b) o7).f();
                    l14 = ((api.p.b) o7).l();
                    o0 = self;
                    o9 = o7;
                    l7 = l14;
                    l0 = Double.doubleToRawLongBits(((api.p.a) o0).A(l1, l3, l5, l7));
                    ((api.p.b) o9).u(Double.longBitsToDouble(l0));
                    l5 = 0L;
                    l7 = 0L;
                    o0 = self;
                    l1 = l10;
                    l3 = l12;
                    l0 = Double.doubleToRawLongBits(((api.p.a) o0).A(l1, l3, l5, l7));
                    ((api.p.b) o9).o(Double.longBitsToDouble(l0));
                    return o9;
            }
        }
    }

    /** m()D */
    public static double m(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.p.a) self).g;
        l0 = Double.doubleToRawLongBits(((api.q.a) o0).a());
        return Double.longBitsToDouble(l0);
    }

    /** n()D */
    public static double n(Object self) throws Throwable {
        Object o0 = null;
        int i2 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        o0 = ((api.p.a) self).g;
        l0 = Double.doubleToRawLongBits(((api.q.a) o0).d());
        i2 = 3600;
        l2 = Double.doubleToRawLongBits((double) i2);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        l4 = 200000L;
        l4 = Double.doubleToRawLongBits((double) l4);
        i6 = 8;
        l6 = Double.doubleToRawLongBits((double) i6);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        i6 = 2048;
        l6 = Double.doubleToRawLongBits((double) i6);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** o()Ljava/util/List; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p.a) self).a;
                    o0 = ((api.A1.a) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** p()D */
    public static double p(Object self) throws Throwable {
        Object o0 = null;
        int i2 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        o0 = ((api.p.a) self).g;
        l0 = Double.doubleToRawLongBits(((api.q.a) o0).c());
        i2 = 3600;
        l2 = Double.doubleToRawLongBits((double) i2);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        l4 = 1000000L;
        l4 = Double.doubleToRawLongBits((double) l4);
        i6 = 8;
        l6 = Double.doubleToRawLongBits((double) i6);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        i6 = 2048;
        l6 = Double.doubleToRawLongBits((double) i6);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.p.a) self).e;
        o1 = api.p.a$f.$allocate();
        ((api.p.a$f) o1).$init(self);
        ((api.Q3.d) o0).a(o1);
        return;
    }

    /** r(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.p.a) self).o;
        o1 = api.p.a$g.$allocate();
        ((api.p.a$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** s(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.com.adguard.corelibs.proxy.BrowserApiRequestEvent) arg1).getRemoteBytesSent();
                    l0 = (long) i0;
                    i2 = ((api.com.adguard.corelibs.proxy.BrowserApiRequestEvent) arg1).getRemoteBytesReceived();
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    ((api.p.a) self).u(l0);
                case 2:
                    l2 = 512000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o0 = api.p.a.q;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Bytes count is too huge, most likely this is a bug: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).error(arg1);
                case 4:
                    return;
            }
        }
    }

    /** t(LL5/l;)Lp/b; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L, l2 = 0L;
        o0 = "timeRange";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.util.Date.$allocate();
        l1 = ((api.L5.l) arg1).c();
        ((api.java.util.Date) o0).$init(l1);
        o1 = api.java.util.Date.$allocate();
        l2 = ((api.L5.l) arg1).e();
        ((api.java.util.Date) o1).$init(l2);
        arg1 = ((api.p.a) self).l(o0, o1);
        return arg1;
    }

    /** u(J)V */
    public static void u(Object self, long arg1) throws Throwable {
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
                        o0 = ((api.p.a) self).c;
                        o0 = ((api.F3.e) o0).a();
                        o0 = ((api.F3.f) o0).b();
                        o1 = api.p.a$e.a;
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
                        i0 = ((api.p.a) self).m;
                        iA1 = (int) arg1;
                        i0 = i0 + iA1;
                        ((api.p.a) self).m = i0;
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
                        i0 = ((api.p.a) self).l;
                        iA1 = (int) arg1;
                        i0 = i0 + iA1;
                        ((api.p.a) self).l = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        iA1 = ((api.p.a) self).m;
                        iA2 = 0x7d000;
                        if (iA1 > iA2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.p.a) self).l;
                        if (iA1 <= iA2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.p.a) self).x();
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

    /** v(Ljava/util/Date;Ljava/util/Date;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "startTime";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "endTime";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.p.a) self).o;
        o1 = api.p.a$h.$allocate();
        ((api.p.a$h) o1).$init(arg2, self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** w()Lm3/s; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p.a.q;
        o1 = "Request \'save statistics\' received";
        ((api.C3.n) o0).info(o1);
        o0 = ((api.p.a) self).o;
        o1 = api.p.a$i.$allocate();
        ((api.p.a$i) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        return o0;
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p.a.q;
        o1 = "Request \'save statistics\' received";
        ((api.C3.n) o0).info(o1);
        o0 = ((api.p.a) self).o;
        o1 = api.p.a$j.$allocate();
        ((api.p.a$j) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.p.a) self).j(arg1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.p.a.q;
                    o0 = "Cannot calculate battery usage";
                    ((api.C3.n) oA1).warn(o0);
                    return;
                case 2:
                    o0 = api.p.a.q;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Calculated battery usage: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(oA1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).info(o1);
                    o0 = ((api.p.a) self).a;
                    i1 = 48;
                    ((api.A1.a) o0).c(i1, oA1);
                    oA1 = ((api.p.a) self).d;
                    o0 = api.e4.b.$allocate();
                    o1 = api.z1.p.BatteryStatistics;
                    ((api.e4.b) o0).$init(o1);
                    o1 = api.e4.b.class;
                    o1 = api.kotlin.jvm.internal.H.b(o1);
                    ((api.m3.e) oA1).a(o1, o0);
                    return;
            }
        }
    }

    /** z(J)V */
    public static void z(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.p.a) self).f;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.p.a$k.$allocate();
        ((api.p.a$k) o1).$init(self);
        ((api.m3.P) o0).a(arg1, o1);
        return;
    }
}
