package lowered.c8;

/** c8.N */
public final class N {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object b;
    public volatile int _size;
    /** [Lc8/O; */
    public Object[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c8.N.class;
        o1 = "_size";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.c8.N.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lc8/O;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        ((api.c8.O) arg1).e(self);
        o0 = ((api.c8.N) self).f();
        i1 = ((api.c8.N) self).c();
        i2 = i1 + 1;
        ((api.c8.N) self).j(i2);
        ((Object[]) o0)[i1] = arg1;
        ((api.c8.O) arg1).i(i1);
        ((api.c8.N) self).l(i1);
        return;
    }

    /** b()Lc8/O; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.N) self).a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.c8.N.b;
        i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
        return i0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.c8.N) self).c();
                    if (i0 != 0) { block = 2; continue; }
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

    /** e()Lc8/O; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.c8.N) self).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()[Lc8/O; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.N) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    o0 = new api.c8.O[i0];
                    ((api.c8.N) self).a = o0;
                    block = 4; continue;
                case 2:
                    i1 = ((api.c8.N) self).c();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    i1 = ((api.c8.N) self).c();
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o1 = "copyOf(this, newSize)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.c8.O[].class);
                    ((api.c8.N) self).a = o0;
                case 4:
                    return o0;
            }
        }
    }

    /** g(Lc8/O;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.c8.O) arg1).g();
                        if (o0 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        iA1 = ((api.c8.O) arg1).f();
                        ((api.c8.N) self).h(iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    iA1 = 1;
                case 5:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(I)Lc8/O; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.N) self).a;
                    api.kotlin.jvm.internal.p.c(o0);
                    i1 = ((api.c8.N) self).c();
                    i2 = -1;
                    i1 = i1 + i2;
                    ((api.c8.N) self).j(i1);
                    i1 = ((api.c8.N) self).c();
                    if (arg1 >= i1) { block = 5; continue; }
                case 1:
                    i1 = ((api.c8.N) self).c();
                    ((api.c8.N) self).m(arg1, i1);
                    i1 = arg1 + -1;
                    i1 = i1 / 2;
                    if (arg1 <= 0) { block = 4; continue; }
                case 2:
                    o3 = ((Object[]) o0)[arg1];
                    api.kotlin.jvm.internal.p.c(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Comparable.class);
                    o4 = ((Object[]) o0)[i1];
                    api.kotlin.jvm.internal.p.c(o4);
                    i3 = ((api.java.lang.Comparable) o3).compareTo(o4);
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    ((api.c8.N) self).m(arg1, i1);
                    ((api.c8.N) self).l(i1);
                    block = 5; continue;
                case 4:
                    ((api.c8.N) self).k(arg1);
                case 5:
                    arg1 = ((api.c8.N) self).c();
                    oA1 = ((Object[]) o0)[arg1];
                    api.kotlin.jvm.internal.p.c(oA1);
                    i1 = 0;
                    o1 = null;
                    ((api.c8.O) oA1).e(o1);
                    ((api.c8.O) oA1).i(i2);
                    i2 = ((api.c8.N) self).c();
                    ((Object[]) o0)[i2] = o1;
                    return oA1;
            }
        }
    }

    /** i()Lc8/O; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.c8.N) self).c();
                        if (i0 <= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i0 = 0;
                        o0 = null;
                        o0 = ((api.c8.N) self).h(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = caughtError;
                    block = 7; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** j(I)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c8.N.b;
        ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).set(self, arg1);
        return;
    }

    /** k(I)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 * 2;
                    i1 = i0 + 1;
                    i2 = ((api.c8.N) self).c();
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.c8.N) self).a;
                    api.kotlin.jvm.internal.p.c(o2);
                    i0 = i0 + 2;
                    i3 = ((api.c8.N) self).c();
                    if (i0 >= i3) { block = 5; continue; }
                case 3:
                    o3 = ((Object[]) o2)[i0];
                    api.kotlin.jvm.internal.p.c(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Comparable.class);
                    o4 = ((Object[]) o2)[i1];
                    api.kotlin.jvm.internal.p.c(o4);
                    i3 = ((api.java.lang.Comparable) o3).compareTo(o4);
                    if (i3 >= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    o1 = ((Object[]) o2)[arg1];
                    api.kotlin.jvm.internal.p.c(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Comparable.class);
                    o2 = ((Object[]) o2)[i0];
                    api.kotlin.jvm.internal.p.c(o2);
                    i1 = ((api.java.lang.Comparable) o1).compareTo(o2);
                    if (i1 > 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.c8.N) self).m(arg1, i0);
                    arg1 = i0;
                    block = 0; continue;
            }
        }
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.c8.N) self).a;
                    api.kotlin.jvm.internal.p.c(o0);
                    i1 = arg1 + -1;
                    i1 = i1 / 2;
                    o2 = ((Object[]) o0)[i1];
                    api.kotlin.jvm.internal.p.c(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Comparable.class);
                    o0 = ((Object[]) o0)[arg1];
                    api.kotlin.jvm.internal.p.c(o0);
                    i0 = ((api.java.lang.Comparable) o2).compareTo(o0);
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.c8.N) self).m(arg1, i1);
                    arg1 = i1;
                    block = 0; continue;
            }
        }
    }

    /** m(II)V */
    public static void m(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.c8.N) self).a;
        api.kotlin.jvm.internal.p.c(o0);
        o1 = ((Object[]) o0)[arg2];
        api.kotlin.jvm.internal.p.c(o1);
        o2 = ((Object[]) o0)[arg1];
        api.kotlin.jvm.internal.p.c(o2);
        ((Object[]) o0)[arg1] = o1;
        ((Object[]) o0)[arg2] = o2;
        ((api.c8.O) o1).i(arg1);
        ((api.c8.O) o2).i(arg2);
        return;
    }
}
