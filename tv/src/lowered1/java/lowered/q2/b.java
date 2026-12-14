package lowered.q2;

/** q2.b */
public final class b {
    /** Lq2/b$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lq2/a; */
    public Object a;
    /** Lq2/e; */
    public Object b;
    /** Ll6/c; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q2.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q2.b$a) o0).$init(o1);
        api.q2.b.d = o0;
        o0 = api.F2.q.a;
        o1 = api.q2.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.q2.b.e = o0;
        return;
    }

    /** <init>(Lq2/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q2.b) self).a = arg1;
        o0 = api.q2.e.Initialized;
        ((api.q2.b) self).b = o0;
        arg1 = ((api.q2.b) self).c(arg1);
        ((api.q2.b) self).c = arg1;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.q2.b) self).d();
                        o1 = api.q2.b$b.a;
                        i0 = ((api.java.lang.Enum) o0).ordinal();
                        i0 = ((int[]) o1)[i0];
                        i1 = 1;
                        if (i0 == i1) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = 2;
                        if (i0 == i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i1 = 3;
                        if (i0 != i1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o0 = api.m6.l.$allocate();
                        ((api.m6.l) o0).$init();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = api.q2.b.e;
                        o1 = ((api.q2.b) self).d();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Can\'t capture the bus wrapper to post, current state: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.n) o0).warn(o1);
                        i1 = 0;
                        o1 = null;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = api.q2.e.InProcess;
                        ((api.q2.b) self).g(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(self);
                    return i1;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** b()Ll6/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.b) self).c;
        return o0;
    }

    /** c(Lq2/a;)Ll6/c; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q2.b$b.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    o1 = "create(...)";
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.l6.a.l();
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    block = 7; continue;
                case 4:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.l6.b.m(i0);
                    o0 = "createWithSize(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    block = 7; continue;
                case 6:
                    arg1 = api.l6.b.l();
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                case 7:
                    return arg1;
            }
        }
    }

    /** d()Lq2/e; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.q2.b) self).b;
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

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.q2.b) self).f();
                        o0 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.b) self).a;
        o0 = ((api.q2.b) self).c(o0);
        ((api.q2.b) self).c = o0;
        o0 = api.q2.e.Initialized;
        ((api.q2.b) self).g(o0);
        return;
    }

    /** g(Lq2/e;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.q2.b) self).b = arg1;
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
