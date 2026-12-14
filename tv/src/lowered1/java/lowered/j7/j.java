package lowered.j7;

/** j7.j */
public final class j {
    /** Lj7/j$a; */
    public static Object b;
    /** Ljava/util/Set; */
    public static Object c;
    /** Ljava/util/Set; */
    public static Object d;
    /** Lp7/e; */
    public static Object e;
    /** Lp7/e; */
    public static Object f;
    /** Lp7/e; */
    public static Object g;
    /** LE7/k; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.j7.j$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j7.j$a) o0).$init(o1);
        api.j7.j.b = o0;
        o0 = api.k7.a$a.CLASS;
        o0 = api.n6.V.c(o0);
        api.j7.j.c = o0;
        o0 = api.k7.a$a.FILE_FACADE;
        o1 = api.k7.a$a.MULTIFILE_CLASS_PART;
        o0 = new api.k7.a$a[] {(api.k7.a$a) o0, (api.k7.a$a) o1};
        o0 = api.n6.V.i(o0);
        api.j7.j.d = o0;
        o0 = api.p7.e.$allocate();
        i1 = 2;
        i2 = 1;
        o1 = new int[] {i2, i2, i1};
        ((api.p7.e) o0).$init(o1);
        api.j7.j.e = o0;
        o0 = api.p7.e.$allocate();
        i1 = 11;
        o1 = new int[] {i2, i2, i1};
        ((api.p7.e) o0).$init(o1);
        api.j7.j.f = o0;
        o0 = api.p7.e.$allocate();
        i1 = 13;
        o1 = new int[] {i2, i2, i1};
        ((api.p7.e) o0).$init(o1);
        api.j7.j.g = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lp7/e; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.j7.j.g;
        return o0;
    }

    /** b(LR6/L;Lj7/t;)LB7/h; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "kotlinClass";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.j7.j.d;
                    o0 = ((api.j7.j) self).k(arg2, o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.j7.t) arg2).b();
                    o2 = ((api.k7.a) o2).g();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    try {
                        o0 = api.p7.i.m(o0, o2);
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 12; continue;
                case 6:
                    o0 = caughtError;
                    block = 9; continue;
                case 7:
                    o0 = caughtError;
                case 8:
                    try {
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Could not read data from ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.j7.t) arg2).getLocation();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.lang.IllegalStateException) o2).$init(o3, o0);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    i2 = ((api.j7.j) self).g();
                    if (i2 != 0) { block = 15; continue; }
                case 10:
                    o2 = ((api.j7.t) arg2).b();
                    o2 = ((api.k7.a) o2).d();
                    o3 = ((api.j7.j) self).f();
                    i2 = ((api.p7.e) o2).h(o3);
                    if (i2 != 0) { block = 15; continue; }
                case 11:
                    o0 = o1;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    return o1;
                case 14:
                    o1 = ((api.m6.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.p7.f.class);
                    o0 = ((api.m6.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.l7.l.class);
                    o9 = api.j7.n.$allocate();
                    o6 = ((api.j7.j) self).e(arg2);
                    i7 = ((api.j7.j) self).i(arg2);
                    o8 = ((api.j7.j) self).c(arg2);
                    o2 = o9;
                    o3 = arg2;
                    o4 = o0;
                    o5 = o1;
                    ((api.j7.n) o2).$init(o3, o4, o5, o6, i7, o8);
                    o11 = api.G7.i.$allocate();
                    arg2 = ((api.j7.t) arg2).b();
                    o6 = ((api.k7.a) arg2).d();
                    o8 = ((api.j7.j) self).d();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o2 = "scope for ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append$2(o9);
                    o2 = " in ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    o10 = api.j7.j$b.e;
                    o2 = o11;
                    o3 = arg1;
                    o7 = o9;
                    o9 = arg2;
                    ((api.G7.i) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10);
                    return o11;
                case 15:
                    throw (Throwable) o0;
            }
        }
    }

    /** c(Lj7/t;)LG7/e; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j7.j) self).d();
                    o0 = ((api.E7.k) o0).g();
                    i0 = ((api.E7.l) o0).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.G7.e.STABLE;
                    block = 7; continue;
                case 2:
                    o0 = ((api.j7.t) arg1).b();
                    i0 = ((api.k7.a) o0).j();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.G7.e.FIR_UNSTABLE;
                    block = 7; continue;
                case 4:
                    arg1 = ((api.j7.t) arg1).b();
                    iA1 = ((api.k7.a) arg1).k();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.G7.e.IR_UNSTABLE;
                    block = 7; continue;
                case 6:
                    arg1 = api.G7.e.STABLE;
                case 7:
                    return arg1;
            }
        }
    }

    /** d()LE7/k; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j7.j) self).a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "components";
                    api.kotlin.jvm.internal.p.w(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** e(Lj7/t;)LE7/t; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j7.j) self).g();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.j7.t) arg1).b();
                    o0 = ((api.k7.a) o0).d();
                    o1 = ((api.j7.j) self).f();
                    i0 = ((api.p7.e) o0).h(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.E7.t.$allocate();
                    o1 = ((api.j7.t) arg1).b();
                    o2 = ((api.k7.a) o1).d();
                    o3 = api.p7.e.i;
                    o4 = ((api.j7.j) self).f();
                    o1 = ((api.j7.j) self).f();
                    o5 = ((api.j7.t) arg1).b();
                    o5 = ((api.k7.a) o5).d();
                    i5 = ((api.p7.e) o5).j();
                    o5 = ((api.p7.e) o1).k(i5);
                    o6 = ((api.j7.t) arg1).getLocation();
                    o7 = ((api.j7.t) arg1).j();
                    o1 = o0;
                    ((api.E7.t) o1).$init(o2, o3, o4, o5, o6, o7);
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f()Lp7/e; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j7.j) self).d();
        o0 = ((api.E7.k) o0).g();
        o0 = api.S7.c.a(o0);
        return o0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.j7.j) self).d();
        o0 = ((api.E7.k) o0).g();
        i0 = ((api.E7.l) o0).e();
        return i0;
    }

    /** h(Lj7/t;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j7.j) self).d();
                    o0 = ((api.E7.k) o0).g();
                    i0 = ((api.E7.l) o0).c();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.j7.t) arg1).b();
                    i0 = ((api.k7.a) o0).i();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.j7.t) arg1).b();
                    arg1 = ((api.k7.a) arg1).d();
                    o0 = api.j7.j.f;
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** i(Lj7/t;)Z */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j7.j) self).d();
                    o0 = ((api.E7.k) o0).g();
                    i0 = ((api.E7.l) o0).f();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.j7.t) arg1).b();
                    i0 = ((api.k7.a) o0).i();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.j7.t) arg1).b();
                    o0 = ((api.k7.a) o0).d();
                    o1 = api.j7.j.e;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.j7.j) self).h(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** j(Lj7/t;)LE7/g; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinClass";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.j7.j.c;
                    o0 = ((api.j7.j) self).k(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.j7.t) arg1).b();
                    o2 = ((api.k7.a) o2).g();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    try {
                        o0 = api.p7.i.i(o0, o2);
                    } catch (caught.api.s7.k error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 12; continue;
                case 6:
                    o0 = caughtError;
                    block = 9; continue;
                case 7:
                    o0 = caughtError;
                case 8:
                    try {
                        o2 = api.java.lang.IllegalStateException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Could not read data from ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.j7.t) arg1).getLocation();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.lang.IllegalStateException) o2).$init(o3, o0);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    i2 = ((api.j7.j) self).g();
                    if (i2 != 0) { block = 15; continue; }
                case 10:
                    o2 = ((api.j7.t) arg1).b();
                    o2 = ((api.k7.a) o2).d();
                    o3 = ((api.j7.j) self).f();
                    i2 = ((api.p7.e) o2).h(o3);
                    if (i2 != 0) { block = 15; continue; }
                case 11:
                    o0 = o1;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    return o1;
                case 14:
                    o1 = ((api.m6.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.p7.f.class);
                    o0 = ((api.m6.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.l7.c.class);
                    o2 = api.j7.v.$allocate();
                    o3 = ((api.j7.j) self).e(arg1);
                    i4 = ((api.j7.j) self).i(arg1);
                    o5 = ((api.j7.j) self).c(arg1);
                    ((api.j7.v) o2).$init(arg1, o3, i4, o5);
                    o3 = api.E7.g.$allocate();
                    arg1 = ((api.j7.t) arg1).b();
                    arg1 = ((api.k7.a) arg1).d();
                    ((api.E7.g) o3).$init(o1, o0, arg1, o2);
                    return o3;
                case 15:
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Lj7/t;Ljava/util/Set;)[Ljava/lang/String; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.j7.t) arg1).b();
                    o0 = ((api.k7.a) arg1).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.k7.a) arg1).b();
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.k7.a) arg1).c();
                    iA1 = ((api.java.util.Set) arg2).contains(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    return o0;
            }
        }
    }

    /** l(Lj7/t;)LR6/e; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinClass";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.j7.j) self).j(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o1 = ((api.j7.j) self).d();
                    o1 = ((api.E7.k) o1).f();
                    arg1 = ((api.j7.t) arg1).j();
                    arg1 = ((api.E7.i) o1).d(arg1, o0);
                    return arg1;
            }
        }
    }

    /** m(LE7/k;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.j7.j) self).a = arg1;
        return;
    }

    /** n(Lj7/h;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "components";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.j7.h) arg1).a();
        ((api.j7.j) self).m(arg1);
        return;
    }
}
