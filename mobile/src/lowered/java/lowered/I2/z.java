package lowered.I2;

/** I2.z */
public final class z {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** Lp0/a; */
    public Object c;
    /** LK0/a; */
    public Object d;
    /** Ll4/c; */
    public Object e;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object f;
    /** Lg5/l; */
    public Object g;
    /** LC5/b; */
    public Object h;
    /** Ljava/util/Map; */
    public Object i;
    /** Lm3/L; */
    public Object j;

    /** <init>(Lcom/adguard/android/management/filtering/a;Lp0/a;LK0/a;Ll4/c;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.M5.a) self).$init(arg5);
        ((api.I2.z) self).b = arg1;
        ((api.I2.z) self).c = arg2;
        ((api.I2.z) self).d = arg3;
        ((api.I2.z) self).e = arg4;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.z) self).f = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.z) self).g = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.z) self).h = arg1;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.I2.z) self).i = arg1;
        arg1 = "filters-group";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.I2.z) self).j = arg1;
        return;
    }

    /** c(LI2/z;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.z) arg1).h(arg2);
        return arg1;
    }

    /** d(LI2/z;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.z) arg1).b;
        return arg1;
    }

    /** e(LI2/z;Lcom/adguard/android/model/filter/FilterGroup;Z)V */
    public static void e(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.I2.z) arg1).o(arg2, arg3);
        return;
    }

    /** f(LD/a;Z)V */
    public static void f(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$d.$allocate();
        ((api.I2.z$d) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** g(Lp1/d;ILjava/lang/String;)V */
    public static void g(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filterBody";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$e.$allocate();
        ((api.I2.z$e) o1).$init(self, arg1, arg2, arg3);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.z) self).m();
                    o1 = ((api.I2.z) self).e;
                    o2 = ((api.I2.z) self).m();
                    o1 = ((api.l4.c) o1).k(o2);
                    arg1 = api.android.net.Uri.parse(arg1);
                    o2 = ((api.I2.z) self).e;
                    arg1 = ((api.l4.c) o2).c(arg1);
                    i2 = 0;
                    o2 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    try {
                        o3 = api.N8.d.b;
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(arg1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o3 = api.q7.o.f(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.q7.c.a(o4, o2);
                        o4 = ((api.I2.z) self).e;
                        ((api.l4.c) o4).j(o1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.q7.c.a(arg1, o2);
                    block = 12; continue;
                case 5:
                    o0 = caughtError;
                    block = 10; continue;
                case 6:
                    o0 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o1 = caughtError;
                case 9:
                    try {
                        api.q7.c.a(o4, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o1 = caughtError;
                    api.q7.c.a(arg1, o0);
                    throw (Throwable) o1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    i1 = 2;
                    o3 = "://";
                    iA1 = api.N8.o.P(o0, o3, iA1, i1, o2);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "file://";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 15:
                    return o0;
            }
        }
    }

    /** i(ZLcom/adguard/android/model/filter/FilterGroup;)Z */
    public static int i(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.z$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    switch (iA2) {
                        case 1: block = 13; continue;
                        case 2: block = 13; continue;
                        case 3: block = 10; continue;
                        case 4: block = 9; continue;
                        case 5: block = 9; continue;
                        case 6: block = 6; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
                case 2:
                    i0 = i1;
                    block = 14; continue;
                case 3:
                    arg2 = ((api.I2.z) self).b;
                    iA2 = ((api.com.adguard.android.management.filtering.a) arg2).I2();
                    if (iA2 == 0) { block = 14; continue; }
                case 4:
                    if (arg1 == 0) { block = 14; continue; }
                case 5:
                    block = 2; continue;
                case 6:
                    arg2 = ((api.I2.z) self).b;
                    iA2 = ((api.com.adguard.android.management.filtering.a) arg2).p0();
                    if (iA2 == 0) { block = 14; continue; }
                case 7:
                    if (arg1 == 0) { block = 14; continue; }
                case 8:
                    block = 2; continue;
                case 9:
                    oA1 = ((api.I2.z) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) oA1).u();
                    block = 14; continue;
                case 10:
                    oA1 = ((api.I2.z) self).b;
                    arg1 = ((api.com.adguard.android.management.filtering.a) oA1).p0();
                    if (arg1 == 0) { block = 14; continue; }
                case 11:
                    oA1 = ((api.I2.z) self).b;
                    arg1 = ((api.com.adguard.android.management.filtering.a) oA1).T0();
                    if (arg1 == 0) { block = 14; continue; }
                case 12:
                    block = 2; continue;
                case 13:
                    oA1 = ((api.I2.z) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) oA1).p0();
                case 14:
                    return i0;
            }
        }
    }

    /** j()Lg5/l; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.z) self).g;
        return o0;
    }

    /** k()Landroidx/lifecycle/MutableLiveData; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.z) self).f;
        return o0;
    }

    /** l(Lp1/a;)Ljava/lang/String; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).c;
        arg1 = api.t2.a.c(o0, arg1);
        return arg1;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.z) self).e;
        o0 = ((api.l4.c) o0).b();
        o0 = ((api.l4.e) o0).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "/temp_filter";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** n(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$f.$allocate();
        ((api.I2.z$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Lcom/adguard/android/model/filter/FilterGroup;Z)V */
    public static void o(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o10 = null, oA2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i7 = ((api.I2.z) self).q();
                    o0 = ((api.I2.z) self).b;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).X5(arg1);
                    o1 = ((api.I2.z) self).i;
                    o2 = ((api.java.util.Map) o1).get(arg1);
                    if (o2 != null) { block = 5; continue; }
                case 1:
                    o2 = api.I2.z$g.$allocate();
                    ((api.I2.z$g) o2).$init();
                    o3 = api.I2.z$h.$allocate();
                    ((api.I2.z$h) o3).$init(o2);
                    o2 = api.f7.q.S0(o0, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    o4 = ((api.p1.d) o4).a();
                    i4 = ((api.p1.a) o4).e();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 2; continue;
                case 4:
                    ((api.java.util.Map) o1).put(arg1, o3);
                    o2 = o3;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o1 = api.I2.z$i.$allocate();
                    ((api.I2.z$i) o1).$init(o2);
                    o2 = api.f7.q.S0(o0, o1);
                    o10 = api.I2.z$a.$allocate();
                    o0 = ((api.I2.z) self).b;
                    i3 = ((api.com.adguard.android.management.filtering.a) o0).p0();
                    o0 = ((api.I2.z) self).b;
                    i4 = ((api.com.adguard.android.management.filtering.a) o0).u();
                    o0 = ((api.I2.z) self).b;
                    i5 = ((api.com.adguard.android.management.filtering.a) o0).T0();
                    o0 = ((api.I2.z) self).b;
                    i6 = ((api.com.adguard.android.management.filtering.a) o0).I2();
                    i0 = ((api.I2.z) self).i(i7, arg1);
                    o8 = api.X4.b.j(i0);
                    o0 = o10;
                    o1 = arg1;
                    i9 = arg2;
                    ((api.I2.z$a) o0).$init(o1, o2, i3, i4, i5, i6, i7, o8, i9);
                    arg1 = ((api.I2.z) self).h;
                    ((api.C5.b) arg1).e(o10);
                    arg1 = ((api.I2.z) self).g;
                    oA2 = ((api.I2.z) self).h;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(oA2);
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.I2.z) self).e;
        o1 = ((api.I2.z) self).m();
        o1 = api.android.net.Uri.parse(o1);
        ((api.l4.c) o0).l(o1);
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$j.$allocate();
        ((api.I2.z$j) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = ((api.I2.z) self).d;
        o1 = api.K0.a$a$a.a;
        i2 = 0;
        o2 = null;
        i3 = 2;
        o0 = api.K0.a$b.a(o0, o1, o2, i3, o2);
        i0 = api.M0.a.a(o0);
        return i0;
    }

    /** r(Lp1/d;)LD/c; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$k.$allocate();
        ((api.I2.z$k) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.D.c.class);
        return arg1;
    }

    /** s(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$l.$allocate();
        ((api.I2.z$l) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** t(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$m.$allocate();
        ((api.I2.z$m) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u(Ljava/util/List;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$n.$allocate();
        ((api.I2.z$n) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** v(Lcom/adguard/android/model/filter/FilterGroup;Lp1/d;Z)V */
    public static void v(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$o.$allocate();
        ((api.I2.z$o) o1).$init(self, arg2, arg3, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** w(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$p.$allocate();
        ((api.I2.z$p) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** x(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.z) self).j;
        o1 = api.I2.z$q.$allocate();
        ((api.I2.z$q) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
