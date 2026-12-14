package lowered.X7;

/** X7.d */
public final class d {
    /** LV7/g; */
    public Object a;
    /** LV7/k; */
    public Object b;
    /** LX7/f; */
    public Object c;
    /** LA8/k0; */
    public Object d;

    /** <init>(LV7/g;LV7/k;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "c";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "typeParameterResolver";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.X7.d) self).a = arg1;
        ((api.X7.d) self).b = arg2;
        arg1 = api.X7.f.$allocate();
        ((api.X7.f) arg1).$init();
        ((api.X7.d) self).c = arg1;
        arg2 = api.A8.k0.$allocate();
        i0 = 0;
        o0 = null;
        i1 = 2;
        ((api.A8.k0) arg2).$init(arg1, o0, i1, o0);
        ((api.X7.d) self).d = arg2;
        return;
    }

    /** a(LX7/d;)LA8/k0; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.X7.d) arg1).d;
        return arg1;
    }

    /** l(LX7/d;LZ7/f;LX7/a;ZILjava/lang/Object;)LA8/G; */
    public static Object l(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    arg1 = ((api.X7.d) arg1).k(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** n(LZ7/j;)LC8/h; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.C8.j.UNRESOLVED_JAVA_CLASS;
        arg1 = ((api.Z7.j) arg1).r();
        arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1};
        arg1 = api.C8.k.d(o0, arg1);
        return arg1;
    }

    /** b(LZ7/j;LJ7/e;)Z */
    public static int b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.Z7.j) arg1).F();
                    arg1 = api.f7.q.y0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.x.class);
                    iA1 = api.Z7.A.a(arg1);
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = api.I7.d.a;
                    arg1 = ((api.I7.d) arg1).b(arg2);
                    arg1 = ((api.J7.h) arg1).h();
                    arg1 = ((api.A8.h0) arg1).getParameters();
                    arg2 = "getParameters(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg1 = api.f7.q.y0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.g0.class);
                    if (arg1 == null) { block = 7; continue; }
                case 3:
                    arg1 = ((api.J7.g0) arg1).n();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    arg2 = api.A8.x0.OUT_VARIANCE;
                    if (arg1 == arg2) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** c(LZ7/j;LX7/a;LA8/h0;)Ljava/util/List; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z7.j) arg1).z();
                    i1 = 1;
                    o2 = "getParameters(...)";
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.Z7.j) arg1).F();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.A8.h0) arg3).getParameters();
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o0 = ((api.A8.h0) arg3).getParameters();
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.X7.d) self).d(arg1, o0, arg3, arg2);
                    return arg1;
                case 7:
                    iA2 = ((api.java.util.List) o0).size();
                    arg3 = ((api.Z7.j) arg1).F();
                    iA3 = ((api.java.util.List) arg3).size();
                    i1 = 10;
                    if (iA2 == iA3) { block = 12; continue; }
                case 8:
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) arg1).$init(iA2);
                    arg2 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 11; continue; }
                case 10:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.J7.g0.class);
                    o0 = api.A8.n0.$allocate();
                    o1 = api.C8.j.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
                    arg3 = ((api.J7.J) arg3).getName();
                    arg3 = ((api.i8.f) arg3).d();
                    o2 = "asString(...)";
                    api.kotlin.jvm.internal.p.f(arg3, o2);
                    arg3 = new api.java.lang.String[] {(api.java.lang.String) arg3};
                    arg3 = api.C8.k.d(o1, arg3);
                    ((api.A8.n0) o0).$init(arg3);
                    ((api.java.util.Collection) arg1).add(o0);
                    block = 9; continue;
                case 11:
                    arg1 = api.f7.q.Z0(arg1);
                    return arg1;
                case 12:
                    arg1 = ((api.Z7.j) arg1).F();
                    arg1 = api.f7.q.g1(arg1);
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) arg2).$init(iA3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 13:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 15; continue; }
                case 14:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.f7.F.class);
                    i1 = ((api.f7.F) arg3).a();
                    arg3 = ((api.f7.F) arg3).b();
                    arg3 = bridge.Runtime.cast(arg3, api.Z7.x.class);
                    ((api.java.util.List) o0).size();
                    o1 = ((api.java.util.List) o0).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.J7.g0.class);
                    o2 = api.A8.s0.COMMON;
                    i6 = 7;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = api.X7.b.b(o2, i3, i4, o5, i6, o7);
                    api.kotlin.jvm.internal.p.d(o1);
                    arg3 = ((api.X7.d) self).p(arg3, o2, o1);
                    ((api.java.util.Collection) arg2).add(arg3);
                    block = 13; continue;
                case 15:
                    arg1 = api.f7.q.Z0(arg2);
                    return arg1;
            }
        }
    }

    /** d(LZ7/j;Ljava/util/List;LA8/h0;LX7/a;)Ljava/util/List; */
    public static Object d(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.g0.class);
                    o2 = ((api.X7.a) arg4).c();
                    i3 = 0;
                    o3 = null;
                    i2 = api.F8.a.l(o1, o3, o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.A8.t0.t(o1, arg4);
                    block = 5; continue;
                case 4:
                    o8 = api.A8.J.$allocate();
                    o2 = ((api.X7.d) self).a;
                    o9 = ((api.V7.g) o2).e();
                    o10 = api.X7.d$a.$allocate();
                    o2 = o10;
                    o3 = self;
                    o4 = o1;
                    o5 = arg4;
                    o6 = arg3;
                    o7 = arg1;
                    ((api.X7.d$a) o2).$init(o3, o4, o5, o6, o7);
                    ((api.A8.J) o8).$init(o9, o10);
                    o2 = ((api.X7.d) self).c;
                    i3 = ((api.Z7.j) arg1).z();
                    o3 = ((api.X7.a) arg4).j(i3);
                    o4 = ((api.X7.d) self).d;
                    o1 = ((api.X7.f) o2).a(o1, o3, o4, o8);
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** e(LZ7/j;LX7/a;LA8/O;)LA8/O; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.A8.G) arg3).I0();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = o0;
                    block = 5; continue;
                case 4:
                    o0 = api.V7.d.$allocate();
                    o2 = ((api.X7.d) self).a;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o0;
                    o3 = arg1;
                    ((api.V7.d) o1).$init(o2, o3, i4, i5, o6);
                    o0 = api.A8.e0.b(o0);
                    block = 3; continue;
                case 5:
                    o2 = ((api.X7.d) self).f(arg1, arg2);
                    i0 = 0;
                    o0 = null;
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    i4 = ((api.X7.d) self).i(arg2);
                    if (arg3 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.A8.G) arg3).J0();
                case 9:
                    i0 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    i0 = ((api.Z7.j) arg1).z();
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    iA1 = 1;
                    arg1 = ((api.A8.O) arg3).Q0(iA1);
                    return arg1;
                case 13:
                    o3 = ((api.X7.d) self).c(arg1, arg2, o2);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.A8.H.j(o1, o2, o3, i4, o5, i6, o7);
                    return arg1;
            }
        }
    }

    /** f(LZ7/j;LX7/a;)LA8/h0; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.j) arg1).e();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.X7.d) self).g(arg1);
                    return arg1;
                case 2:
                    i1 = (o0 instanceof api.Z7.g ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.Z7.g.class);
                    o2 = ((api.Z7.g) o1).d();
                    if (o2 == null) { block = 9; continue; }
                case 4:
                    arg2 = ((api.X7.d) self).j(arg1, arg2, o2);
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = ((api.X7.d) self).a;
                    arg2 = ((api.V7.g) arg2).a();
                    arg2 = ((api.V7.b) arg2).n();
                    arg2 = ((api.V7.i) arg2).a(o1);
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    arg2 = ((api.J7.h) arg2).h();
                    if (arg2 != null) { block = 14; continue; }
                case 8:
                    arg2 = ((api.X7.d) self).g(arg1);
                    block = 14; continue;
                case 9:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Class type should have a FQ name: ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 10:
                    iA1 = (o0 instanceof api.Z7.y ? 1 : 0);
                    if (iA1 == 0) { block = 15; continue; }
                case 11:
                    arg1 = ((api.X7.d) self).b;
                    o0 = bridge.Runtime.cast(o0, api.Z7.y.class);
                    arg1 = ((api.V7.k) arg1).a(o0);
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    arg2 = ((api.J7.g0) arg1).h();
                    block = 14; continue;
                case 13:
                    iA2 = 0;
                    arg2 = null;
                case 14:
                    return arg2;
                case 15:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Unknown classifier kind: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(LZ7/j;)LA8/h0; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.i8.c.$allocate();
        arg1 = ((api.Z7.j) arg1).A();
        ((api.i8.c) o0).$init(arg1);
        arg1 = api.i8.b.m(o0);
        o0 = "topLevel(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.X7.d) self).a;
        o0 = ((api.V7.g) o0).a();
        o0 = ((api.V7.b) o0).b();
        o0 = ((api.b8.j) o0).d();
        o0 = ((api.w8.k) o0).r();
        i1 = 0;
        o1 = null;
        o1 = api.java.lang.Integer.valueOf(i1);
        o1 = api.f7.q.e(o1);
        arg1 = ((api.J7.K) o0).d(arg1, o1);
        arg1 = ((api.J7.h) arg1).h();
        o0 = "getTypeConstructor(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** h(LA8/x0;LJ7/g0;)Z */
    public static int h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.g0) arg2).n();
                    o1 = api.A8.x0.INVARIANT;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    arg2 = ((api.J7.g0) arg2).n();
                    if (arg1 == arg2) { block = 4; continue; }
                case 3:
                    i2 = 1;
                case 4:
                    return i2;
            }
        }
    }

    /** i(LX7/a;)Z */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.a) arg1).g();
                    o1 = api.X7.c.FLEXIBLE_LOWER_BOUND;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i0 = ((api.X7.a) arg1).h();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.X7.a) arg1).b();
                    o0 = api.A8.s0.SUPERTYPE;
                    if (arg1 == o0) { block = 5; continue; }
                case 4:
                    i2 = 1;
                case 5:
                    return i2;
            }
        }
    }

    /** j(LZ7/j;LX7/a;Li8/c;)LJ7/e; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.a) arg2).h();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.X7.e.a();
                    i0 = api.kotlin.jvm.internal.p.b(arg3, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.X7.d) self).a;
                    arg1 = ((api.V7.g) arg1).a();
                    arg1 = ((api.V7.b) arg1).p();
                    arg1 = ((api.G7.j) arg1).c();
                    return arg1;
                case 3:
                    o6 = api.I7.d.a;
                    o0 = ((api.X7.d) self).a;
                    o0 = ((api.V7.g) o0).d();
                    o2 = ((api.J7.H) o0).o();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = o6;
                    o1 = arg3;
                    arg3 = api.I7.d.f(o0, o1, o2, o3, i4, o5);
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    i0 = ((api.I7.d) o6).d(arg3);
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    o0 = ((api.X7.a) arg2).g();
                    o1 = api.X7.c.FLEXIBLE_LOWER_BOUND;
                    if (o0 == o1) { block = 9; continue; }
                case 7:
                    arg2 = ((api.X7.a) arg2).b();
                    o0 = api.A8.s0.SUPERTYPE;
                    if (arg2 == o0) { block = 9; continue; }
                case 8:
                    iA1 = ((api.X7.d) self).b(arg1, arg3);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.I7.d) o6).b(arg3);
                    return arg1;
                case 10:
                    return arg3;
            }
        }
    }

    /** k(LZ7/f;LX7/a;Z)LA8/G; */
    public static Object k(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "arrayType";
                    api.kotlin.jvm.internal.p.g(arg1, o1);
                    o1 = "attr";
                    api.kotlin.jvm.internal.p.g(arg2, o1);
                    o1 = ((api.Z7.f) arg1).q();
                    i2 = (o1 instanceof api.Z7.v ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.Z7.v.class);
                    block = 3; continue;
                case 2:
                    o2 = o3;
                case 3:
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.Z7.v) o2).getType();
                case 5:
                    o2 = api.V7.d.$allocate();
                    o4 = ((api.X7.d) self).a;
                    ((api.V7.d) o2).$init(o4, arg1, i0);
                    if (o3 == null) { block = 10; continue; }
                case 6:
                    arg1 = ((api.X7.d) self).a;
                    arg1 = ((api.V7.g) arg1).d();
                    arg1 = ((api.J7.H) arg1).o();
                    arg1 = ((api.G7.h) arg1).O(o3);
                    api.kotlin.jvm.internal.p.d(arg1);
                    oA3 = api.K7.k.$allocate();
                    o1 = ((api.A8.G) arg1).getAnnotations();
                    i3 = 2;
                    o3 = new api.K7.g[i3];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o3)[i4] = o1;
                    ((Object[]) o3)[i0] = o2;
                    ((api.K7.k) oA3).$init(o3);
                    arg1 = api.F8.a.x(arg1, oA3);
                    oA3 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType";
                    api.kotlin.jvm.internal.p.e(arg1, oA3);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.O.class);
                    iA2 = ((api.X7.a) arg2).h();
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg2 = ((api.A8.O) arg1).Q0(i0);
                    arg1 = api.A8.H.d(arg1, arg2);
                case 9:
                    return arg1;
                case 10:
                    o3 = api.A8.s0.COMMON;
                    i4 = ((api.X7.a) arg2).h();
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg1 = api.X7.b.b(o3, i4, i5, o6, i7, o8);
                    arg1 = ((api.X7.d) self).o(o1, arg1);
                    iA2 = ((api.X7.a) arg2).h();
                    o1 = "getArrayType(...)";
                    if (iA2 == 0) { block = 15; continue; }
                case 11:
                    if (arg3 == 0) { block = 13; continue; }
                case 12:
                    arg2 = api.A8.x0.OUT_VARIANCE;
                    block = 14; continue;
                case 13:
                    arg2 = api.A8.x0.INVARIANT;
                case 14:
                    oA3 = ((api.X7.d) self).a;
                    oA3 = ((api.V7.g) oA3).d();
                    oA3 = ((api.J7.H) oA3).o();
                    arg1 = ((api.G7.h) oA3).m(arg2, arg1, o2);
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    return arg1;
                case 15:
                    arg2 = ((api.X7.d) self).a;
                    arg2 = ((api.V7.g) arg2).d();
                    arg2 = ((api.J7.H) arg2).o();
                    oA3 = api.A8.x0.INVARIANT;
                    arg2 = ((api.G7.h) arg2).m(oA3, arg1, o2);
                    api.kotlin.jvm.internal.p.f(arg2, o1);
                    oA3 = ((api.X7.d) self).a;
                    oA3 = ((api.V7.g) oA3).d();
                    oA3 = ((api.J7.H) oA3).o();
                    o1 = api.A8.x0.OUT_VARIANCE;
                    arg1 = ((api.G7.h) oA3).m(o1, arg1, o2);
                    arg1 = ((api.A8.O) arg1).Q0(i0);
                    arg1 = api.A8.H.d(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** m(LZ7/j;LX7/a;)LA8/G; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.a) arg2).h();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.X7.a) arg2).b();
                    o1 = api.A8.s0.SUPERTYPE;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.Z7.j) arg1).z();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 10; continue; }
                case 5:
                    if (i0 != 0) { block = 10; continue; }
                case 6:
                    arg2 = ((api.X7.d) self).e(arg1, arg2, o2);
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg2 = api.X7.d.n(arg1);
                case 9:
                    return arg2;
                case 10:
                    o0 = api.X7.c.FLEXIBLE_LOWER_BOUND;
                    o0 = ((api.X7.a) arg2).l(o0);
                    o0 = ((api.X7.d) self).e(arg1, o0, o2);
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    arg1 = api.X7.d.n(arg1);
                    return arg1;
                case 12:
                    o2 = api.X7.c.FLEXIBLE_UPPER_BOUND;
                    arg2 = ((api.X7.a) arg2).l(o2);
                    arg2 = ((api.X7.d) self).e(arg1, arg2, o0);
                    if (arg2 != null) { block = 14; continue; }
                case 13:
                    arg1 = api.X7.d.n(arg1);
                    return arg1;
                case 14:
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.X7.h.$allocate();
                    ((api.X7.h) arg1).$init(o0, arg2);
                    block = 17; continue;
                case 16:
                    arg1 = api.A8.H.d(o0, arg2);
                case 17:
                    return arg1;
            }
        }
    }

    /** o(LZ7/x;LX7/a;)LA8/G; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attr";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = (arg1 instanceof api.Z7.v ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.v.class);
                    arg1 = ((api.Z7.v) arg1).getType();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.X7.d) self).a;
                    arg2 = ((api.V7.g) arg2).d();
                    arg2 = ((api.J7.H) arg2).o();
                    arg1 = ((api.G7.h) arg2).R(arg1);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.X7.d) self).a;
                    arg1 = ((api.V7.g) arg1).d();
                    arg1 = ((api.J7.H) arg1).o();
                    arg1 = ((api.G7.h) arg1).Z();
                case 4:
                    api.kotlin.jvm.internal.p.d(arg1);
                    block = 15; continue;
                case 5:
                    i0 = (arg1 instanceof api.Z7.j ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.j.class);
                    arg1 = ((api.X7.d) self).m(arg1, arg2);
                    block = 15; continue;
                case 7:
                    i0 = (arg1 instanceof api.Z7.f ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.Z7.f.class);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o3 = arg2;
                    arg1 = api.X7.d.l(o1, o2, o3, i4, i5, o6);
                    block = 15; continue;
                case 9:
                    i0 = (arg1 instanceof api.Z7.C ? 1 : 0);
                    o1 = "getDefaultBound(...)";
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.C.class);
                    arg1 = ((api.Z7.C) arg1).D();
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.X7.d) self).o(arg1, arg2);
                    if (arg1 != null) { block = 15; continue; }
                case 12:
                    arg1 = ((api.X7.d) self).a;
                    arg1 = ((api.V7.g) arg1).d();
                    arg1 = ((api.J7.H) arg1).o();
                    arg1 = ((api.G7.h) arg1).y();
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    block = 15; continue;
                case 13:
                    if (arg1 != null) { block = 16; continue; }
                case 14:
                    arg1 = ((api.X7.d) self).a;
                    arg1 = ((api.V7.g) arg1).d();
                    arg1 = ((api.J7.H) arg1).o();
                    arg1 = ((api.G7.h) arg1).y();
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                case 15:
                    return arg1;
                case 16:
                    arg2 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unsupported type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** p(LZ7/x;LX7/a;LJ7/g0;)LA8/l0; */
    public static Object p(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z7.C ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.C.class);
                    o0 = ((api.Z7.C) arg1).D();
                    i1 = ((api.Z7.C) arg1).J();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.A8.x0.OUT_VARIANCE;
                    block = 4; continue;
                case 3:
                    o1 = api.A8.x0.IN_VARIANCE;
                case 4:
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    i2 = ((api.X7.d) self).h(o1, arg3);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    arg2 = ((api.X7.d) self).a;
                    arg1 = api.S7.J.a(arg2, arg1);
                    o2 = api.A8.s0.COMMON;
                    i6 = 7;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    arg2 = api.X7.b.b(o2, i3, i4, o5, i6, o7);
                    arg2 = ((api.X7.d) self).o(o0, arg2);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o0 = api.K7.g.a;
                    o2 = ((api.A8.G) arg2).getAnnotations();
                    arg1 = api.f7.q.G0(o2, arg1);
                    arg1 = ((api.K7.g$a) o0).a(arg1);
                    arg2 = api.F8.a.x(arg2, arg1);
                case 9:
                    arg1 = api.F8.a.f(arg2, o1, arg3);
                    block = 11; continue;
                case 10:
                    arg1 = api.A8.t0.t(arg3, arg2);
                case 11:
                    api.kotlin.jvm.internal.p.d(arg1);
                    block = 13; continue;
                case 12:
                    arg3 = api.A8.n0.$allocate();
                    o0 = api.A8.x0.INVARIANT;
                    arg1 = ((api.X7.d) self).o(arg1, arg2);
                    ((api.A8.n0) arg3).$init(o0, arg1);
                    arg1 = arg3;
                case 13:
                    return arg1;
            }
        }
    }
}
