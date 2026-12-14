package lowered.W7;

/** W7.f$b */
public final class f$b {
    /** Lz8/i; */
    public Object d;
    /** LW7/f; */
    public Object e;

    /** <init>(LW7/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.W7.f$b) self).e = arg1;
        o0 = api.W7.f.I0(arg1);
        o0 = ((api.V7.g) o0).e();
        ((api.A8.b) self).$init(o0);
        o0 = api.W7.f.I0(arg1);
        o0 = ((api.V7.g) o0).e();
        o1 = api.W7.f$b$a.$allocate();
        ((api.W7.f$b$a) o1).$init(arg1);
        arg1 = ((api.z8.n) o0).f(o1);
        ((api.W7.f$b) self).d = arg1;
        return;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.f$b) self).d;
        o0 = ((api.t7.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** h()Ljava/util/Collection; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.f$b) self).e;
                    o0 = ((api.W7.f) o0).M0();
                    o0 = ((api.Z7.g) o0).p();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o3 = ((api.W7.f$b) self).x();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 10; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.Z7.j.class);
                    o6 = ((api.W7.f$b) self).e;
                    o6 = api.W7.f.I0(o6);
                    o6 = ((api.V7.g) o6).g();
                    o7 = api.A8.s0.SUPERTYPE;
                    i11 = 7;
                    i12 = 0;
                    o12 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o7 = api.X7.b.b(o7, i8, i9, o10, i11, o12);
                    o6 = ((api.X7.d) o6).o(o4, o7);
                    o7 = ((api.W7.f$b) self).e;
                    o7 = api.W7.f.I0(o7);
                    o7 = ((api.V7.g) o7).a();
                    o7 = ((api.V7.b) o7).r();
                    o8 = ((api.W7.f$b) self).e;
                    o8 = api.W7.f.I0(o8);
                    o6 = ((api.a8.l) o7).h(o6, o8);
                    o7 = ((api.A8.G) o6).J0();
                    o7 = ((api.A8.h0) o7).r();
                    i7 = (o7 instanceof api.J7.K$b ? 1 : 0);
                    if (i7 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o2).add(o4);
                case 4:
                    o4 = ((api.A8.G) o6).J0();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o5 = ((api.A8.G) o3).J0();
                case 6:
                    i4 = api.kotlin.jvm.internal.p.b(o4, o5);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    i4 = api.G7.h.b0(o6);
                    if (i4 != 0) { block = 1; continue; }
                case 9:
                    ((api.java.util.ArrayList) o1).add(o6);
                    block = 1; continue;
                case 10:
                    o0 = ((api.W7.f$b) self).e;
                    o0 = api.W7.f.H0(o0);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o4 = ((api.W7.f$b) self).e;
                    o4 = api.I7.m.a(o0, o4);
                    o4 = ((api.A8.o0) o4).c();
                    o0 = ((api.J7.e) o0).r();
                    o5 = api.A8.x0.INVARIANT;
                    o5 = ((api.A8.q0) o4).p(o0, o5);
                case 12:
                    api.K8.a.a(o1, o5);
                    api.K8.a.a(o1, o3);
                    i0 = ((api.java.util.Collection) o2).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    o0 = ((api.W7.f$b) self).e;
                    o0 = api.W7.f.I0(o0);
                    o0 = ((api.V7.g) o0).a();
                    o0 = ((api.V7.b) o0).c();
                    o3 = ((api.W7.f$b) self).w();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o2, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 14:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.Z7.x.class);
                    o6 = "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType";
                    api.kotlin.jvm.internal.p.e(o5, o6);
                    o5 = bridge.Runtime.cast(o5, api.Z7.j.class);
                    o5 = ((api.Z7.j) o5).r();
                    ((api.java.util.Collection) o4).add(o5);
                    block = 14; continue;
                case 16:
                    ((api.w8.r) o0).a(o3, o4);
                case 17:
                    i0 = ((api.java.util.Collection) o1).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = api.f7.q.Z0(o1);
                    block = 20; continue;
                case 19:
                    o0 = ((api.W7.f$b) self).e;
                    o0 = api.W7.f.I0(o0);
                    o0 = ((api.V7.g) o0).d();
                    o0 = ((api.J7.H) o0).o();
                    o0 = ((api.G7.h) o0).i();
                    o0 = api.f7.q.e(o0);
                case 20:
                    return o0;
            }
        }
    }

    /** l()LJ7/e0; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.f$b) self).e;
        o0 = api.W7.f.I0(o0);
        o0 = ((api.V7.g) o0).a();
        o0 = ((api.V7.b) o0).v();
        return o0;
    }

    /** r()LJ7/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.f$b) self).w();
        return o0;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.W7.f$b) self).e;
        o0 = ((api.M7.a) o0).getName();
        o0 = ((api.i8.f) o0).d();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }

    /** w()LJ7/e; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.f$b) self).e;
        return o0;
    }

    /** x()LA8/G; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.f$b) self).y();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i2 = ((api.i8.c) o0).d();
                    if (i2 != 0) { block = 4; continue; }
                case 2:
                    o2 = api.G7.k.x;
                    i2 = ((api.i8.c) o0).i(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    if (o0 != null) { block = 8; continue; }
                case 6:
                    o2 = api.S7.m.a;
                    o3 = ((api.W7.f$b) self).e;
                    o3 = api.q8.c.l(o3);
                    o2 = ((api.S7.m) o2).b(o3);
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    return o1;
                case 8:
                    o2 = o0;
                case 9:
                    o3 = ((api.W7.f$b) self).e;
                    o3 = api.W7.f.I0(o3);
                    o3 = ((api.V7.g) o3).d();
                    o4 = api.R7.d.FROM_JAVA_LOADER;
                    o2 = api.q8.c.w(o3, o2, o4);
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o3 = ((api.J7.h) o2).h();
                    o3 = ((api.A8.h0) o3).getParameters();
                    i3 = ((api.java.util.List) o3).size();
                    o4 = ((api.W7.f$b) self).e;
                    o4 = ((api.W7.f) o4).h();
                    o4 = ((api.A8.h0) o4).getParameters();
                    o5 = "getParameters(...)";
                    api.kotlin.jvm.internal.p.f(o4, o5);
                    i5 = ((api.java.util.List) o4).size();
                    i6 = 10;
                    if (i5 != i3) { block = 15; continue; }
                case 12:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(o4, i6);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 22; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.J7.g0.class);
                    o4 = api.A8.n0.$allocate();
                    o5 = api.A8.x0.INVARIANT;
                    o3 = ((api.J7.h) o3).r();
                    ((api.A8.n0) o4).$init(o5, o3);
                    ((api.java.util.Collection) o0).add(o4);
                    block = 13; continue;
                case 15:
                    i7 = 1;
                    if (i5 != i7) { block = 23; continue; }
                case 16:
                    if (i3 <= i7) { block = 23; continue; }
                case 17:
                    if (o0 != null) { block = 23; continue; }
                case 18:
                    o0 = api.A8.n0.$allocate();
                    o1 = api.A8.x0.INVARIANT;
                    o4 = api.f7.q.M0(o4);
                    o4 = bridge.Runtime.cast(o4, api.J7.g0.class);
                    o4 = ((api.J7.h) o4).r();
                    ((api.A8.n0) o0).$init(o1, o4);
                    o1 = api.z7.h.$allocate();
                    ((api.z7.h) o1).$init(i7, i3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = api.f7.q.x(o1, i6);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 19:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.f7.I.class);
                    ((api.f7.I) o4).nextInt();
                    ((api.java.util.Collection) o3).add(o0);
                    block = 19; continue;
                case 21:
                    o0 = o3;
                case 22:
                    o1 = api.A8.d0.i;
                    o1 = ((api.A8.d0$a) o1).i();
                    o0 = api.A8.H.g(o1, o2, o0);
                    return o0;
                case 23:
                    return o1;
            }
        }
    }

    /** y()Li8/c; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.f$b) self).e;
                    o0 = ((api.W7.f) o0).getAnnotations();
                    o1 = api.S7.B.r;
                    o2 = "PURELY_IMPLEMENTS_ANNOTATION";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o0 = ((api.K7.g) o0).f(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.K7.c) o0).a();
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = api.f7.q.N0(o0);
                    i2 = (o0 instanceof api.o8.v ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.o8.v.class);
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    if (o0 == null) { block = 11; continue; }
                case 6:
                    o0 = ((api.o8.g) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i2 = api.i8.e.e(o0);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    o1 = api.i8.c.$allocate();
                    ((api.i8.c) o1).$init(o0);
                case 11:
                    return o1;
            }
        }
    }
}
