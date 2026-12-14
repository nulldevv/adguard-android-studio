package lowered.V2;

/** V2.n */
public final class n {
    /** Lj1/c; */
    public Object a;
    /** Lc1/n; */
    public Object b;
    /** Lh/d; */
    public Object c;
    /** LK/a; */
    public Object d;
    /** Lg5/l; */
    public Object e;
    /** LC5/b; */
    public Object f;
    /** Lm3/L; */
    public Object g;

    /** <init>(Lj1/c;Lc1/n;Lh/d;LK/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.V2.n) self).a = arg1;
        ((api.V2.n) self).b = arg2;
        ((api.V2.n) self).c = arg3;
        ((api.V2.n) self).d = arg4;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.V2.n) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.V2.n) self).f = arg1;
        arg1 = "subdomain-statistics";
        arg1 = ((api.m3.N) arg5).b(arg1);
        ((api.V2.n) self).g = arg1;
        return;
    }

    /** a(LV2/n;)Lh/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.V2.n) arg1).c;
        return arg1;
    }

    /** b(LV2/n;)LC5/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.V2.n) arg1).f;
        return arg1;
    }

    /** c(LV2/n;)Lc1/n; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.V2.n) arg1).b;
        return arg1;
    }

    /** d(LV2/n;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object d(Object arg1, Object arg2, long arg3) throws Throwable {
        arg1 = ((api.V2.n) arg1).g(arg2, arg3);
        return arg1;
    }

    /** e(LV2/n;)Lj1/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.V2.n) arg1).a;
        return arg1;
    }

    /** g(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object g(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.n$g.a;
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

    /** f()Lg5/l; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n) self).e;
        return o0;
    }

    /** h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "subdomain";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.V2.n) self).g;
        o1 = api.V2.n$h.$allocate();
        ((api.V2.n$h) o1).$init(self, arg3, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** i(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.V2.n) self).d;
        ((api.K.a) o0).f(arg1, arg2, arg3);
        return;
    }

    /** j(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void j(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "period";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "subdomain";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = ((api.V2.n) self).g;
        o7 = api.V2.n$i.$allocate();
        o1 = o7;
        o2 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.V2.n$i) o1).$init(o2, o3, o4, o5, o6);
        ((api.m3.P) o0).d(o7);
        return;
    }
}
