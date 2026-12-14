package lowered.I2;

/** I2.h */
public final class h {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object c;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object d;
    /** LC5/b; */
    public Object e;
    /** Lm3/L; */
    public Object f;

    /** <init>(Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.M5.a) self).$init(arg2);
        ((api.I2.h) self).b = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.h) self).c = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.h) self).d = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        i0 = 1;
        ((api.C5.b) arg1).$init(arg2, i0, arg2);
        ((api.I2.h) self).e = arg1;
        arg1 = "annoyances-blocking-view-model";
        arg1 = ((api.m3.N) arg3).b(arg1);
        ((api.I2.h) self).f = arg1;
        return;
    }

    /** c(LI2/h;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.h) arg1).b;
        return arg1;
    }

    /** d(LI2/h;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.I2.h) arg1).i();
        return;
    }

    /** e(LI2/h;Lp1/d;Z)Z */
    public static int e(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.h) arg1).m(arg2, arg3);
        return iA0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.h) self).b;
                    i2 = ((api.com.adguard.android.management.filtering.a) o0).u();
                    o0 = ((api.I2.h) self).b;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).X5(o1);
                    o1 = ((api.I2.h) self).b;
                    o3 = api.com.adguard.android.model.filter.FilterGroup.Social;
                    o1 = ((api.com.adguard.android.management.filtering.a) o1).X5(o3);
                    o0 = api.f7.q.H0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    o5 = api.com.adguard.android.management.filtering.a.b;
                    o6 = ((api.com.adguard.android.management.filtering.a$b) o5).e();
                    i7 = ((api.p1.d) o4).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    i6 = ((api.java.util.List) o6).contains(o7);
                    if (i6 != 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.com.adguard.android.management.filtering.a$b) o5).d();
                    i6 = ((api.p1.d) o4).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    i5 = ((api.java.util.List) o5).contains(o6);
                    if (i5 != 0) { block = 1; continue; }
                case 4:
                    o4 = ((api.p1.d) o4).c();
                    i4 = ((api.p1.b) o4).a();
                    if (i4 == 0) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 6:
                    o0 = api.x3.g.b(o1);
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    o0 = api.com.adguard.android.management.filtering.a.b;
                    o1 = ((api.com.adguard.android.management.filtering.a$b) o0).d();
                    o0 = ((api.com.adguard.android.management.filtering.a$b) o0).e();
                    o0 = api.f7.q.H0(o1, o0);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i3 = 1;
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 15; continue;
                case 9:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o4 = ((api.I2.h) self).b;
                    o1 = ((api.com.adguard.android.management.filtering.a) o4).L3(i1);
                    if (o1 == null) { block = 10; continue; }
                case 12:
                    o1 = ((api.p1.d) o1).c();
                    if (o1 == null) { block = 10; continue; }
                case 13:
                    i1 = ((api.p1.b) o1).a();
                    if (i1 != i3) { block = 10; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    if (o10 == null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i0 = 0;
                    o0 = null;
                    i3 = i0;
                case 18:
                    o0 = ((api.I2.h) self).e;
                    o12 = api.I2.h$a.$allocate();
                    o1 = ((api.I2.h) self).b;
                    i4 = 18;
                    o4 = ((api.com.adguard.android.management.filtering.a) o1).L3(i4);
                    o1 = ((api.I2.h) self).b;
                    i5 = 19;
                    o5 = ((api.com.adguard.android.management.filtering.a) o1).L3(i5);
                    o1 = ((api.I2.h) self).b;
                    i6 = 22;
                    o6 = ((api.com.adguard.android.management.filtering.a) o1).L3(i6);
                    o1 = ((api.I2.h) self).b;
                    i7 = 20;
                    o7 = ((api.com.adguard.android.management.filtering.a) o1).L3(i7);
                    o1 = ((api.I2.h) self).b;
                    i8 = 21;
                    o8 = ((api.com.adguard.android.management.filtering.a) o1).L3(i8);
                    o1 = ((api.I2.h) self).b;
                    i9 = 4;
                    o9 = ((api.com.adguard.android.management.filtering.a) o1).L3(i9);
                    o11 = api.X4.b.j(i2);
                    o1 = o12;
                    ((api.I2.h$a) o1).$init(i2, i3, o4, o5, o6, o7, o8, o9, o10, o11);
                    ((api.C5.b) o0).e(o12);
                    o0 = ((api.I2.h) self).c;
                    o1 = ((api.I2.h) self).e;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }

    /** f()Landroidx/lifecycle/MutableLiveData; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.h) self).c;
        return o0;
    }

    /** g()Landroidx/lifecycle/MutableLiveData; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.h) self).d;
        return o0;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.h) self).f;
        o1 = api.I2.h$c.$allocate();
        ((api.I2.h$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j(Ljava/util/List;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.h) self).f;
        o1 = api.I2.h$d.$allocate();
        ((api.I2.h$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(Z)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.h) self).f;
        o1 = api.I2.h$e.$allocate();
        ((api.I2.h$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(Lp1/d;Z)V */
    public static void l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.h) self).f;
        o1 = api.I2.h$f.$allocate();
        ((api.I2.h$f) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(Lp1/d;Z)Z */
    public static int m(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.h) self).b;
                    i0 = api.t2.a.b(o0, arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.I2.h) self).d;
                    o0 = api.I2.h$b$b.$allocate();
                    arg1 = api.f7.q.e(arg1);
                    ((api.I2.h$b$b) o0).$init(arg1);
                    ((api.androidx.lifecycle.MutableLiveData) oA2).postValue(o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.I2.h) self).b;
                    ((api.com.adguard.android.management.filtering.a) o0).Y9(arg1, arg2);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** n(Ljava/util/List;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filters";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.h) self).f;
        o1 = api.I2.h$g.$allocate();
        ((api.I2.h$g) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
