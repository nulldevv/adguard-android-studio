package lowered.I2;

/** I2.l */
public final class l {
    /** Lh/d; */
    public Object a;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** LI0/d; */
    public Object c;
    /** Ln0/b; */
    public Object d;
    /** Lm3/e; */
    public Object e;
    /** Lg5/l; */
    public Object f;
    /** LC5/b; */
    public Object g;
    /** Lm3/L; */
    public Object h;
    /** Ljava/util/ArrayList; */
    public Object i;

    /** <init>(Lh/d;Lcom/adguard/android/management/filtering/a;LI0/d;Ln0/b;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.l) self).a = arg1;
        ((api.I2.l) self).b = arg2;
        ((api.I2.l) self).c = arg3;
        ((api.I2.l) self).d = arg4;
        ((api.I2.l) self).e = arg5;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.l) self).f = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.l) self).g = arg1;
        arg1 = "operating-through-outbound-proxy-apps";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.I2.l) self).h = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.I2.l) self).i = arg1;
        o5 = api.I2.l$a.$allocate();
        ((api.I2.l$a) o5).$init(self);
        arg2 = api.I0.d$a.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg5;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        o5 = api.I2.l$b.$allocate();
        ((api.I2.l$b) o5).$init(self);
        arg2 = api.u1.f$b.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(LI2/l;)LC5/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.l) arg1).g;
        return arg1;
    }

    /** b(LI2/l;)LI0/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.l) arg1).c;
        return arg1;
    }

    /** c(LI2/l;LI0/d$a;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.I2.l) arg1).n(arg2);
        return;
    }

    /** d(LI2/l;Lu1/f$b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.I2.l) arg1).o(arg2);
        return;
    }

    /** e(LI2/l;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.I2.l) arg1).p();
        return;
    }

    /** f(LI2/l;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.I2.l) arg1).r(arg2);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.l) self).a;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).a(i1);
                    o2 = ((api.I2.l) self).c;
                    i6 = ((api.I0.d) o2).f0();
                    o2 = ((api.I2.l) self).d;
                    o2 = ((api.n0.b) o2).d5();
                    o3 = api.e3.d$d.b;
                    i7 = api.kotlin.jvm.internal.p.b(o2, o3);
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
                    i4 = 1;
                    if (i3 == 0) { block = 11; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i8 = ((api.java.util.List) o3).size();
                    if (i8 <= i4) { block = 9; continue; }
                case 8:
                    o4 = api.java.lang.Integer.valueOf(i5);
                    o5 = ((api.e7.n) o0).c();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map.class);
                    ((api.java.util.Map) o5).put(o4, o3);
                    block = 6; continue;
                case 9:
                    i5 = ((api.java.util.List) o3).size();
                    if (i5 != i4) { block = 6; continue; }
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
                    o5 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o5).$init(i3);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o8 = ((api.java.util.Map$Entry) o3).getKey();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Number.class);
                    i8 = ((api.java.lang.Number) o8).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o9 = api.I2.l$c.$allocate();
                    i10 = ((api.I2.l) self).m(i8);
                    i11 = ((api.I2.l) self).l(i8);
                    ((api.I2.l$c) o9).$init(i8, o3, i10, i11);
                    ((api.java.util.Collection) o5).add(o9);
                    block = 12; continue;
                case 14:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.d$d.class);
                    o8 = api.I2.l$d.$allocate();
                    i9 = ((api.h.d$d) o3).c();
                    i9 = ((api.I2.l) self).m(i9);
                    i10 = ((api.h.d$d) o3).c();
                    i10 = ((api.I2.l) self).l(i10);
                    ((api.I2.l$d) o8).$init(o3, i9, i10);
                    ((api.java.util.Collection) o2).add(o8);
                    block = 15; continue;
                case 17:
                    o0 = ((api.I2.l) self).g;
                    o9 = api.I2.l$e.$allocate();
                    if (i6 != 0) { block = 19; continue; }
                case 18:
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    i1 = i4;
                case 20:
                    o8 = api.X4.b.j(i1);
                    o3 = o9;
                    o4 = o5;
                    o5 = o2;
                    ((api.I2.l$e) o3).$init(o4, o5, i6, i7, o8);
                    ((api.C5.b) o0).e(o9);
                    o0 = ((api.I2.l) self).f;
                    o1 = ((api.I2.l) self).g;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }

    /** g(IZ)V */
    public static void g(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.l) self).h;
        o1 = api.I2.l$f.$allocate();
        ((api.I2.l$f) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.l) self).h;
        o1 = api.I2.l$g.$allocate();
        ((api.I2.l$g) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        ((api.m3.s) o0).c();
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.l) self).h;
        o1 = api.I2.l$h.$allocate();
        ((api.I2.l$h) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        ((api.m3.s) o0).c();
        return;
    }

    /** j()Lg5/l; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.l) self).f;
        return o0;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.l) self).h;
        o1 = api.I2.l$i.$allocate();
        ((api.I2.l$i) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(I)Z */
    public static int l(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.l) self).c;
        arg1 = ((api.I0.d) o0).S4(arg1);
        return arg1;
    }

    /** m(I)Z */
    public static int m(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.l) self).b;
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

    /** n(LI0/d$a;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.l) self).h;
        o0 = api.I2.l$j.$allocate();
        ((api.I2.l$j) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** o(Lu1/f$b;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.I2.l) self).h;
        o0 = api.I2.l$k.$allocate();
        ((api.I2.l$k) o0).$init(self);
        ((api.m3.P) arg1).d(o0);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.I2.l) self).e;
        o1 = ((api.I2.l) self).i;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** q(Z)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.l) self).h;
        o1 = api.I2.l$l.$allocate();
        ((api.I2.l$l) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r(Z)V */
    public static void r(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.l) self).a;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).a(i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h.d$d.class);
                    i2 = ((api.h.d$d) o2).c();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.I2.l) self).c;
                    oA1 = ((api.I0.d) o0).S6(o1, arg1);
                    ((api.m3.s) oA1).c();
                    ((api.I2.l) self).p();
                    return;
            }
        }
    }
}
