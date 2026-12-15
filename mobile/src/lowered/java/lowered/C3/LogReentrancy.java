package lowered.C3;

/** LogReentrancy.android.kt (C3.m) */
public final class LogReentrancy {
    /** LC3/m; */
    public static Object a;
    /** Ljava/lang/ThreadLocal; */
    public static Object managerDepth;
    /** Ljava/lang/ThreadLocal; */
    public static Object deliveries;
    /** Ljava/lang/ThreadLocal; */
    public static Object labelReads;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C3.LogReentrancy.$allocate();
        ((api.C3.LogReentrancy) o0).$init();
        api.C3.LogReentrancy.a = o0;
        o0 = api.C3.j.$allocate();
        ((api.C3.j) o0).$init();
        o0 = api.java.lang.ThreadLocal.withInitial(o0);
        api.C3.LogReentrancy.managerDepth = o0;
        o0 = api.C3.k.$allocate();
        ((api.C3.k) o0).$init();
        o0 = api.java.lang.ThreadLocal.withInitial(o0);
        api.C3.LogReentrancy.deliveries = o0;
        o0 = api.C3.l.$allocate();
        ((api.C3.l) o0).$init();
        o0 = api.java.lang.ThreadLocal.withInitial(o0);
        api.C3.LogReentrancy.labelReads = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.C3.LogReentrancy.p();
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.C3.LogReentrancy.o();
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.C3.LogReentrancy.d();
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        return o0;
    }

    /** o()Ljava/util/List; */
    public static Object o() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        return o0;
    }

    /** p()Ljava/lang/Integer; */
    public static Object p() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.java.lang.Integer.valueOf(i0);
        return o0;
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object owner) throws Throwable {
        Object o0 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        o0 = api.C3.LogReentrancy.deliveries;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        ((api.java.util.List) o0).add(owner);
        return;
    }

    /** f(Ljava/lang/Object;)V */
    public static void f(Object self, Object owner) throws Throwable {
        Object o0 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        o0 = api.C3.LogReentrancy.labelReads;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        ((api.java.util.List) o0).add(owner);
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C3.LogReentrancy.managerDepth;
        o1 = ((api.java.lang.ThreadLocal) o0).get();
        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
        i1 = ((api.java.lang.Number) o1).intValue();
        i1 = i1 + 1;
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.java.lang.ThreadLocal) o0).set(o1);
        return;
    }

    /** h(Ljava/lang/Object;)V */
    public static void h(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        o0 = api.C3.LogReentrancy.deliveries;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o1 = "get(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        ((api.C3.LogReentrancy) self).q(o0, owner);
        return;
    }

    /** i(Ljava/lang/Object;)V */
    public static void i(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        o0 = api.C3.LogReentrancy.labelReads;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o1 = "get(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        ((api.C3.LogReentrancy) self).q(o0, owner);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.LogReentrancy.managerDepth;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i2 = ((api.java.lang.Integer) o1).intValue();
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i1 = i1 + -1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                    return;
            }
        }
    }

    /** k(Ljava/util/List;Ljava/lang/Object;)Z */
    public static int k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    if (o0 != arg2) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    return i1;
            }
        }
    }

    /** l(Ljava/lang/Object;)Z */
    public static int l(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        o0 = api.C3.LogReentrancy.deliveries;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o1 = "get(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        iA1 = ((api.C3.LogReentrancy) self).k(o0, owner);
        return iA1;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.LogReentrancy.managerDepth;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** n(Ljava/lang/Object;)Z */
    public static int n(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        o0 = api.C3.LogReentrancy.labelReads;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o1 = "get(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        iA1 = ((api.C3.LogReentrancy) self).k(o0, owner);
        return iA1;
    }

    /** q(Ljava/util/List;Ljava/lang/Object;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.f7.q.o(arg1);
                case 1:
                    i1 = -1;
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    if (o1 != arg2) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) arg1).remove(i0);
                    block = 5; continue;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }
}
