package lowered.q2;

/** BusWrapper.kt (q2.b) */
public final class BusWrapper {
    /** Lq2/b$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lq2/a; */
    public Object type;
    /** Lq2/e; */
    public Object state;
    /** Ll6/c; */
    public Object bus;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q2.BusWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q2.BusWrapper$a) o0).$init(o1);
        api.q2.BusWrapper.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.q2.BusWrapper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.q2.BusWrapper.e = o0;
        return;
    }

    /** <init>(Lq2/a;)V */
    public static void initialize(Object self, Object type) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(type, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q2.BusWrapper) self).type = type;
        o0 = api.q2.State.Initialized;
        ((api.q2.BusWrapper) self).state = o0;
        type = ((api.q2.BusWrapper) self).c(type);
        ((api.q2.BusWrapper) self).bus = type;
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
                        o0 = ((api.q2.BusWrapper) self).getState();
                        o1 = api.q2.BusWrapper$b.a;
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
                        o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                        ((api.m6.NoWhenBranchMatchedException) o0).$init();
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
                        o0 = api.q2.BusWrapper.e;
                        o1 = ((api.q2.BusWrapper) self).getState();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Can\'t capture the bus wrapper to post, current state: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o0).warn(o1);
                        i1 = 0;
                        o1 = null;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = api.q2.State.InProcess;
                        ((api.q2.BusWrapper) self).setState(o0);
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
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q2.BusWrapper) self).bus;
        return o0;
    }

    /** c(Lq2/a;)Ll6/c; */
    public static Object c(Object self, Object busType) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q2.BusWrapper$b.b;
                    iA1 = ((api.java.lang.Enum) busType).ordinal();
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
                    busType = api.l6.PublishSubject.l();
                    api.kotlin.jvm.internal.Intrinsics.e(busType, o1);
                    block = 7; continue;
                case 4:
                    busType = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) busType).$init();
                    throw (Throwable) busType;
                case 5:
                    busType = api.l6.ReplaySubject.m(i0);
                    o0 = "createWithSize(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(busType, o0);
                    block = 7; continue;
                case 6:
                    busType = api.l6.ReplaySubject.l();
                    api.kotlin.jvm.internal.Intrinsics.e(busType, o1);
                case 7:
                    return busType;
            }
        }
    }

    /** d()Lq2/e; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.q2.BusWrapper) self).state;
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
                        ((api.q2.BusWrapper) self).f();
                        o0 = api.m6.Unit.a;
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
        o0 = ((api.q2.BusWrapper) self).type;
        o0 = ((api.q2.BusWrapper) self).c(o0);
        ((api.q2.BusWrapper) self).bus = o0;
        o0 = api.q2.State.Initialized;
        ((api.q2.BusWrapper) self).setState(o0);
        return;
    }

    /** g(Lq2/e;)V */
    public static void setState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.q2.BusWrapper) self).state = arg1;
                        arg1 = api.m6.Unit.a;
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
