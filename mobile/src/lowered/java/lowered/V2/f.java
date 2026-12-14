package lowered.V2;

/** V2.f */
public final class f {
    /** Lj1/c; */
    public Object a;
    /** Lc1/n; */
    public Object b;
    /** Lh/d; */
    public Object c;
    /** LK/a; */
    public Object d;
    /** Lz1/d; */
    public Object e;
    /** LF5/f; */
    public Object f;
    /** Lg5/l; */
    public Object g;
    /** LC5/b; */
    public Object h;
    /** LW2/c; */
    public Object i;
    /** Lm3/L; */
    public Object j;

    /** <init>(LD1/h;Lj1/c;Lc1/n;Lh/d;LK/a;Lz1/d;LF5/f;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "companiesDataProvider";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.V2.f) self).a = arg2;
        ((api.V2.f) self).b = arg3;
        ((api.V2.f) self).c = arg4;
        ((api.V2.f) self).d = arg5;
        ((api.V2.f) self).e = arg6;
        ((api.V2.f) self).f = arg7;
        arg2 = api.g5.l.$allocate();
        ((api.g5.l) arg2).$init();
        ((api.V2.f) self).g = arg2;
        arg2 = api.C5.b.$allocate();
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        ((api.C5.b) arg2).$init(arg4, iA5, arg4);
        ((api.V2.f) self).h = arg2;
        arg2 = api.W2.c.$allocate();
        arg1 = ((api.D1.h) arg1).I();
        arg3 = ((api.c1.n) arg3).G();
        ((api.W2.c) arg2).$init(arg1, arg3);
        ((api.V2.f) self).i = arg2;
        arg1 = "company-statistics";
        arg1 = ((api.m3.N) arg8).b(arg1);
        ((api.V2.f) self).j = arg1;
        return;
    }

    /** a(LV2/f;)Lh/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.V2.f) arg1).c;
        return arg1;
    }

    /** b(LV2/f;)LW2/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.V2.f) arg1).i;
        return arg1;
    }

    /** c(LV2/f;)Lz1/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.V2.f) arg1).e;
        return arg1;
    }

    /** d(LV2/f;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object d(Object arg1, Object arg2, long arg3) throws Throwable {
        arg1 = ((api.V2.f) arg1).i(arg2, arg3);
        return arg1;
    }

    /** e(LV2/f;)LC5/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.V2.f) arg1).h;
        return arg1;
    }

    /** f(LV2/f;)LF5/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.V2.f) arg1).f;
        return arg1;
    }

    /** g(LV2/f;)Lc1/n; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.V2.f) arg1).b;
        return arg1;
    }

    /** h(LV2/f;)Lj1/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.V2.f) arg1).a;
        return arg1;
    }

    /** i(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object i(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.f$g.a;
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

    /** j()Lg5/l; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.f) self).g;
        return o0;
    }

    /** k(Lt1/c;Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "company";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.V2.f) self).d;
        o1 = ((api.t1.c) arg1).e();
        o2 = ((api.V2.f) self).i;
        arg1 = ((api.t1.c) arg1).f();
        arg1 = ((api.W2.c) o2).g(arg1);
        ((api.K.a) o0).f(o1, arg1, arg2);
        return;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.V2.f) self).j;
        o1 = api.V2.f$h.$allocate();
        ((api.V2.f$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void m(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.V2.f) self).d;
        ((api.K.a) o0).f(arg1, arg2, arg3);
        return;
    }

    /** n(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "period";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.V2.f) self).j;
        o1 = api.V2.f$i.$allocate();
        ((api.V2.f$i) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "networkType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.V2.f) self).j;
        o1 = api.V2.f$j.$allocate();
        ((api.V2.f$j) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sortedBy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.V2.f) self).j;
        o1 = api.V2.f$k.$allocate();
        ((api.V2.f$k) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sortedBy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.V2.f) self).j;
        o1 = api.V2.f$l.$allocate();
        ((api.V2.f$l) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
