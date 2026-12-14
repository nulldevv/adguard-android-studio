package lowered.o2;

/** o2.m */
public final class m {
    /** Lo2/m$a; */
    public static Object n;
    /** Lm3/e; */
    public Object a;
    /** Lo2/l; */
    public Object b;
    /** Lt7/a; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** Lm3/N; */
    public Object e;
    /** Lg5/l; */
    public Object f;
    /** LC5/b; */
    public Object g;
    /** Ljava/util/LinkedHashMap; */
    public Object h;
    /** Lm3/L; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    /** Lm3/H; */
    public Object k;
    public long l;
    /** Ljava/util/ArrayList; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o2.m$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o2.m$a) o0).$init(o1);
        api.o2.m.n = o0;
        return;
    }

    /** <init>(Lm3/e;Ljava/lang/String;Lo2/l;Lt7/a;Lkotlin/jvm/functions/Function1;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA4 = 0, iA5 = 0;
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threadName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "store";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "seed";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "onSupplyUpdated";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.m) self).a = arg1;
        ((api.o2.m) self).b = arg3;
        ((api.o2.m) self).c = arg4;
        ((api.o2.m) self).d = arg5;
        ((api.o2.m) self).e = arg6;
        arg3 = api.g5.l.$allocate();
        ((api.g5.l) arg3).$init();
        ((api.o2.m) self).f = arg3;
        arg3 = api.C5.b.$allocate();
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        ((api.C5.b) arg3).$init(arg4, iA5, arg4);
        ((api.o2.m) self).g = arg3;
        arg3 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg3).$init();
        ((api.o2.m) self).h = arg3;
        arg2 = ((api.m3.N) arg6).b(arg2);
        ((api.o2.m) self).i = arg2;
        o5 = api.o2.m$i.$allocate();
        ((api.o2.m$i) o5).$init(self);
        arg2 = api.o2.E0.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg1;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        o5 = api.o2.m$j.$allocate();
        ((api.o2.m$j) o5).$init(self);
        arg3 = api.e4.b.class;
        o1 = api.kotlin.jvm.internal.H.b(arg3);
        arg3 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        o5 = api.o2.m$k.$allocate();
        ((api.o2.m$k) o5).$init(self);
        arg4 = api.n0.b$a.class;
        o1 = api.kotlin.jvm.internal.H.b(arg4);
        arg1 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        arg1 = new api.p3.a[] {(api.p3.a) arg2, (api.p3.a) arg3, (api.p3.a) arg1};
        arg1 = api.f7.q.h(arg1);
        ((api.o2.m) self).m = arg1;
        return;
    }

    /** B(Lo2/m;Ljava/util/Collection;ZILjava/lang/Object;)V */
    public static void B(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    ((api.o2.m) arg1).A(arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lo2/m;Z)V */
    public static void a(Object arg1, int arg2) throws Throwable {
        ((api.o2.m) arg1).p(arg2);
        return;
    }

    /** b(Lo2/m;)Lm3/e; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.o2.m) arg1).a;
        return arg1;
    }

    /** c(Lo2/m;)Lm3/H; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.m) arg1).k;
        return arg1;
    }

    /** d(Lo2/m;)Ljava/util/LinkedHashMap; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.m) arg1).h;
        return arg1;
    }

    /** e(Lo2/m;)Ljava/util/ArrayList; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.m) arg1).m;
        return arg1;
    }

    /** f(Lo2/m;Ln0/b$a;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.o2.m) arg1).t(arg2);
        return;
    }

    /** g(Lo2/m;Lo2/E0;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.o2.m) arg1).u(arg2);
        return;
    }

    /** h(Lo2/m;Le4/b;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.o2.m) arg1).v(arg2);
        return;
    }

    /** i(Lo2/m;)V */
    public static void i(Object arg1) throws Throwable {
        ((api.o2.m) arg1).y();
        return;
    }

    /** j(Lo2/m;Lo2/A0;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.o2.m) arg1).z(arg2);
        return;
    }

    /** k(Lo2/m;Ljava/util/Collection;Z)V */
    public static void k(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.o2.m) arg1).A(arg2, arg3);
        return;
    }

    /** l(Lo2/m;)V */
    public static void l(Object arg1) throws Throwable {
        ((api.o2.m) arg1).E();
        return;
    }

    /** m(Lo2/m;Lm3/H;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.o2.m) arg1).k = arg2;
        return;
    }

    /** q(Lo2/m;ZILjava/lang/Object;)V */
    public static void q(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    ((api.o2.m) arg1).p(arg2);
                    return;
            }
        }
    }

    /** A(Ljava/util/Collection;Z)V */
    public static void A(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.f7.q.d1(arg1);
                    o0 = api.f7.q.c1(arg1);
                    o1 = ((api.o2.m) self).h;
                    o1 = ((api.java.util.LinkedHashMap) o1).values();
                    o2 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o2.k.class);
                    o3 = ((api.o2.k) o2).a();
                    o3 = ((api.o2.y0) o3).c();
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o3 = ((api.o2.p0) o3).c();
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = api.f7.V.d();
                case 7:
                    i4 = (o3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 1; continue; }
                case 12:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.o2.A0.class);
                    i4 = ((api.java.util.Set) arg1).contains(o4);
                    if (i4 == 0) { block = 11; continue; }
                case 13:
                    o2 = ((api.o2.k) o2).a();
                    o2 = ((api.o2.y0) o2).e();
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 14:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 15:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 20; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.o2.A0.class);
                    o4 = ((api.o2.m) self).h;
                    o4 = ((api.java.util.LinkedHashMap) o4).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.o2.k.class);
                    if (o4 != null) { block = 18; continue; }
                case 17:
                    block = 15; continue;
                case 18:
                    api.kotlin.jvm.internal.p.d(o4);
                    o5 = api.o2.k.$allocate();
                    o6 = ((api.o2.k) o4).a();
                    o7 = ((api.o2.k) o4).a();
                    o8 = ((api.o2.m) self).b;
                    o7 = api.o2.H0.a(o7, o8);
                    ((api.o2.k) o5).$init(o6, o7);
                    o6 = ((api.o2.m) self).h;
                    ((api.java.util.Map) o6).put(o3, o5);
                    i3 = ((api.o2.m) self).C(o4, o5);
                    if (i3 != 0) { block = 15; continue; }
                case 19:
                    i2 = 1;
                    block = 15; continue;
                case 20:
                    if (i2 != 0) { block = 22; continue; }
                case 21:
                    if (arg2 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.o2.m) self).d;
                    o2 = api.o2.n.$allocate();
                    o3 = ((api.o2.m) self).n();
                    ((api.o2.n) o2).$init(o3, o0, i1);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                    ((api.o2.m) self).p(arg2);
                case 23:
                    return;
            }
        }
    }

    /** C(Lo2/k;Lo2/k;)Z */
    public static int C(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.k) arg1).a();
                    o0 = ((api.o2.y0) o0).e();
                    o1 = ((api.o2.k) arg2).a();
                    o1 = ((api.o2.y0) o1).e();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.o2.k) arg1).b();
                    arg2 = ((api.o2.k) arg2).b();
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** D(Ljava/util/List;Ljava/util/List;)Z */
    public static int D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = ((api.java.util.List) arg2).size();
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    arg1 = api.f7.q.h1(arg1, arg2);
                    iA2 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i0 = 1;
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    i2 = i0;
                    block = 10; continue;
                case 5:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 4; continue; }
                case 7:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.e7.n.class);
                    o1 = ((api.e7.n) arg2).a();
                    o1 = bridge.Runtime.cast(o1, api.o2.k.class);
                    arg2 = ((api.e7.n) arg2).b();
                    arg2 = bridge.Runtime.cast(arg2, api.o2.k.class);
                    o3 = ((api.o2.k) o1).a();
                    o3 = ((api.o2.y0) o3).e();
                    o4 = ((api.o2.k) arg2).a();
                    o4 = ((api.o2.y0) o4).e();
                    i3 = api.kotlin.jvm.internal.p.b(o3, o4);
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.o2.k) o1).b();
                    arg2 = ((api.o2.k) arg2).b();
                    iA2 = api.kotlin.jvm.internal.p.b(o1, arg2);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    block = 6; continue;
                case 10:
                    return i2;
            }
        }
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    o2 = ((api.o2.m) self).k;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    ((api.o2.m) self).l = l0;
                case 2:
                    l2 = ((api.o2.m) self).l;
                    l4 = 1000L;
                    l2 = l2 + l4;
                    l2 = l2 - l0;
                    l0 = 200L;
                    i4 = Long.compare(l2, l0);
                    if (i4 >= 0) { block = 4; continue; }
                case 3:
                    l0 = 0L;
                    l0 = api.z7.l.d(l2, l0);
                case 4:
                    o2 = ((api.o2.m) self).k;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.m3.H) o2).cancel();
                case 6:
                    o2 = ((api.o2.m) self).e;
                    o2 = ((api.m3.N) o2).getBackground();
                    o3 = api.o2.m$h.$allocate();
                    ((api.o2.m$h) o3).$init(self);
                    o0 = ((api.m3.P) o2).a(l0, o3);
                    ((api.o2.m) self).k = o0;
                    return;
            }
        }
    }

    /** n()Ljava/util/List; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o2.m) self).h;
        o0 = ((api.java.util.LinkedHashMap) o0).values();
        o1 = "<get-values>(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = api.f7.q.Z0(o0);
        return o0;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o2.m) self).i;
        o1 = api.o2.m$b.$allocate();
        ((api.o2.m$b) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(Z)V */
    public static void p(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.m) self).n();
                    o1 = ((api.o2.m) self).j;
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.o2.m) self).D(o1, o0);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.o2.m) self).j = o0;
                    oA1 = ((api.o2.m) self).g;
                    ((api.C5.b) oA1).e(o0);
                    oA1 = ((api.o2.m) self).f;
                    o0 = ((api.o2.m) self).g;
                    ((api.androidx.lifecycle.MutableLiveData) oA1).postValue(o0);
                    return;
            }
        }
    }

    /** r()Lg5/l; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.m) self).f;
        return o0;
    }

    /** s()Lm3/L; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.m) self).i;
        return o0;
    }

    /** t(Ln0/b$a;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o2.m) self).i;
        o1 = api.o2.m$c.$allocate();
        ((api.o2.m$c) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** u(Lo2/E0;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o2.m) self).i;
        o1 = api.o2.m$d.$allocate();
        ((api.o2.m$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** v(Le4/b;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o2.m) self).i;
        o1 = api.o2.m$e.$allocate();
        ((api.o2.m$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o2.m) self).i;
        o1 = api.o2.m$f.$allocate();
        ((api.o2.m$f) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.o2.m) self).i;
        o1 = api.o2.m$g.$allocate();
        ((api.o2.m$g) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.m) self).c;
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o1 = ((api.o2.m) self).h;
                    ((api.java.util.LinkedHashMap) o1).clear();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.o2.k.class);
                    o2 = ((api.o2.m) self).h;
                    o3 = ((api.o2.k) o1).a();
                    o3 = ((api.o2.y0) o3).e();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.o2.m) self).d;
                    o1 = api.o2.n.$allocate();
                    o2 = ((api.o2.m) self).n();
                    o3 = api.java.util.LinkedHashSet.$allocate();
                    o4 = ((api.o2.m) self).h;
                    o4 = ((api.java.util.LinkedHashMap) o4).keySet();
                    ((api.java.util.LinkedHashSet) o3).$init(o4);
                    i4 = 1;
                    ((api.o2.n) o1).$init(o2, o3, i4);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    return;
            }
        }
    }

    /** z(Lo2/A0;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        arg1 = api.f7.q.e(arg1);
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        api.o2.m.B(self, arg1, i2, i0, o1);
        return;
    }
}
