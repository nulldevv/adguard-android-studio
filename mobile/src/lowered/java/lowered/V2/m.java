package lowered.V2;

/** V2.m */
public final class m {
    /** Lc1/n; */
    public Object b;
    /** Lj1/c; */
    public Object c;
    /** Lh/d; */
    public Object d;
    /** LK/a; */
    public Object e;
    /** Lp/a; */
    public Object f;
    /** LG/n; */
    public Object g;
    /** Lg5/l; */
    public Object h;
    /** LC5/b; */
    public Object i;
    /** LW2/c; */
    public Object j;
    /** Lm3/L; */
    public Object k;

    /** <init>(Lc1/n;LD1/h;Lj1/c;Lh/d;LK/a;Lp/a;LG/n;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0;
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "batteryManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.M5.a) self).$init(arg8);
        ((api.V2.m) self).b = arg1;
        ((api.V2.m) self).c = arg3;
        ((api.V2.m) self).d = arg4;
        ((api.V2.m) self).e = arg5;
        ((api.V2.m) self).f = arg6;
        ((api.V2.m) self).g = arg7;
        arg3 = api.g5.l.$allocate();
        ((api.g5.l) arg3).$init();
        ((api.V2.m) self).h = arg3;
        arg3 = api.C5.b.$allocate();
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        ((api.C5.b) arg3).$init(arg4, iA5, arg4);
        ((api.V2.m) self).i = arg3;
        arg3 = api.W2.c.$allocate();
        arg2 = ((api.D1.h) arg2).I();
        arg1 = ((api.c1.n) arg1).G();
        ((api.W2.c) arg3).$init(arg2, arg1);
        ((api.V2.m) self).j = arg3;
        arg1 = "statistics";
        arg1 = ((api.m3.N) arg9).b(arg1);
        ((api.V2.m) self).k = arg1;
        return;
    }

    /** c(LV2/m;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;D)LV2/m$j; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, double arg11) throws Throwable {
        long bits10 = Double.doubleToRawLongBits(arg11);
        arg1 = ((api.V2.m) arg1).k(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, Double.longBitsToDouble(bits10));
        return arg1;
    }

    /** d(LV2/m;)Lp/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.V2.m) arg1).f;
        return arg1;
    }

    /** e(LV2/m;)LC5/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.V2.m) arg1).i;
        return arg1;
    }

    /** f(LV2/m;)LG/n; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.V2.m) arg1).g;
        return arg1;
    }

    /** g(LV2/m;)Lc1/n; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.V2.m) arg1).b;
        return arg1;
    }

    /** h(LV2/m;)Lj1/c; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.V2.m) arg1).c;
        return arg1;
    }

    /** i(LV2/m;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Z */
    public static int i(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.V2.m) arg1).o(arg2, arg3);
        return iA0;
    }

    /** m(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k; */
    public static Object m(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.m$k.a;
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

    /** A(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "statisticsSortedBy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.V2.m) self).k;
        o1 = api.V2.m$z.$allocate();
        ((api.V2.m$z) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** B(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "statisticsSortedBy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.V2.m) self).k;
        o1 = api.V2.m$A.$allocate();
        ((api.V2.m$A) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** C(Lh1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void C(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.V2.m) self).k;
        o1 = api.V2.m$l.$allocate();
        ((api.V2.m$l) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;D)LV2/m$j; */
    public static Object k(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, double arg10) throws Throwable {
        long bits10 = Double.doubleToRawLongBits(arg10);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o2 = arg4;
                    o9 = arg9;
                    o1 = api.V2.m$a.$allocate();
                    ((api.V2.m$a) o1).$init();
                    o3 = ((api.V2.m) o0).d;
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.h.d) o3).a(i4);
                    o4 = api.C5.a.$allocate();
                    l5 = api.java.lang.System.currentTimeMillis();
                    o5 = api.java.lang.Long.valueOf(l5);
                    ((api.C5.a) o4).$init(o5);
                    o5 = api.C5.a.$allocate();
                    l6 = api.java.lang.System.currentTimeMillis();
                    o6 = api.java.lang.Long.valueOf(l6);
                    ((api.C5.a) o5).$init(o6);
                    o6 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 3; continue; }
                case 2:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.h1.a.class);
                    o8 = arg5;
                    ((api.V2.m) o0).s(o7, o8, o1);
                    o10 = arg6;
                    ((api.V2.m) o0).p(o7, o10, o1);
                    ((api.V2.m) o0).q(o7, o9, o1);
                    ((api.V2.m) o0).r(o7, o9, o1);
                    ((api.V2.m) o0).t(o7, o4, o5);
                    block = 1; continue;
                case 3:
                    o8 = arg5;
                    o10 = arg6;
                    o6 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.c1.a.class);
                    o11 = ((api.V2.m) o0).j;
                    o12 = ((api.V2.m$a) o1).c();
                    ((api.W2.c) o11).b(o12, o7, o3);
                    block = 4; continue;
                case 6:
                    o3 = ((api.java.lang.Iterable) arg3).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.b.class);
                    o7 = ((api.V2.m) o0).j;
                    o11 = ((api.V2.m$a) o1).d();
                    ((api.W2.c) o7).c(o11, o6);
                    block = 7; continue;
                case 9:
                    o3 = ((api.C5.a) o4).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) o3).longValue();
                    o3 = ((api.V2.m) o0).m(o2, l3);
                    o4 = ((api.C5.a) o5).a();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    l4 = ((api.java.lang.Number) o4).longValue();
                    o4 = ((api.V2.m) o0).m(o2, l4);
                    o5 = ((api.V2.m) o0).j;
                    o6 = ((api.V2.m$a) o1).c();
                    o7 = arg7;
                    o13 = ((api.V2.m$a) o1).b(o5, o6, o7);
                    i5 = 10;
                    i5 = api.f7.q.x(o13, i5);
                    i5 = api.f7.L.d(i5);
                    i6 = 16;
                    i5 = api.z7.l.c(i5, i6);
                    o14 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o14).$init(i5);
                    o5 = ((api.java.lang.Iterable) o13).iterator();
                case 10:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.W2.b.class);
                    o11 = ((api.W2.b) o6).d();
                    o6 = ((api.W2.b) o6).d();
                    o12 = arg8;
                    o6 = ((api.V2.m) o0).n(o2, o6, o12);
                    o6 = api.e7.t.a(o11, o6);
                    o11 = ((api.e7.n) o6).c();
                    o6 = ((api.e7.n) o6).d();
                    ((api.java.util.Map) o14).put(o11, o6);
                    block = 10; continue;
                case 12:
                    o12 = arg8;
                    o15 = ((api.V2.m) o0).j;
                    o2 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    l10 = bits10;
                    o12 = o15;
                    o1 = ((api.V2.m$a) o1).a(o2, o3, o4, o5, o6, o7, o8, o9, Double.longBitsToDouble(l10), o12, o13, o14);
                    return o1;
            }
        }
    }

    /** l()Lg5/l; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.m) self).h;
        return o0;
    }

    /** n(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object n(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i0 = 0, iA3 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.m) self).b;
                    arg1 = api.g.e.b(arg1);
                    arg1 = ((api.c1.n) o0).E(arg1, arg2);
                    arg2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.c1.b.class);
                    o1 = ((api.V2.m) self).j;
                    ((api.W2.c) o1).c(arg2, o0);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.V2.m) self).j;
                    arg2 = ((api.java.util.HashMap) arg2).values();
                    o0 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = ((api.W2.c) arg1).j(arg2, arg3);
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(arg1, iA3);
                    ((api.java.util.ArrayList) arg2).$init(iA3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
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
                    block = 4; continue;
                case 6:
                    return arg2;
            }
        }
    }

    /** o(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Z */
    public static int o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Any;
                    if (arg1 == o0) { block = 7; continue; }
                case 1:
                    o0 = api.com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.Cellular;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                    if (arg2 == o0) { block = 7; continue; }
                case 3:
                    o0 = api.com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI.WiFi;
                    if (arg1 != o0) { block = 6; continue; }
                case 4:
                    arg1 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                case 8:
                    return iA1;
            }
        }
    }

    /** p(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V */
    public static void p(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.V2.m$m.$allocate();
        ((api.V2.m$m) o0).$init(self, arg2);
        arg2 = api.V2.m$n.$allocate();
        ((api.V2.m$n) arg2).$init(arg3);
        ((api.V2.m) self).C(arg1, o0, arg2);
        return;
    }

    /** q(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V */
    public static void q(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.V2.m$o.$allocate();
        ((api.V2.m$o) o0).$init(self, arg2);
        arg2 = api.V2.m$p.$allocate();
        ((api.V2.m$p) arg2).$init(arg3);
        ((api.V2.m) self).C(arg1, o0, arg2);
        return;
    }

    /** r(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V */
    public static void r(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.V2.m$q.$allocate();
        ((api.V2.m$q) o0).$init(self, arg2);
        arg2 = api.V2.m$r.$allocate();
        ((api.V2.m$r) arg2).$init(arg3);
        ((api.V2.m) self).C(arg1, o0, arg2);
        return;
    }

    /** s(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V */
    public static void s(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.V2.m$s.$allocate();
        ((api.V2.m$s) o0).$init(self, arg2);
        arg2 = api.V2.m$t.$allocate();
        ((api.V2.m$t) arg2).$init(arg3);
        ((api.V2.m) self).C(arg1, o0, arg2);
        return;
    }

    /** t(Lh1/a;LC5/a;LC5/a;)V */
    public static void t(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, iA3 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.h1.a) arg1).m();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    l0 = ((api.h1.a) arg1).o();
                    o2 = ((api.C5.a) arg3).a();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) o2).longValue();
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    lA1 = ((api.h1.a) arg1).o();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    ((api.C5.a) arg3).b(arg1);
                    block = 5; continue;
                case 3:
                    l0 = ((api.h1.a) arg1).o();
                    arg3 = ((api.C5.a) arg2).a();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) arg3).longValue();
                    iA3 = Long.compare(l0, l2);
                    if (iA3 >= 0) { block = 5; continue; }
                case 4:
                    l0 = ((api.h1.a) arg1).o();
                    arg1 = api.java.lang.Long.valueOf(l0);
                    ((api.C5.a) arg2).b(arg1);
                case 5:
                    return;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.V2.m) self).k;
        o1 = api.V2.m$u.$allocate();
        ((api.V2.m$u) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** v(LW2/e;Lkotlin/jvm/functions/Function1;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "companyStatistic";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.V2.m) self).e;
        o1 = ((api.W2.e) arg1).e();
        o2 = ((api.V2.m) self).j;
        arg1 = ((api.W2.e) arg1).d();
        arg1 = ((api.W2.c) o2).d(arg1);
        ((api.K.a) o0).f(o1, arg1, arg2);
        return;
    }

    /** w(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "networkType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.V2.m) self).k;
        o1 = api.V2.m$v.$allocate();
        ((api.V2.m$v) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** x(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "networkType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.V2.m) self).k;
        o1 = api.V2.m$w.$allocate();
        ((api.V2.m$w) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** y(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "networkType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.V2.m) self).k;
        o1 = api.V2.m$x.$allocate();
        ((api.V2.m$x) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** z(Lcom/adguard/android/storage/DatePeriod;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "datePeriod";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.V2.m) self).k;
        o1 = api.V2.m$y.$allocate();
        ((api.V2.m$y) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
