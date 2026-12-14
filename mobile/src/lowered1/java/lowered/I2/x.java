package lowered.I2;

/** I2.x */
public final class x {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object a;
    /** Lp0/a; */
    public Object b;
    /** LK0/a; */
    public Object c;
    /** Lg5/l; */
    public Object d;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object e;
    /** LC5/b; */
    public Object f;
    /** Lm3/L; */
    public Object g;

    /** <init>(Lcom/adguard/android/management/filtering/a;Lp0/a;LK0/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.x) self).a = arg1;
        ((api.I2.x) self).b = arg2;
        ((api.I2.x) self).c = arg3;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.x) self).d = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.x) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.x) self).f = arg1;
        arg1 = "filters-details-view-model";
        arg1 = ((api.m3.N) arg4).b(arg1);
        ((api.I2.x) self).g = arg1;
        return;
    }

    /** a(LI2/x;)Lcom/adguard/android/management/filtering/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.x) arg1).a;
        return arg1;
    }

    /** b(LI2/x;I)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        ((api.I2.x) arg1).g(arg2);
        return;
    }

    /** c(Lp1/d;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.p1.d) arg1).a();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.p1.a) arg1).c();
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA1 = -1;
                    block = 7; continue;
                case 6:
                    o0 = api.I2.x$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                case 7:
                    i0 = 1;
                    switch (iA1) {
                        case -1: block = 16; continue;
                        case 0: block = 8; continue;
                        case 1: block = 15; continue;
                        case 2: block = 15; continue;
                        case 3: block = 15; continue;
                        case 4: block = 11; continue;
                        case 5: block = 10; continue;
                        case 6: block = 9; continue;
                        case 7: block = 9; continue;
                        case 8: block = 16; continue;
                    }
                case 8:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 9:
                    arg1 = ((api.I2.x) self).a;
                    i0 = ((api.com.adguard.android.management.filtering.a) arg1).u();
                    block = 16; continue;
                case 10:
                    arg1 = ((api.I2.x) self).a;
                    i0 = ((api.com.adguard.android.management.filtering.a) arg1).I2();
                    block = 16; continue;
                case 11:
                    arg1 = ((api.I2.x) self).a;
                    iA1 = ((api.com.adguard.android.management.filtering.a) arg1).p0();
                    if (iA1 == 0) { block = 14; continue; }
                case 12:
                    arg1 = ((api.I2.x) self).a;
                    iA1 = ((api.com.adguard.android.management.filtering.a) arg1).T0();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 16; continue;
                case 14:
                    i0 = 0;
                    o0 = null;
                    block = 16; continue;
                case 15:
                    arg1 = ((api.I2.x) self).a;
                    i0 = ((api.com.adguard.android.management.filtering.a) arg1).p0();
                case 16:
                    return i0;
            }
        }
    }

    /** d()Lg5/l; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.x) self).d;
        return o0;
    }

    /** e()Landroidx/lifecycle/MutableLiveData; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.x) self).e;
        return o0;
    }

    /** f(I)V */
    public static void f(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$d.$allocate();
        ((api.I2.x$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, oA1 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.x) self).a;
                    o2 = ((api.com.adguard.android.management.filtering.a) o0).L3(arg1);
                    o0 = ((api.I2.x) self).a;
                    o3 = ((api.com.adguard.android.management.filtering.a) o0).t0(arg1);
                    o0 = ((api.I2.x) self).f;
                    o1 = ((api.I2.x) self).b;
                    o4 = ((api.p0.a) o1).P0(arg1);
                    if (o2 == null) { block = 13; continue; }
                case 1:
                    oA1 = ((api.p1.d) o2).a();
                    if (oA1 == null) { block = 13; continue; }
                case 2:
                    oA1 = ((api.p1.a) oA1).l();
                    if (oA1 == null) { block = 13; continue; }
                case 3:
                    o1 = api.f7.L.c();
                    oA1 = ((api.java.lang.Iterable) oA1).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) oA1).next();
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    block = 4; continue;
                case 7:
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.p1.c.class);
                    o7 = ((api.I2.x) self).b;
                    i6 = ((api.p1.c) o6).a();
                    o6 = ((api.p0.a) o7).j0(i6);
                    if (o6 != null) { block = 9; continue; }
                case 8:
                    block = 4; continue;
                case 9:
                    ((api.java.util.Map) o1).put(o5, o6);
                    block = 4; continue;
                case 10:
                    oA1 = api.f7.L.b(o1);
                    if (oA1 != null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o5 = oA1;
                    block = 14; continue;
                case 13:
                    oA1 = api.f7.L.h();
                    block = 12; continue;
                case 14:
                    oA1 = ((api.I2.x) self).c;
                    o1 = api.K0.a$a$a.a;
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    oA1 = api.K0.a$b.a(oA1, o1, o7, i6, o7);
                    i6 = api.M0.a.a(oA1);
                    oA1 = ((api.I2.x) self).a;
                    i7 = ((api.com.adguard.android.management.filtering.a) oA1).p0();
                    oA1 = ((api.I2.x) self).a;
                    i8 = ((api.com.adguard.android.management.filtering.a) oA1).T0();
                    oA1 = ((api.I2.x) self).a;
                    i9 = ((api.com.adguard.android.management.filtering.a) oA1).u();
                    oA1 = ((api.I2.x) self).a;
                    i10 = ((api.com.adguard.android.management.filtering.a) oA1).I2();
                    arg1 = ((api.I2.x) self).c(o2);
                    if (arg1 == 0) { block = 19; continue; }
                case 15:
                    if (o2 == null) { block = 19; continue; }
                case 16:
                    oA1 = ((api.p1.d) o2).c();
                    if (oA1 == null) { block = 19; continue; }
                case 17:
                    arg1 = ((api.p1.b) oA1).a();
                    i1 = 1;
                    if (arg1 != i1) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i1 = 0;
                    o1 = null;
                case 20:
                    o11 = api.X4.b.j(i1);
                    oA1 = api.I2.x$a.$allocate();
                    o1 = oA1;
                    ((api.I2.x$a) o1).$init(o2, o3, o4, o5, i6, i7, i8, i9, i10, o11);
                    ((api.C5.b) o0).e(oA1);
                    oA1 = ((api.I2.x) self).d;
                    o0 = ((api.I2.x) self).f;
                    ((api.androidx.lifecycle.MutableLiveData) oA1).postValue(o0);
                    return;
            }
        }
    }

    /** h(Lp1/d;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$e.$allocate();
        ((api.I2.x$e) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** i(I)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$f.$allocate();
        ((api.I2.x$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j(Lp1/d;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$g.$allocate();
        ((api.I2.x$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(Ljava/util/List;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$h.$allocate();
        ((api.I2.x$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(Lp1/d;Z)V */
    public static void l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$i.$allocate();
        ((api.I2.x$i) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$j.$allocate();
        ((api.I2.x$j) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n(I)V */
    public static void n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$k.$allocate();
        ((api.I2.x$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(IZ)V */
    public static void o(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.x) self).g;
        o1 = api.I2.x$l.$allocate();
        ((api.I2.x$l) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
