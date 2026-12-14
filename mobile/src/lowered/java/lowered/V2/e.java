package lowered.V2;

/** V2.e */
public final class e {
    /** LV2/e$g; */
    public static Object m;
    /** LC3/n; */
    public static Object n;
    /** Landroid/content/Context; */
    public Object a;
    /** Lj1/c; */
    public Object b;
    /** Lc1/n; */
    public Object c;
    /** Lh/d; */
    public Object d;
    /** LK/a; */
    public Object e;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object f;
    /** LJ/i; */
    public Object g;
    /** LI0/d; */
    public Object h;
    /** LH/x; */
    public Object i;
    /** Lg5/l; */
    public Object j;
    /** LC5/b; */
    public Object k;
    /** Lm3/L; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.V2.e$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.V2.e$g) o0).$init(o1);
        api.V2.e.m = o0;
        o0 = api.C3.q.a;
        o1 = api.V2.e.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.V2.e.n = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lj1/c;Lc1/n;Lh/d;LK/a;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;LH/x;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.V2.e) self).a = arg1;
        ((api.V2.e) self).b = arg2;
        ((api.V2.e) self).c = arg3;
        ((api.V2.e) self).d = arg4;
        ((api.V2.e) self).e = arg5;
        ((api.V2.e) self).f = arg6;
        ((api.V2.e) self).g = arg7;
        ((api.V2.e) self).h = arg8;
        ((api.V2.e) self).i = arg9;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.V2.e) self).j = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.V2.e) self).k = arg1;
        arg1 = "application-statistics";
        arg1 = ((api.m3.N) arg10).b(arg1);
        ((api.V2.e) self).l = arg1;
        return;
    }

    /** a(LV2/e;I)LV2/e$a; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.V2.e) arg1).i(arg2);
        return arg1;
    }

    /** b(LV2/e;)Lh/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.V2.e) arg1).d;
        return arg1;
    }

    /** c(LV2/e;)LC5/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.V2.e) arg1).k;
        return arg1;
    }

    /** d(LV2/e;)Landroid/content/Context; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.V2.e) arg1).a;
        return arg1;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.V2.e.n;
        return o0;
    }

    /** f(LV2/e;)Lc1/n; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.V2.e) arg1).c;
        return arg1;
    }

    /** g(LV2/e;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object g(Object arg1, Object arg2, long arg3) throws Throwable {
        arg1 = ((api.V2.e) arg1).k(arg2, arg3);
        return arg1;
    }

    /** h(LV2/e;)Lj1/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.V2.e) arg1).b;
        return arg1;
    }

    /** i(I)LV2/e$a; */
    public static Object i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o12 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.e) self).f;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).C1();
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.F.a.class);
                    o1 = ((api.V2.e) self).g;
                    o1 = ((api.J.i) o1).m4();
                    o12 = api.V2.e$a.$allocate();
                    i2 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o3 = ((api.z1.m) o0).a();
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    block = 4; continue;
                case 3:
                    i3 = i2;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.F.a) o0).j();
                    i4 = i0;
                    block = 7; continue;
                case 6:
                    i4 = i2;
                case 7:
                    i0 = 0;
                    o0 = null;
                    i5 = ((api.J.h) o1).c(arg1, i0, i0);
                    o0 = ((api.V2.e) self).h;
                    i6 = ((api.I0.d) o0).S4(arg1);
                    o0 = ((api.V2.e) self).i;
                    i7 = ((api.H.x) o0).J8(arg1);
                    o0 = ((api.V2.e) self).i;
                    i8 = ((api.H.x) o0).N4(arg1);
                    o0 = ((api.V2.e) self).i;
                    i9 = ((api.H.x) o0).gb(arg1);
                    o0 = ((api.V2.e) self).i;
                    i10 = ((api.H.x) o0).R6(arg1);
                    o0 = ((api.V2.e) self).i;
                    i11 = ((api.H.x) o0).Z4(arg1);
                    o2 = o12;
                    ((api.V2.e$a) o2).$init(i3, i4, i5, i6, i7, i8, i9, i10, i11);
                    return o12;
            }
        }
    }

    /** j()Lg5/l; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e) self).j;
        return o0;
    }

    /** k(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object k(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.e$i.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    iA1 = 4;
                    if (i0 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = api.z7.k.$allocate();
                    l0 = api.java.lang.System.currentTimeMillis();
                    ((api.z7.k) arg1).$init(arg2, l0);
                    block = 7; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.g.e.b(arg1);
                    arg1 = ((api.L5.l) arg1).d();
                case 7:
                    return arg1;
            }
        }
    }

    /** l(Lc1/e;Lkotlin/jvm/functions/Function1;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "companyStatistic";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.V2.e) self).e;
        o1 = ((api.c1.e) arg1).c();
        o1 = ((api.t1.c) o1).e();
        arg1 = ((api.c1.e) arg1).d();
        ((api.K.a) o0).f(o1, arg1, arg2);
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.V2.e) self).l;
        o1 = api.V2.e$j.$allocate();
        ((api.V2.e$j) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "datePeriod";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.V2.e) self).l;
        o1 = api.V2.e$k.$allocate();
        ((api.V2.e$k) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
