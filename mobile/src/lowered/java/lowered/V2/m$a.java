package lowered.V2;

/** V2.m$a */
public final class m$a {
    /** LV2/m$h; */
    public Object a;
    /** Ljava/util/HashMap; */
    public Object b;
    /** Ljava/util/HashMap; */
    public Object c;
    /** Ljava/util/HashMap; */
    public Object d;
    /** LV2/m$b; */
    public Object e;
    /** Ljava/util/HashMap; */
    public Object f;
    /** Ljava/util/HashMap; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;
    /** LV2/m$d; */
    public Object i;
    /** Ljava/util/HashMap; */
    public Object j;
    /** Ljava/util/HashMap; */
    public Object k;
    /** LV2/m$f; */
    public Object l;
    /** Ljava/util/HashMap; */
    public Object m;
    /** Ljava/util/HashMap; */
    public Object n;
    /** Ljava/util/HashMap; */
    public Object o;
    /** Ljava/util/HashMap; */
    public Object p;
    /** Ljava/util/HashMap; */
    public Object q;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L;
        ((api.java.lang.Object) self).$init();
        o7 = api.V2.m$h.$allocate();
        l3 = 0L;
        l5 = 0L;
        l1 = 0L;
        o0 = o7;
        ((api.V2.m$h) o0).$init(l1, l3, l5);
        ((api.V2.m$a) self).a = o7;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).b = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).c = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).d = o0;
        o0 = api.V2.m$b.$allocate();
        l4 = 0L;
        l6 = 0L;
        l2 = 0L;
        o1 = o0;
        ((api.V2.m$b) o1).$init(l2, l4, l6);
        ((api.V2.m$a) self).e = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).f = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).g = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).h = o0;
        o0 = api.V2.m$d.$allocate();
        l1 = 0L;
        ((api.V2.m$d) o0).$init(l1, l1);
        ((api.V2.m$a) self).i = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).j = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).k = o0;
        o0 = api.V2.m$f.$allocate();
        l2 = 0L;
        o1 = o0;
        ((api.V2.m$f) o1).$init(l2, l4, l6);
        ((api.V2.m$a) self).l = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).m = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).n = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).o = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).p = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.m$a) self).q = o0;
        return;
    }

    /** a(Lcom/adguard/android/storage/DatePeriod;Lz7/k;Lz7/k;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;DLW2/c;Ljava/util/List;Ljava/util/Map;)LV2/m$j; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, double arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        long bits9 = Double.doubleToRawLongBits(arg9);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null, o23 = null, o24 = null;
        int i2 = 0, i4 = 0, i5 = 0, i7 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        long l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    o6 = arg7;
                    o3 = arg10;
                    o4 = "selectedDatePeriod";
                    o5 = arg1;
                    api.kotlin.jvm.internal.p.g(o5, o4);
                    o4 = "chartTimeRangeForRequests";
                    api.kotlin.jvm.internal.p.g(o1, o4);
                    o4 = "chartTimeRangeForDnsRequests";
                    api.kotlin.jvm.internal.p.g(o2, o4);
                    o4 = "selectedNetworkTypeForRequests";
                    o7 = arg4;
                    api.kotlin.jvm.internal.p.g(o7, o4);
                    o4 = "selectedNetworkTypeForDataUsage";
                    o8 = arg5;
                    api.kotlin.jvm.internal.p.g(o8, o4);
                    o4 = "selectedStatisticsSortedByForApplications";
                    o9 = arg6;
                    api.kotlin.jvm.internal.p.g(o9, o4);
                    o4 = "selectedStatisticsSortedByForCompanies";
                    api.kotlin.jvm.internal.p.g(o6, o4);
                    o4 = "selectedNetworkTypeForDns";
                    o10 = arg8;
                    api.kotlin.jvm.internal.p.g(o10, o4);
                    o4 = "assistant";
                    api.kotlin.jvm.internal.p.g(o3, o4);
                    o4 = "appStats";
                    o15 = arg11;
                    api.kotlin.jvm.internal.p.g(o15, o4);
                    o4 = "appCompanyStats";
                    o14 = arg12;
                    api.kotlin.jvm.internal.p.g(o14, o4);
                    o23 = api.V2.m$j.$allocate();
                    o11 = ((api.V2.m$a) o0).a;
                    o12 = api.V2.m$i.$allocate();
                    o4 = ((api.V2.m$a) o0).b;
                    o4 = ((api.java.util.HashMap) o4).values();
                    o13 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(o4, o13);
                    o5 = ((api.V2.m$a) o0).c;
                    o5 = ((api.java.util.HashMap) o5).values();
                    api.kotlin.jvm.internal.p.f(o5, o13);
                    o7 = ((api.V2.m$a) o0).d;
                    o7 = ((api.java.util.HashMap) o7).values();
                    api.kotlin.jvm.internal.p.f(o7, o13);
                    ((api.V2.m$i) o12).$init(o4, o5, o7, o1);
                    o7 = ((api.V2.m$a) o0).e;
                    o5 = api.V2.m$c.$allocate();
                    o4 = ((api.V2.m$a) o0).f;
                    o4 = ((api.java.util.HashMap) o4).values();
                    api.kotlin.jvm.internal.p.f(o4, o13);
                    o16 = o7;
                    o7 = ((api.V2.m$a) o0).g;
                    o7 = ((api.java.util.HashMap) o7).values();
                    api.kotlin.jvm.internal.p.f(o7, o13);
                    o8 = ((api.V2.m$a) o0).h;
                    o8 = ((api.java.util.HashMap) o8).values();
                    api.kotlin.jvm.internal.p.f(o8, o13);
                    ((api.V2.m$c) o5).$init(o4, o7, o8, o1);
                    o8 = ((api.V2.m$a) o0).i;
                    o7 = api.V2.m$e.$allocate();
                    o1 = ((api.V2.m$a) o0).j;
                    o1 = ((api.java.util.HashMap) o1).values();
                    api.kotlin.jvm.internal.p.f(o1, o13);
                    o4 = ((api.V2.m$a) o0).k;
                    o4 = ((api.java.util.HashMap) o4).values();
                    api.kotlin.jvm.internal.p.f(o4, o13);
                    ((api.V2.m$e) o7).$init(o1, o4, o2);
                    o4 = ((api.V2.m$a) o0).l;
                    o1 = api.V2.m$g.$allocate();
                    o17 = o4;
                    o4 = ((api.V2.m$a) o0).m;
                    o4 = ((api.java.util.HashMap) o4).values();
                    api.kotlin.jvm.internal.p.f(o4, o13);
                    o18 = o5;
                    o5 = ((api.V2.m$a) o0).n;
                    o5 = ((api.java.util.HashMap) o5).values();
                    api.kotlin.jvm.internal.p.f(o5, o13);
                    arg2 = o7;
                    o7 = ((api.V2.m$a) o0).o;
                    o7 = ((api.java.util.HashMap) o7).values();
                    api.kotlin.jvm.internal.p.f(o7, o13);
                    ((api.V2.m$g) o1).$init(o4, o5, o7, o2);
                    o2 = ((api.V2.m$a) o0).p;
                    i2 = ((api.java.util.HashMap) o2).size();
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    i7 = 3;
                    if (i2 <= i7) { block = 2; continue; }
                case 1:
                    i19 = i5;
                    block = 3; continue;
                case 2:
                    i19 = i4;
                case 3:
                    o2 = ((api.V2.m$a) o0).q;
                    o20 = ((api.V2.m$a) o0).t(o3, o2, o6);
                    o2 = ((api.V2.m$a) o0).q;
                    i2 = ((api.java.util.HashMap) o2).size();
                    o22 = o1;
                    if (i2 <= i7) { block = 5; continue; }
                case 4:
                    i21 = i5;
                    block = 6; continue;
                case 5:
                    i21 = i4;
                case 6:
                    o1 = o23;
                    o2 = arg1;
                    o3 = arg4;
                    o4 = arg5;
                    o13 = o18;
                    o5 = arg6;
                    o6 = arg7;
                    o18 = arg2;
                    o7 = arg8;
                    o24 = o8;
                    o8 = o11;
                    o9 = o12;
                    o10 = o16;
                    o11 = o13;
                    o12 = o24;
                    o13 = o18;
                    o14 = o17;
                    o15 = o22;
                    o16 = arg11;
                    o17 = arg12;
                    i18 = i19;
                    o19 = o20;
                    i20 = i21;
                    l21 = bits9;
                    ((api.V2.m$j) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, i18, o19, i20, Double.longBitsToDouble(l21));
                    return o23;
            }
        }
    }

    /** b(LW2/c;Ljava/util/HashMap;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o9 = null;
        int iA2 = 0, iA3 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "assistant";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "bundleForAppStatisticsData";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "selected";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    arg2 = ((api.java.util.HashMap) arg2).values();
                    o0 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = ((api.W2.c) arg1).i(arg2, arg3);
                    iA2 = 3;
                    arg1 = api.f7.q.U0(arg1, iA2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(arg1, iA3);
                    ((api.java.util.ArrayList) arg2).$init(iA3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.W2.a.class);
                    o9 = api.W2.b.$allocate();
                    o0 = ((api.W2.a) arg3).b();
                    o1 = ((api.h.d$d) o0).b();
                    o0 = ((api.W2.a) arg3).b();
                    o2 = ((api.h.d$d) o0).a();
                    l3 = ((api.W2.a) arg3).a();
                    l5 = ((api.W2.a) arg3).d();
                    l7 = ((api.W2.a) arg3).c();
                    o0 = o9;
                    ((api.W2.b) o0).$init(o1, o2, l3, l5, l7);
                    ((api.java.util.Collection) arg2).add(o9);
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** c()Ljava/util/HashMap; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).p;
        return o0;
    }

    /** d()Ljava/util/HashMap; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).q;
        return o0;
    }

    /** e()LV2/m$b; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).e;
        return o0;
    }

    /** f()LV2/m$d; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).i;
        return o0;
    }

    /** g()LV2/m$f; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).l;
        return o0;
    }

    /** h()LV2/m$h; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).a;
        return o0;
    }

    /** i()Ljava/util/HashMap; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).h;
        return o0;
    }

    /** j()Ljava/util/HashMap; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).f;
        return o0;
    }

    /** k()Ljava/util/HashMap; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).g;
        return o0;
    }

    /** l()Ljava/util/HashMap; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).j;
        return o0;
    }

    /** m()Ljava/util/HashMap; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).k;
        return o0;
    }

    /** n()Ljava/util/HashMap; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).o;
        return o0;
    }

    /** o()Ljava/util/HashMap; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).m;
        return o0;
    }

    /** p()Ljava/util/HashMap; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).n;
        return o0;
    }

    /** q()Ljava/util/HashMap; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).b;
        return o0;
    }

    /** r()Ljava/util/HashMap; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).c;
        return o0;
    }

    /** s()Ljava/util/HashMap; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m$a) self).d;
        return o0;
    }

    /** t(LW2/c;Ljava/util/HashMap;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object t(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int iA2 = 0, iA3 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.HashMap) arg2).values();
                    o0 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = ((api.W2.c) arg1).j(arg2, arg3);
                    iA2 = 3;
                    arg1 = api.f7.q.U0(arg1, iA2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(arg1, iA3);
                    ((api.java.util.ArrayList) arg2).$init(iA3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.W2.g.class);
                    o10 = api.W2.e.$allocate();
                    o1 = ((api.W2.g) arg3).e();
                    o2 = ((api.W2.g) arg3).c();
                    o3 = ((api.W2.g) arg3).d();
                    l4 = ((api.W2.g) arg3).a();
                    l6 = ((api.W2.g) arg3).b();
                    l8 = ((api.W2.g) arg3).f();
                    o0 = o10;
                    ((api.W2.e) o0).$init(o1, o2, o3, l4, l6, l8);
                    ((api.java.util.Collection) arg2).add(o10);
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }
}
