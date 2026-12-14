package lowered.I2;

/** I2.k */
public final class k {
    /** LK0/a; */
    public Object b;
    /** Lh/d; */
    public Object c;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object d;
    /** LJ/i; */
    public Object e;
    /** LI0/d; */
    public Object f;
    /** LH/x; */
    public Object g;
    /** Lr/a; */
    public Object h;
    /** Lm3/e; */
    public Object i;
    /** Lg5/l; */
    public Object j;
    /** LC5/b; */
    public Object k;
    /** Lm3/L; */
    public Object l;
    /** Ljava/util/ArrayList; */
    public Object m;

    /** <init>(LK0/a;Lh/d;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;LH/x;Lr/a;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        ((api.M5.a) self).$init(arg9);
        ((api.I2.k) self).b = arg1;
        ((api.I2.k) self).c = arg2;
        ((api.I2.k) self).d = arg3;
        ((api.I2.k) self).e = arg4;
        ((api.I2.k) self).f = arg5;
        ((api.I2.k) self).g = arg6;
        ((api.I2.k) self).h = arg7;
        ((api.I2.k) self).i = arg8;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.k) self).j = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.k) self).k = arg1;
        arg1 = "apps-management";
        arg1 = ((api.m3.N) arg10).b(arg1);
        ((api.I2.k) self).l = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.I2.k) self).m = arg1;
        arg7 = api.I2.k$a.$allocate();
        ((api.I2.k$a) arg7).$init(self);
        arg2 = api.com.adguard.android.management.filtering.a$a.class;
        arg3 = api.kotlin.jvm.internal.H.b(arg2);
        iA4 = 0;
        arg4 = null;
        iA5 = 0;
        arg5 = null;
        iA6 = 1;
        arg2 = arg8;
        arg2 = ((api.m3.e) arg2).b(arg3, iA4, iA5, iA6, arg7);
        ((api.java.util.ArrayList) arg1).add(arg2);
        arg2 = api.I2.k$b.$allocate();
        ((api.I2.k$b) arg2).$init(self);
        arg3 = api.u1.f$b.class;
        arg4 = api.kotlin.jvm.internal.H.b(arg3);
        iA6 = 0;
        arg6 = null;
        iA7 = 1;
        arg3 = arg8;
        arg8 = arg2;
        arg2 = ((api.m3.e) arg3).b(arg4, iA5, iA6, iA7, arg8);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** C(I)Z */
    public static int C(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.k) self).d;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.a.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.F.a) oA1).j();
                    block = 3; continue;
                case 2:
                    arg1 = 1;
                case 3:
                    return arg1;
            }
        }
    }

    /** E(Lu1/f$b;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.k) self).l;
        o0 = api.I2.k$n.$allocate();
        ((api.I2.k$n) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.k) self).c;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).a(i1);
                    o1 = ((api.I2.k) self).b;
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    o1 = api.K0.a$b.a(o1, o2, o2, i3, o2);
                    i1 = api.M0.a.a(o1);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h.d$d.class);
                    i4 = ((api.h.d$d) o4).c();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o5 = ((api.java.util.Map) o2).get(o4);
                    if (o5 != null) { block = 4; continue; }
                case 3:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.Map) o2).put(o4, o5);
                case 4:
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    ((api.java.util.List) o5).add(o3);
                    block = 1; continue;
                case 5:
                    o0 = api.e7.n.$allocate();
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.e7.n) o0).$init(o3, o4);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i5 = ((api.java.util.List) o3).size();
                    i6 = 1;
                    if (i5 <= i6) { block = 9; continue; }
                case 8:
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o5 = ((api.e7.n) o0).c();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map.class);
                    ((api.java.util.Map) o5).put(o4, o3);
                    block = 6; continue;
                case 9:
                    i4 = ((api.java.util.List) o3).size();
                    if (i4 != i6) { block = 6; continue; }
                case 10:
                    o4 = ((api.e7.n) o0).d();
                    o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                    o3 = api.f7.q.l0(o3);
                    ((api.java.util.ArrayList) o4).add(o3);
                    block = 6; continue;
                case 11:
                    o2 = ((api.e7.n) o0).a();
                    o2 = bridge.Runtime.cast(o2, api.java.util.HashMap.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 12:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o4 = ((api.I2.k) self).K(o4, i5, i1);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 12; continue;
                case 14:
                    o2 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.h.d$d.class);
                    o4 = ((api.I2.k) self).L(o4, i1);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 15; continue;
                case 17:
                    o0 = ((api.I2.k) self).k;
                    o4 = api.I2.k$e.$allocate();
                    o5 = api.X4.b.j(i1);
                    ((api.I2.k$e) o4).$init(o3, o2, i1, o5);
                    ((api.C5.b) o0).e(o4);
                    o0 = ((api.I2.k) self).j;
                    o1 = ((api.I2.k) self).k;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }

    /** c(LI2/k;)Lh/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).c;
        return arg1;
    }

    /** d(LI2/k;)Lr/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).h;
        return arg1;
    }

    /** e(LI2/k;)LC5/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).k;
        return arg1;
    }

    /** f(LI2/k;)Lcom/adguard/android/management/filtering/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).d;
        return arg1;
    }

    /** g(LI2/k;)LH/x; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).g;
        return arg1;
    }

    /** h(LI2/k;)LJ/i; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).e;
        return arg1;
    }

    /** i(LI2/k;)LI0/d; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).f;
        return arg1;
    }

    /** j(LI2/k;)LK0/a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).b;
        return arg1;
    }

    /** k(LI2/k;I)Z */
    public static int k(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.k) arg1).x(arg2);
        return iA0;
    }

    /** l(LI2/k;I)Z */
    public static int l(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.k) arg1).y(arg2);
        return iA0;
    }

    /** m(LI2/k;Lcom/adguard/android/management/filtering/a$a;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.I2.k) arg1).D(arg2);
        return;
    }

    /** n(LI2/k;Lu1/f$b;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.I2.k) arg1).E(arg2);
        return;
    }

    /** o(LI2/k;)V */
    public static void o(Object arg1) throws Throwable {
        ((api.I2.k) arg1).F();
        return;
    }

    /** p(LI2/k;Ljava/util/List;IZ)LI2/k$c; */
    public static Object p(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = ((api.I2.k) arg1).K(arg2, arg3, arg4);
        return arg1;
    }

    /** q(LI2/k;Lh/d$d;Z)LI2/k$d; */
    public static Object q(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.I2.k) arg1).L(arg2, arg3);
        return arg1;
    }

    /** x(I)Z */
    public static int x(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.k) self).d;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.a.class);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    oA1 = ((api.z1.m) oA1).a();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 4; continue;
                case 3:
                    arg1 = 1;
                case 4:
                    return arg1;
            }
        }
    }

    /** y(I)Z */
    public static int y(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.k) self).d;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.a.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.F.a) oA1).j();
                    block = 3; continue;
                case 2:
                    arg1 = 1;
                case 3:
                    return arg1;
            }
        }
    }

    /** A(I)Z */
    public static int A(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I2.k) self).e;
        o0 = ((api.J.i) o0).m4();
        i1 = 0;
        o1 = null;
        arg1 = ((api.J.h) o0).c(arg1, i1, i1);
        return arg1;
    }

    /** B(I)Z */
    public static int B(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.k) self).f;
        arg1 = ((api.I0.d) o0).S4(arg1);
        return arg1;
    }

    /** D(Lcom/adguard/android/management/filtering/a$a;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.k) self).l;
        o0 = api.I2.k$m.$allocate();
        ((api.I2.k$m) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** G()LI2/k$f; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.k) self).l;
        o1 = api.I2.k$o.$allocate();
        ((api.I2.k$o) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.I2.k$f.class);
        return o0;
    }

    /** H()LI2/k$g; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.k) self).l;
        o1 = api.I2.k$p.$allocate();
        ((api.I2.k$p) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.I2.k$g.class);
        return o0;
    }

    /** I(ZZZZZ)V */
    public static void I(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o8 = null, oA1 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = ((api.I2.k) self).l;
        o8 = api.I2.k$q.$allocate();
        o1 = o8;
        i2 = arg1;
        o3 = self;
        i4 = arg2;
        i5 = arg3;
        i6 = arg4;
        i7 = arg5;
        ((api.I2.k$q) o1).$init(i2, o3, i4, i5, i6, i7);
        oA1 = api.m3.Q.a(o0, o8);
        ((api.m3.s) oA1).c();
        return;
    }

    /** J(Ljava/util/List;Z)V */
    public static void J(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.k) self).l;
        o1 = api.I2.k$r.$allocate();
        ((api.I2.k$r) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** K(Ljava/util/List;IZ)LI2/k$c; */
    public static Object K(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i2 = arg2;
                    i1 = 1;
                    i3 = 0;
                    o3 = null;
                    o4 = arg1;
                    if (arg3 != 0) { block = 9; continue; }
                case 1:
                    i5 = (o4 instanceof api.java.util.Collection ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 2:
                    i5 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o5 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 6:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.h.d$d.class);
                    o7 = ((api.I2.k) o0).h;
                    o6 = ((api.h.d$d) o6).b();
                    i6 = ((api.r.a) o7).a(o6);
                    if (i6 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i6 = i3;
                    block = 10; continue;
                case 9:
                    i6 = i1;
                case 10:
                    i5 = ((api.I2.k) self).C(i2);
                    o12 = api.I2.k$c.$allocate();
                    o7 = api.X4.b.j(i5);
                    i8 = ((api.I2.k) self).x(i2);
                    if (i8 == 0) { block = 13; continue; }
                case 11:
                    if (i6 == 0) { block = 13; continue; }
                case 12:
                    i8 = i1;
                    block = 14; continue;
                case 13:
                    i8 = i3;
                case 14:
                    i9 = ((api.I2.k) self).y(i2);
                    i10 = ((api.I2.k) self).A(i2);
                    i11 = ((api.I2.k) self).B(i2);
                    i13 = ((api.I2.k) self).z(i2);
                    o1 = o12;
                    i2 = arg2;
                    o3 = arg1;
                    o4 = o7;
                    i7 = i8;
                    i8 = i9;
                    i9 = i10;
                    i10 = i11;
                    i11 = i13;
                    ((api.I2.k$c) o1).$init(i2, o3, o4, i5, i6, i7, i8, i9, i10, i11);
                    return o12;
            }
        }
    }

    /** L(Lh/d$d;Z)LI2/k$d; */
    public static Object L(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 != 0) { block = 4; continue; }
                case 1:
                    oA2 = ((api.I2.k) self).h;
                    o2 = ((api.h.d$d) arg1).b();
                    arg2 = ((api.r.a) oA2).a(o2);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i6 = i1;
                    block = 5; continue;
                case 4:
                    i6 = i0;
                case 5:
                    arg2 = ((api.h.d$d) arg1).c();
                    i5 = ((api.I2.k) self).C(arg2);
                    oA2 = api.I2.k$d.$allocate();
                    o4 = api.X4.b.j(i5);
                    i2 = ((api.h.d$d) arg1).c();
                    i2 = ((api.I2.k) self).x(i2);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    i7 = i0;
                    block = 9; continue;
                case 8:
                    i7 = i1;
                case 9:
                    i0 = ((api.h.d$d) arg1).c();
                    i8 = ((api.I2.k) self).y(i0);
                    i0 = ((api.h.d$d) arg1).c();
                    i9 = ((api.I2.k) self).A(i0);
                    i0 = ((api.h.d$d) arg1).c();
                    i10 = ((api.I2.k) self).B(i0);
                    i0 = ((api.h.d$d) arg1).c();
                    i11 = ((api.I2.k) self).z(i0);
                    o2 = oA2;
                    o3 = arg1;
                    ((api.I2.k$d) o2).$init(o3, o4, i5, i6, i7, i8, i9, i10, i11);
                    return oA2;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.c) self).$parent$onCleared();
        o0 = ((api.I2.k) self).i;
        o1 = ((api.I2.k) self).m;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** r(Ljava/util/List;Z)V */
    public static void r(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.k) self).l;
        o1 = api.I2.k$h.$allocate();
        ((api.I2.k$h) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** s(Ljava/util/List;Z)V */
    public static void s(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.k) self).l;
        o1 = api.I2.k$i.$allocate();
        ((api.I2.k$i) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.k) self).l;
        o1 = api.I2.k$j.$allocate();
        ((api.I2.k$j) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        ((api.m3.s) o0).c();
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.k) self).l;
        o1 = api.I2.k$k.$allocate();
        ((api.I2.k$k) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        ((api.m3.s) o0).c();
        return;
    }

    /** v()Lg5/l; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.k) self).j;
        return o0;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.k) self).l;
        o1 = api.I2.k$l.$allocate();
        ((api.I2.k$l) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** z(I)Z */
    public static int z(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.k) self).g;
                    oA1 = ((api.H.x) o0).Z6(arg1);
                    i0 = (oA1 instanceof api.H.w ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 6; continue;
                case 2:
                    i0 = (oA1 instanceof api.H.v ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = i1;
                    block = 6; continue;
                case 4:
                    if (oA1 != null) { block = 7; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    return arg1;
                case 7:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }
}
