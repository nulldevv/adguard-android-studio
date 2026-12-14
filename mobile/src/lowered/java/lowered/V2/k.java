package lowered.V2;

/** V2.k */
public final class k {
    /** LV2/k$a; */
    public static Object k;
    /** Ljava/util/Set; */
    public static Object l;
    /** LG/m; */
    public Object a;
    /** Lh/l; */
    public Object b;
    /** Lz1/d; */
    public Object c;
    /** Ljava/util/Set; */
    public Object d;
    /** Ljava/util/Set; */
    public Object e;
    /** Ljava/util/Set; */
    public Object f;
    /** Ljava/util/Set; */
    public Object g;
    /** Ljava/lang/Boolean; */
    public Object h;
    /** Ljava/util/Set; */
    public Object i;
    /** Ljava/util/Set; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.k$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.V2.k$a) o0).$init(o1);
                    api.V2.k.k = o0;
                    o0 = api.V2.k$b.a;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.d3.a.class);
                    o4 = api.d3.a.ANY;
                    if (o3 != o4) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 5:
                    o0 = api.f7.q.d1(o1);
                    api.V2.k.l = o0;
                    return;
            }
        }
    }

    /** <init>(LG/m;Lh/l;Lz1/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "filterSettings";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "companiesDataProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.V2.k) self).a = arg1;
        ((api.V2.k) self).b = arg2;
        ((api.V2.k) self).c = arg3;
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.V2.k.l;
        return o0;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).o();
                    o1 = api.V2.o.None;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.G.e.WebRequest;
                    i2 = i0 ^ 1;
                    ((api.V2.k) self).t(o1, i2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.V2.k.l;
                    block = 6; continue;
                case 5:
                    o0 = api.f7.V.d();
                case 6:
                    ((api.V2.k) self).x(o0);
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).d;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.V2.k) self).a;
                    ((api.G.m) o1).o7(o0);
                case 2:
                    o0 = ((api.V2.k) self).e;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.V2.k) self).a;
                    ((api.G.m) o1).s6(o0);
                case 4:
                    o0 = ((api.V2.k) self).f;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.V2.k) self).a;
                    ((api.G.m) o1).O2(o0);
                case 6:
                    o0 = ((api.V2.k) self).g;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.V2.k) self).a;
                    ((api.G.m) o1).e2(o0);
                case 8:
                    o0 = ((api.V2.k) self).h;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = ((api.V2.k) self).a;
                    ((api.G.m) o1).fa(i0);
                case 10:
                    o0 = ((api.V2.k) self).i;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.V2.k) self).a;
                    ((api.G.m) o1).D(o0);
                case 12:
                    o0 = ((api.V2.k) self).j;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.V2.k) self).a;
                    ((api.G.m) o1).c2(o0);
                case 14:
                    return;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.k) self).c;
        o0 = ((api.z1.d) o0).c();
        return o0;
    }

    /** d()LV2/i; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        o0 = ((api.V2.k) self).g();
        o1 = api.V2.i.$allocate();
        o2 = api.G.e.Firewall;
        i2 = ((api.java.util.Set) o0).contains(o2);
        o3 = api.G.e.Connection;
        i0 = ((api.java.util.Set) o0).contains(o3);
        ((api.V2.i) o1).$init(i2, i0);
        return o1;
    }

    /** e()Ljava/util/Set; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.V2.k) self).a;
                    o0 = ((api.G.m) o0).U0();
                case 2:
                    return o0;
            }
        }
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.V2.k) self).a;
                    o0 = ((api.G.m) o0).K1();
                case 2:
                    return o0;
            }
        }
    }

    /** g()Ljava/util/Set; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).f;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.V2.k) self).a;
                    o0 = ((api.G.m) o0).S2();
                case 2:
                    return o0;
            }
        }
    }

    /** h()Ljava/util/Set; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.V2.k) self).a;
                    o0 = ((api.G.m) o0).A5();
                case 2:
                    return o0;
            }
        }
    }

    /** i()Ljava/util/Set; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.V2.k) self).a;
                    o0 = ((api.G.m) o0).T9();
                case 2:
                    return o0;
            }
        }
    }

    /** j()Ljava/util/Set; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).g;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.V2.k) self).a;
                    o0 = ((api.G.m) o0).R0();
                case 2:
                    return o0;
            }
        }
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.V2.k) self).b;
        i1 = 1;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = api.h.l$a.a(o0, i3, i1, o2);
        return o0;
    }

    /** l()Ljava/util/List; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).k();
                    o1 = ((api.V2.k) self).e();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.h.d$d.class);
                    o6 = ((api.h.d$d) o6).b();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o3);
                    if (i6 == 0) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i5 = 0;
                    o5 = null;
                case 7:
                    o5 = bridge.Runtime.cast(o5, api.h.d$d.class);
                    if (o5 == null) { block = 1; continue; }
                case 8:
                    ((api.java.util.Collection) o2).add(o5);
                    block = 1; continue;
                case 9:
                    return o2;
            }
        }
    }

    /** m()Ljava/util/List; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).c();
                    o1 = ((api.V2.k) self).f();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.t1.c.class);
                    o6 = ((api.t1.c) o6).e();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o3);
                    if (i6 == 0) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i5 = 0;
                    o5 = null;
                case 7:
                    o5 = bridge.Runtime.cast(o5, api.t1.c.class);
                    if (o5 == null) { block = 1; continue; }
                case 8:
                    ((api.java.util.Collection) o2).add(o5);
                    block = 1; continue;
                case 9:
                    return o2;
            }
        }
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).h;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.V2.k) self).a;
                    i0 = ((api.G.m) o0).z();
                case 3:
                    return i0;
            }
        }
    }

    /** o()LV2/o; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).g();
                    o1 = api.G.e.WebRequest;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    o1 = ((api.V2.k) self).j();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.util.Set) o1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = api.V2.k.l;
                    i0 = ((api.java.util.Set) o1).containsAll(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.V2.o.All;
                    block = 7; continue;
                case 5:
                    o0 = api.V2.o.Partial;
                    block = 7; continue;
                case 6:
                    o0 = api.V2.o.None;
                case 7:
                    return o0;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).d;
                    if (o0 != null) { block = 10; continue; }
                case 1:
                    o0 = ((api.V2.k) self).e;
                    if (o0 != null) { block = 10; continue; }
                case 2:
                    o0 = ((api.V2.k) self).f;
                    if (o0 != null) { block = 10; continue; }
                case 3:
                    o0 = ((api.V2.k) self).g;
                    if (o0 != null) { block = 10; continue; }
                case 4:
                    o0 = ((api.V2.k) self).h;
                    if (o0 != null) { block = 10; continue; }
                case 5:
                    o0 = ((api.V2.k) self).i;
                    if (o0 != null) { block = 10; continue; }
                case 6:
                    o0 = ((api.V2.k) self).j;
                    if (o0 != null) { block = 10; continue; }
                case 7:
                    o0 = ((api.V2.k) self).a;
                    i0 = ((api.G.m) o0).C7();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                    block = 11; continue;
                case 10:
                    i0 = 1;
                case 11:
                    return i0;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.V2.k) self).d = o0;
        ((api.V2.k) self).e = o0;
        ((api.V2.k) self).f = o0;
        ((api.V2.k) self).g = o0;
        ((api.V2.k) self).h = o0;
        ((api.V2.k) self).i = o0;
        ((api.V2.k) self).j = o0;
        o0 = ((api.V2.k) self).a;
        ((api.G.m) o0).N6();
        return;
    }

    /** r(Ljava/lang/String;Z)V */
    public static void r(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V2.k) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.V2.k) self).e();
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.f7.V.m(o0, arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.V.k(o0, arg1);
                case 5:
                    ((api.V2.k) self).i = arg1;
                    return;
            }
        }
    }

    /** s(Ljava/lang/String;Z)V */
    public static void s(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "companyName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V2.k) self).j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.V2.k) self).f();
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.f7.V.m(o0, arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.V.k(o0, arg1);
                case 5:
                    ((api.V2.k) self).j = arg1;
                    return;
            }
        }
    }

    /** t(LG/e;Z)V */
    public static void t(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V2.k) self).g();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.V.m(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.f7.V.k(o0, arg1);
                case 3:
                    ((api.V2.k) self).f = arg1;
                    return;
            }
        }
    }

    /** u(LG/f;Z)V */
    public static void u(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "origin";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V2.k) self).h();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.V.m(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.f7.V.k(o0, arg1);
                case 3:
                    ((api.V2.k) self).e = arg1;
                    return;
            }
        }
    }

    /** v(LG/g;Z)V */
    public static void v(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V2.k) self).i();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.V.m(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.f7.V.k(o0, arg1);
                case 3:
                    ((api.V2.k) self).d = arg1;
                    return;
            }
        }
    }

    /** w(Ld3/a;Z)V */
    public static void w(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V2.k) self).j();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.V.m(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.f7.V.k(o0, arg1);
                case 3:
                    ((api.V2.k) self).g = arg1;
                    arg1 = api.G.e.WebRequest;
                    oA2 = ((api.V2.k) self).j();
                    arg2 = ((api.java.util.Collection) oA2).isEmpty();
                    arg2 = arg2 ^ 1;
                    ((api.V2.k) self).t(arg1, arg2);
                    return;
            }
        }
    }

    /** x(Ljava/util/Set;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "types";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.V2.k) self).g = arg1;
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.V2.k) self).h = oA1;
        return;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.k) self).d();
                    i1 = ((api.V2.i) o0).b();
                    i2 = 1;
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.V2.i) o0).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    o1 = api.G.e.Firewall;
                    i3 = i0 ^ 1;
                    ((api.V2.k) self).t(o1, i3);
                    o1 = api.G.e.Connection;
                    i0 = i0 ^ i2;
                    ((api.V2.k) self).t(o1, i0);
                    return;
            }
        }
    }
}
