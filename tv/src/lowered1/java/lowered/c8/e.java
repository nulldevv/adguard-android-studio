package lowered.c8;

/** c8.e */
public abstract class e {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object e;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object i;
    /** Ljava/lang/Object; */
    public volatile Object _next;
    /** Ljava/lang/Object; */
    public volatile Object _prev;

    /** h()Z */
    public abstract boolean h();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "_next";
        o1 = api.c8.e.class;
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.c8.e.e = o0;
        o0 = "_prev";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.c8.e.i = o0;
        return;
    }

    /** <init>(Lc8/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.c8.e) self)._prev = arg1;
        return;
    }

    /** a(Lc8/e;)Ljava/lang/Object; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.c8.e) arg1).f();
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.c8.e.i;
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).lazySet(self, o1);
        return;
    }

    /** c()Lc8/e; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.e) self).g();
                case 1:
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.c8.e) o0).h();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.c8.e.i;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.c8.e.class);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** d()Lc8/e; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.e) self).e();
                    api.kotlin.jvm.internal.p.c(o0);
                case 1:
                    i1 = ((api.c8.e) o0).h();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.c8.e) o0).e();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = o1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** e()Lc8/e; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.e.a(self);
                    o1 = api.c8.d.a();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.c8.e.class);
                    return o0;
            }
        }
    }

    /** f()Ljava/lang/Object; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.c8.e.e;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        return o0;
    }

    /** g()Lc8/e; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.c8.e.i;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        o0 = bridge.Runtime.cast(o0, api.c8.e.class);
        return o0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.e) self).e();
                    if (o0 != null) { block = 2; continue; }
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

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.c8.e.e;
        i1 = 0;
        o1 = null;
        o2 = api.c8.d.a();
        i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
        return i0;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.c8.e) self).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.c8.e) self).c();
                    o1 = ((api.c8.e) self).d();
                    o2 = api.c8.e.i;
                case 3:
                    o3 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o2).get(o1);
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.c8.e.class);
                    if (o4 != null) { block = 5; continue; }
                case 4:
                    i4 = 0;
                    o4 = null;
                    block = 6; continue;
                case 5:
                    o4 = o0;
                case 6:
                    i3 = api.androidx.concurrent.futures.a.a(o2, o1, o3, o4);
                    if (i3 == 0) { block = 3; continue; }
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o2 = api.c8.e.e;
                    ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o2).set(o0, o1);
                case 9:
                    i2 = ((api.c8.e) o1).h();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    i1 = ((api.c8.e) o1).i();
                    if (i1 == 0) { block = 2; continue; }
                case 11:
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    i0 = ((api.c8.e) o0).h();
                    if (i0 != 0) { block = 2; continue; }
                case 13:
                    return;
            }
        }
    }

    /** l(Lc8/e;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.c8.e.e;
        i1 = 0;
        o1 = null;
        iA1 = api.androidx.concurrent.futures.a.a(o0, self, o1, arg1);
        return iA1;
    }
}
