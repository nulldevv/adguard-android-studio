package lowered.f8;

/** protoTypeTableUtil.kt (f8.f) */
public final class f {

    /** a(Ld8/q;Lf8/g;)Ld8/q; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$q) arg1).k0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$q) arg1).R();
                    block = 5; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$q) arg1).l0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$q) arg1).S();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Ld8/c;Lf8/g;)Ljava/util/List; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.d8.ProtoBuf$c) arg1).y0();
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.d8.ProtoBuf$c) arg1).x0();
                    o0 = "getContextReceiverTypeIdList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o1 = ((api.f8.TypeTable) arg2).a(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** c(Ld8/i;Lf8/g;)Ljava/util/List; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.d8.ProtoBuf$i) arg1).Z();
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.d8.ProtoBuf$i) arg1).Y();
                    o0 = "getContextReceiverTypeIdList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o1 = ((api.f8.TypeTable) arg2).a(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** d(Ld8/n;Lf8/g;)Ljava/util/List; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.d8.ProtoBuf$n) arg1).Y();
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.d8.ProtoBuf$n) arg1).W();
                    o0 = "getContextReceiverTypeIdList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o1 = ((api.f8.TypeTable) arg2).a(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** e(Ld8/r;Lf8/g;)Ld8/q; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$r) arg1).e0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$r) arg1).T();
                    arg2 = "getExpandedType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    block = 4; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$r) arg1).f0();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$r) arg1).U();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "No expandedType in ProtoBuf.TypeAlias";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Ld8/q;Lf8/g;)Ld8/q; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$q) arg1).p0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$q) arg1).c0();
                    block = 5; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$q) arg1).q0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$q) arg1).d0();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** g(Ld8/i;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.d8.ProtoBuf$i) arg1).w0();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = ((api.d8.ProtoBuf$i) arg1).x0();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** h(Ld8/n;)Z */
    public static int h(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.d8.ProtoBuf$n) arg1).t0();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = ((api.d8.ProtoBuf$n) arg1).u0();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** i(Ld8/c;Lf8/g;)Ld8/q; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$c) arg1).p1();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$c) arg1).K0();
                    block = 5; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$c) arg1).q1();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$c) arg1).L0();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** j(Ld8/q;Lf8/g;)Ld8/q; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$q) arg1).s0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$q) arg1).f0();
                    block = 5; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$q) arg1).t0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$q) arg1).g0();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** k(Ld8/i;Lf8/g;)Ld8/q; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$i) arg1).w0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$i) arg1).g0();
                    block = 5; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$i) arg1).x0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$i) arg1).h0();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** l(Ld8/n;Lf8/g;)Ld8/q; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$n) arg1).t0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$n) arg1).f0();
                    block = 5; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$n) arg1).u0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$n) arg1).g0();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** m(Ld8/i;Lf8/g;)Ld8/q; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$i) arg1).y0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$i) arg1).i0();
                    arg2 = "getReturnType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    block = 4; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$i) arg1).z0();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$i) arg1).j0();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "No returnType in ProtoBuf.Function";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(Ld8/n;Lf8/g;)Ld8/q; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$n) arg1).v0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$n) arg1).h0();
                    arg2 = "getReturnType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    block = 4; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$n) arg1).w0();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$n) arg1).i0();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "No returnType in ProtoBuf.Property";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(Ld8/c;Lf8/g;)Ljava/util/List; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.d8.ProtoBuf$c) arg1).b1();
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.d8.ProtoBuf$c) arg1).a1();
                    o0 = "getSupertypeIdList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o1 = ((api.f8.TypeTable) arg2).a(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** p(Ld8/q$b;Lf8/g;)Ld8/q; */
    public static Object p(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$b$q$b) arg1).B();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$b$q$b) arg1).y();
                    block = 5; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$b$q$b) arg1).C();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$b$q$b) arg1).z();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** q(Ld8/u;Lf8/g;)Ld8/q; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$u) arg1).S();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$u) arg1).M();
                    arg2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    block = 4; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$u) arg1).T();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$u) arg1).N();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "No type in ProtoBuf.ValueParameter";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** r(Ld8/r;Lf8/g;)Ld8/q; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$r) arg1).i0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$r) arg1).b0();
                    arg2 = "getUnderlyingType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    block = 4; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$r) arg1).j0();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$r) arg1).c0();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "No underlyingType in ProtoBuf.TypeAlias";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** s(Ld8/s;Lf8/g;)Ljava/util/List; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.d8.ProtoBuf$s) arg1).S();
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.d8.ProtoBuf$s) arg1).R();
                    o0 = "getUpperBoundIdList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o1 = ((api.f8.TypeTable) arg2).a(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** t(Ld8/u;Lf8/g;)Ld8/q; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.d8.ProtoBuf$u) arg1).U();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.d8.ProtoBuf$u) arg1).O();
                    block = 5; continue;
                case 2:
                    i0 = ((api.d8.ProtoBuf$u) arg1).V();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.d8.ProtoBuf$u) arg1).P();
                    arg1 = ((api.f8.TypeTable) arg2).a(iA0);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }
}
