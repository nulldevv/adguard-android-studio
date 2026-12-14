package lowered.b8;

/** b8.j */
public final class j {
    /** Lb8/j$a; */
    public static Object b;
    /** Ljava/util/Set; */
    public static Object c;
    /** Ljava/util/Set; */
    public static Object d;
    /** Lh8/e; */
    public static Object e;
    /** Lh8/e; */
    public static Object f;
    /** Lh8/e; */
    public static Object g;
    /** Lw8/k; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.b8.j$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b8.j$a) o0).$init(o1);
        api.b8.j.b = o0;
        o0 = api.c8.a$a.CLASS;
        o0 = api.f7.V.c(o0);
        api.b8.j.c = o0;
        o0 = api.c8.a$a.FILE_FACADE;
        o1 = api.c8.a$a.MULTIFILE_CLASS_PART;
        o0 = new api.c8.a$a[] {(api.c8.a$a) o0, (api.c8.a$a) o1};
        o0 = api.f7.V.i(o0);
        api.b8.j.d = o0;
        o0 = api.h8.e.$allocate();
        i1 = 2;
        i2 = 1;
        o1 = new int[] {i2, i2, i1};
        ((api.h8.e) o0).$init(o1);
        api.b8.j.e = o0;
        o0 = api.h8.e.$allocate();
        i1 = 11;
        o1 = new int[] {i2, i2, i1};
        ((api.h8.e) o0).$init(o1);
        api.b8.j.f = o0;
        o0 = api.h8.e.$allocate();
        i1 = 13;
        o1 = new int[] {i2, i2, i1};
        ((api.h8.e) o0).$init(o1);
        api.b8.j.g = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lh8/e; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.b8.j.g;
        return o0;
    }

    /** b(LJ7/L;Lb8/t;)Lt8/h; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "kotlinClass";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.b8.j.d;
                    o0 = ((api.b8.j) self).k(arg2, o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.b8.t) arg2).b();
                    o2 = ((api.c8.a) o2).g();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    try {
                        o0 = api.h8.i.m(o0, o2);
                    } catch (caught.api.k8.k error) {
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
                        o4 = ((api.b8.t) arg2).getLocation();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.lang.IllegalStateException) o2).$init(o3, o0);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    i2 = ((api.b8.j) self).g();
                    if (i2 != 0) { block = 15; continue; }
                case 10:
                    o2 = ((api.b8.t) arg2).b();
                    o2 = ((api.c8.a) o2).d();
                    o3 = ((api.b8.j) self).f();
                    i2 = ((api.h8.e) o2).h(o3);
                    if (i2 != 0) { block = 15; continue; }
                case 11:
                    o0 = o1;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    return o1;
                case 14:
                    o1 = ((api.e7.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.h8.f.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.d8.l.class);
                    o9 = api.b8.n.$allocate();
                    o6 = ((api.b8.j) self).e(arg2);
                    i7 = ((api.b8.j) self).i(arg2);
                    o8 = ((api.b8.j) self).c(arg2);
                    o2 = o9;
                    o3 = arg2;
                    o4 = o0;
                    o5 = o1;
                    ((api.b8.n) o2).$init(o3, o4, o5, o6, i7, o8);
                    o11 = api.y8.i.$allocate();
                    arg2 = ((api.b8.t) arg2).b();
                    o6 = ((api.c8.a) arg2).d();
                    o8 = ((api.b8.j) self).d();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o2 = "scope for ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append$2(o9);
                    o2 = " in ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    o10 = api.b8.j$b.e;
                    o2 = o11;
                    o3 = arg1;
                    o7 = o9;
                    o9 = arg2;
                    ((api.y8.i) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10);
                    return o11;
                case 15:
                    throw (Throwable) o0;
            }
        }
    }

    /** c(Lb8/t;)Ly8/e; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b8.j) self).d();
                    o0 = ((api.w8.k) o0).g();
                    i0 = ((api.w8.l) o0).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.y8.e.STABLE;
                    block = 7; continue;
                case 2:
                    o0 = ((api.b8.t) arg1).b();
                    i0 = ((api.c8.a) o0).j();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.y8.e.FIR_UNSTABLE;
                    block = 7; continue;
                case 4:
                    arg1 = ((api.b8.t) arg1).b();
                    iA1 = ((api.c8.a) arg1).k();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.y8.e.IR_UNSTABLE;
                    block = 7; continue;
                case 6:
                    arg1 = api.y8.e.STABLE;
                case 7:
                    return arg1;
            }
        }
    }

    /** d()Lw8/k; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b8.j) self).a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "components";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** e(Lb8/t;)Lw8/t; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b8.j) self).g();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.b8.t) arg1).b();
                    o0 = ((api.c8.a) o0).d();
                    o1 = ((api.b8.j) self).f();
                    i0 = ((api.h8.e) o0).h(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.w8.t.$allocate();
                    o1 = ((api.b8.t) arg1).b();
                    o2 = ((api.c8.a) o1).d();
                    o3 = api.h8.e.i;
                    o4 = ((api.b8.j) self).f();
                    o1 = ((api.b8.j) self).f();
                    o5 = ((api.b8.t) arg1).b();
                    o5 = ((api.c8.a) o5).d();
                    i5 = ((api.h8.e) o5).j();
                    o5 = ((api.h8.e) o1).k(i5);
                    o6 = ((api.b8.t) arg1).getLocation();
                    o7 = ((api.b8.t) arg1).j();
                    o1 = o0;
                    ((api.w8.t) o1).$init(o2, o3, o4, o5, o6, o7);
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f()Lh8/e; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b8.j) self).d();
        o0 = ((api.w8.k) o0).g();
        o0 = api.K8.c.a(o0);
        return o0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.b8.j) self).d();
        o0 = ((api.w8.k) o0).g();
        i0 = ((api.w8.l) o0).e();
        return i0;
    }

    /** h(Lb8/t;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b8.j) self).d();
                    o0 = ((api.w8.k) o0).g();
                    i0 = ((api.w8.l) o0).c();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.b8.t) arg1).b();
                    i0 = ((api.c8.a) o0).i();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.b8.t) arg1).b();
                    arg1 = ((api.c8.a) arg1).d();
                    o0 = api.b8.j.f;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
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

    /** i(Lb8/t;)Z */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b8.j) self).d();
                    o0 = ((api.w8.k) o0).g();
                    i0 = ((api.w8.l) o0).f();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.b8.t) arg1).b();
                    i0 = ((api.c8.a) o0).i();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.b8.t) arg1).b();
                    o0 = ((api.c8.a) o0).d();
                    o1 = api.b8.j.e;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.b8.j) self).h(arg1);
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

    /** j(Lb8/t;)Lw8/g; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinClass";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.b8.j.c;
                    o0 = ((api.b8.j) self).k(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.b8.t) arg1).b();
                    o2 = ((api.c8.a) o2).g();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    try {
                        o0 = api.h8.i.i(o0, o2);
                    } catch (caught.api.k8.k error) {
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
                        o4 = ((api.b8.t) arg1).getLocation();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.lang.IllegalStateException) o2).$init(o3, o0);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    i2 = ((api.b8.j) self).g();
                    if (i2 != 0) { block = 15; continue; }
                case 10:
                    o2 = ((api.b8.t) arg1).b();
                    o2 = ((api.c8.a) o2).d();
                    o3 = ((api.b8.j) self).f();
                    i2 = ((api.h8.e) o2).h(o3);
                    if (i2 != 0) { block = 15; continue; }
                case 11:
                    o0 = o1;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    return o1;
                case 14:
                    o1 = ((api.e7.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.h8.f.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.d8.c.class);
                    o2 = api.b8.v.$allocate();
                    o3 = ((api.b8.j) self).e(arg1);
                    i4 = ((api.b8.j) self).i(arg1);
                    o5 = ((api.b8.j) self).c(arg1);
                    ((api.b8.v) o2).$init(arg1, o3, i4, o5);
                    o3 = api.w8.g.$allocate();
                    arg1 = ((api.b8.t) arg1).b();
                    arg1 = ((api.c8.a) arg1).d();
                    ((api.w8.g) o3).$init(o1, o0, arg1, o2);
                    return o3;
                case 15:
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Lb8/t;Ljava/util/Set;)[Ljava/lang/String; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.b8.t) arg1).b();
                    o0 = ((api.c8.a) arg1).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.c8.a) arg1).b();
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.c8.a) arg1).c();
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

    /** l(Lb8/t;)LJ7/e; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinClass";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.b8.j) self).j(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o1 = ((api.b8.j) self).d();
                    o1 = ((api.w8.k) o1).f();
                    arg1 = ((api.b8.t) arg1).j();
                    arg1 = ((api.w8.i) o1).d(arg1, o0);
                    return arg1;
            }
        }
    }

    /** m(Lb8/h;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "components";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.b8.h) arg1).a();
        ((api.b8.j) self).n(arg1);
        return;
    }

    /** n(Lw8/k;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.b8.j) self).a = arg1;
        return;
    }
}
