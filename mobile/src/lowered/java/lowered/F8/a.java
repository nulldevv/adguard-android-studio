package lowered.F8;

/** F8.a */
public final class a {

    /** a(LA8/G;)LA8/l0; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A8.n0.$allocate();
        ((api.A8.n0) o0).$init(arg1);
        return o0;
    }

    /** b(LA8/G;Lkotlin/jvm/functions/Function1;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        iA0 = api.A8.t0.c(arg1, arg2);
        return iA0;
    }

    /** c(LA8/G;LA8/h0;Ljava/util/Set;)Z */
    public static int c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.G) arg1).J0();
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.A8.G) arg1).J0();
                    o0 = ((api.A8.h0) o0).r();
                    i2 = (o0 instanceof api.J7.i ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.J7.i.class);
                    block = 5; continue;
                case 4:
                    o0 = o3;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.J7.i) o0).t();
                    block = 8; continue;
                case 7:
                    o0 = o3;
                case 8:
                    arg1 = ((api.A8.G) arg1).H0();
                    arg1 = api.f7.q.g1(arg1);
                    i2 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.Collection.class);
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    i1 = i4;
                    block = 23; continue;
                case 11:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.f7.F.class);
                    i5 = ((api.f7.F) o2).a();
                    o2 = ((api.f7.F) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.A8.l0.class);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o5 = api.f7.q.o0(o0, i5);
                    o5 = bridge.Runtime.cast(o5, api.J7.g0.class);
                    block = 16; continue;
                case 15:
                    o5 = o3;
                case 16:
                    if (o5 == null) { block = 20; continue; }
                case 17:
                    if (arg3 == null) { block = 20; continue; }
                case 18:
                    i5 = ((api.java.util.Set) arg3).contains(o5);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    block = 12; continue;
                case 20:
                    i5 = ((api.A8.l0) o2).b();
                    if (i5 == 0) { block = 22; continue; }
                case 21:
                    block = 12; continue;
                case 22:
                    o2 = ((api.A8.l0) o2).getType();
                    o5 = "getType(...)";
                    api.kotlin.jvm.internal.p.f(o2, o5);
                    i2 = api.F8.a.c(o2, arg2, arg3);
                    if (i2 == 0) { block = 12; continue; }
                case 23:
                    return i1;
            }
        }
    }

    /** d(LA8/G;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.F8.a$a.e;
        iA0 = api.F8.a.b(arg1, o0);
        return iA0;
    }

    /** e(LA8/G;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.F8.a$b.e;
        iA0 = api.A8.t0.c(arg1, o0);
        return iA0;
    }

    /** f(LA8/G;LA8/x0;LJ7/g0;)LA8/l0; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "projectionKind";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.A8.n0.$allocate();
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.J7.g0) arg3).n();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    if (arg3 != arg2) { block = 5; continue; }
                case 4:
                    arg2 = api.A8.x0.INVARIANT;
                case 5:
                    ((api.A8.n0) o0).$init(arg2, arg1);
                    return o0;
            }
        }
    }

    /** g(LA8/G;Ljava/util/Set;)Ljava/util/Set; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        api.F8.a.h(arg1, arg1, o0, arg2);
        return o0;
    }

    /** h(LA8/G;LA8/G;Ljava/util/Set;Ljava/util/Set;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.G) arg1).J0();
                    o0 = ((api.A8.h0) o0).r();
                    i1 = (o0 instanceof api.J7.g0 ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.A8.G) arg1).J0();
                    o1 = ((api.A8.G) arg2).J0();
                    iA0 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    ((api.java.util.Collection) arg3).add(o0);
                    block = 28; continue;
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.J7.g0.class);
                    arg1 = ((api.J7.g0) o0).getUpperBounds();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 28; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.A8.G.class);
                    api.kotlin.jvm.internal.p.d(o0);
                    api.F8.a.h(o0, arg2, arg3, arg4);
                    block = 4; continue;
                case 6:
                    o0 = ((api.A8.G) arg1).J0();
                    o0 = ((api.A8.h0) o0).r();
                    i1 = (o0 instanceof api.J7.i ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.J7.i.class);
                    block = 9; continue;
                case 8:
                    o0 = o2;
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.J7.i) o0).t();
                    block = 12; continue;
                case 11:
                    o0 = o2;
                case 12:
                    arg1 = ((api.A8.G) arg1).H0();
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 13:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 28; continue; }
                case 14:
                    i3 = i1 + 1;
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.A8.l0.class);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = api.f7.q.o0(o0, i1);
                    o1 = bridge.Runtime.cast(o1, api.J7.g0.class);
                    block = 17; continue;
                case 16:
                    o1 = o2;
                case 17:
                    if (o1 == null) { block = 21; continue; }
                case 18:
                    if (arg4 == null) { block = 21; continue; }
                case 19:
                    i1 = ((api.java.util.Set) arg4).contains(o1);
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    block = 27; continue;
                case 21:
                    i1 = ((api.A8.l0) o4).b();
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    block = 27; continue;
                case 23:
                    o1 = ((api.A8.l0) o4).getType();
                    o1 = ((api.A8.G) o1).J0();
                    o1 = ((api.A8.h0) o1).r();
                    i1 = api.f7.q.b0(arg3, o1);
                    if (i1 != 0) { block = 27; continue; }
                case 24:
                    o1 = ((api.A8.l0) o4).getType();
                    o1 = ((api.A8.G) o1).J0();
                    o5 = ((api.A8.G) arg2).J0();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o5);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    o1 = ((api.A8.l0) o4).getType();
                    o4 = "getType(...)";
                    api.kotlin.jvm.internal.p.f(o1, o4);
                    api.F8.a.h(o1, arg2, arg3, arg4);
                case 27:
                    i1 = i3;
                    block = 13; continue;
                case 28:
                    return;
            }
        }
    }

    /** i(LA8/G;)LG7/h; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.A8.G) arg1).J0();
        arg1 = ((api.A8.h0) arg1).o();
        o0 = "getBuiltIns(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** j(LJ7/g0;)LA8/G; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.J7.g0) arg1).getUpperBounds();
                    o1 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.java.util.Collection) o0).isEmpty();
                    o0 = ((api.J7.g0) arg1).getUpperBounds();
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.A8.G.class);
                    o4 = ((api.A8.G) o4).J0();
                    o4 = ((api.A8.h0) o4).r();
                    i5 = (o4 instanceof api.J7.e ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o3 = o4;
                    o3 = bridge.Runtime.cast(o3, api.J7.e.class);
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o4 = ((api.J7.e) o3).j();
                    o5 = api.J7.f.INTERFACE;
                    if (o4 == o5) { block = 1; continue; }
                case 7:
                    o3 = ((api.J7.e) o3).j();
                    o4 = api.J7.f.ANNOTATION_CLASS;
                    if (o3 == o4) { block = 1; continue; }
                case 8:
                    o3 = o2;
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.A8.G.class);
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.J7.g0) arg1).getUpperBounds();
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    arg1 = api.f7.q.l0(arg1);
                    o0 = "first(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.A8.G.class);
                case 11:
                    return o3;
            }
        }
    }

    /** k(LJ7/g0;)Z */
    public static int k(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        o0 = "typeParameter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 6;
        iA0 = api.F8.a.m(arg1, o0, o0, i1, o0);
        return iA0;
    }

    /** l(LJ7/g0;LA8/h0;Ljava/util/Set;)Z */
    public static int l(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeParameter";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.J7.g0) arg1).getUpperBounds();
                    o1 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.G.class);
                    api.kotlin.jvm.internal.p.d(o1);
                    o3 = ((api.J7.h) arg1).r();
                    o3 = ((api.A8.G) o3).J0();
                    i3 = api.F8.a.c(o1, o3, arg3);
                    if (i3 == 0) { block = 4; continue; }
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.A8.G) o1).J0();
                    i1 = api.kotlin.jvm.internal.p.b(o1, arg2);
                    if (i1 == 0) { block = 4; continue; }
                case 8:
                    i2 = 1;
                case 9:
                    return i2;
            }
        }
    }

    /** m(LJ7/g0;LA8/h0;Ljava/util/Set;ILjava/lang/Object;)Z */
    public static int m(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    iA0 = api.F8.a.l(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** n(LA8/G;)Z */
    public static int n(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA0 = api.G7.h.f0(arg1);
        return iA0;
    }

    /** o(LA8/G;)Z */
    public static int o(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA0 = api.G7.h.n0(arg1);
        return iA0;
    }

    /** p(LA8/G;)Z */
    public static int p(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.A8.e ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.A8.p ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.p.class);
                    arg1 = ((api.A8.p) arg1).V0();
                    iA0 = (arg1 instanceof api.A8.e ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                case 6:
                    return iA0;
            }
        }
    }

    /** q(LA8/G;)Z */
    public static int q(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.A8.X ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.A8.p ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.p.class);
                    arg1 = ((api.A8.p) arg1).V0();
                    iA0 = (arg1 instanceof api.A8.X ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                case 6:
                    return iA0;
            }
        }
    }

    /** r(LA8/G;LA8/G;)Z */
    public static int r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "superType";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.B8.e.a;
        iA0 = ((api.B8.e) o0).b(arg1, arg2);
        return iA0;
    }

    /** s(LJ7/h;)Z */
    public static int s(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.J7.g0 ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.g0.class);
                    arg1 = ((api.J7.n) arg1).b();
                    iA0 = (arg1 instanceof api.J7.f0 ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** t(LA8/G;)Z */
    public static int t(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA0 = api.A8.t0.m(arg1);
        return iA0;
    }

    /** u(LA8/G;)Z */
    public static int u(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.C8.h ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.C8.h.class);
                    arg1 = ((api.C8.h) arg1).T0();
                    iA0 = ((api.C8.j) arg1).isUnresolved();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** v(LA8/G;)LA8/G; */
    public static Object v(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.A8.t0.n(arg1);
        o0 = "makeNotNullable(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** w(LA8/G;)LA8/G; */
    public static Object w(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.A8.t0.o(arg1);
        o0 = "makeNullable(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** x(LA8/G;LK7/g;)LA8/G; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "newAnnotations";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.A8.G) arg1).getAnnotations();
                    i0 = ((api.K7.g) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.K7.g) arg2).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    o0 = ((api.A8.G) arg1).M0();
                    arg1 = ((api.A8.G) arg1).I0();
                    arg1 = api.A8.e0.a(arg1, arg2);
                    arg1 = ((api.A8.w0) o0).P0(arg1);
                    return arg1;
            }
        }
    }

    /** y(LA8/G;)LA8/G; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.A8.G) arg1).M0();
                    i0 = (arg1 instanceof api.A8.A ? 1 : 0);
                    i1 = 2;
                    i2 = 10;
                    o3 = "getParameters(...)";
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.A8.A.class);
                    o5 = ((api.A8.A) o0).R0();
                    o6 = ((api.A8.G) o5).J0();
                    o6 = ((api.A8.h0) o6).getParameters();
                    i6 = ((api.java.util.List) o6).isEmpty();
                    if (i6 != 0) { block = 8; continue; }
                case 2:
                    o6 = ((api.A8.G) o5).J0();
                    o6 = ((api.A8.h0) o6).r();
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o6 = ((api.A8.G) o5).J0();
                    o6 = ((api.A8.h0) o6).getParameters();
                    api.kotlin.jvm.internal.p.f(o6, o3);
                    o7 = api.java.util.ArrayList.$allocate();
                    i8 = api.f7.q.x(o6, i2);
                    ((api.java.util.ArrayList) o7).$init(i8);
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 5:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 7; continue; }
                case 6:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o8 = bridge.Runtime.cast(o8, api.J7.g0.class);
                    o9 = api.A8.V.$allocate();
                    ((api.A8.V) o9).$init(o8);
                    ((api.java.util.Collection) o7).add(o9);
                    block = 5; continue;
                case 7:
                    o5 = api.A8.p0.f(o5, o7, o4, i1, o4);
                case 8:
                    o0 = ((api.A8.A) o0).S0();
                    o6 = ((api.A8.G) o0).J0();
                    o6 = ((api.A8.h0) o6).getParameters();
                    i6 = ((api.java.util.List) o6).isEmpty();
                    if (i6 != 0) { block = 15; continue; }
                case 9:
                    o6 = ((api.A8.G) o0).J0();
                    o6 = ((api.A8.h0) o6).r();
                    if (o6 != null) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    o6 = ((api.A8.G) o0).J0();
                    o6 = ((api.A8.h0) o6).getParameters();
                    api.kotlin.jvm.internal.p.f(o6, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o6, i2);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o2 = ((api.java.lang.Iterable) o6).iterator();
                case 12:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o6 = bridge.Runtime.cast(o6, api.J7.g0.class);
                    o7 = api.A8.V.$allocate();
                    ((api.A8.V) o7).$init(o6);
                    ((api.java.util.Collection) o3).add(o7);
                    block = 12; continue;
                case 14:
                    o0 = api.A8.p0.f(o0, o3, o4, i1, o4);
                case 15:
                    o0 = api.A8.H.d(o5, o0);
                    block = 24; continue;
                case 16:
                    i0 = (arg1 instanceof api.A8.O ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 17:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.A8.O.class);
                    o5 = ((api.A8.G) o0).J0();
                    o5 = ((api.A8.h0) o5).getParameters();
                    i5 = ((api.java.util.List) o5).isEmpty();
                    if (i5 != 0) { block = 24; continue; }
                case 18:
                    o5 = ((api.A8.G) o0).J0();
                    o5 = ((api.A8.h0) o5).r();
                    if (o5 != null) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    o5 = ((api.A8.G) o0).J0();
                    o5 = ((api.A8.h0) o5).getParameters();
                    api.kotlin.jvm.internal.p.f(o5, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o5, i2);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o2 = ((api.java.lang.Iterable) o5).iterator();
                case 21:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.J7.g0.class);
                    o6 = api.A8.V.$allocate();
                    ((api.A8.V) o6).$init(o5);
                    ((api.java.util.Collection) o3).add(o6);
                    block = 21; continue;
                case 23:
                    o0 = api.A8.p0.f(o0, o3, o4, i1, o4);
                case 24:
                    arg1 = api.A8.v0.b(o0, arg1);
                    return arg1;
                case 25:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** z(LA8/G;)Z */
    public static int z(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.F8.a$c.e;
        iA0 = api.F8.a.b(arg1, o0);
        return iA0;
    }
}
