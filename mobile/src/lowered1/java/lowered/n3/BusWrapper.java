package lowered.n3;

/** BusWrapper.kt (n3.b) */
public final class BusWrapper {
    /** Ln3/b$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** Ln3/a; */
    public Object type;
    /** Ln3/e; */
    public Object state;
    /** Ld7/c; */
    public Object bus;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n3.BusWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n3.BusWrapper$a) o0).$init(o1);
        api.n3.BusWrapper.d = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.n3.BusWrapper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.n3.BusWrapper.e = o0;
        return;
    }

    /** <init>(Ln3/a;)V */
    public static void initialize(Object self, Object type) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n3.BusWrapper) self).type = type;
        o0 = api.n3.State.Initialized;
        ((api.n3.BusWrapper) self).state = o0;
        type = ((api.n3.BusWrapper) self).c(type);
        ((api.n3.BusWrapper) self).bus = type;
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
                        o0 = ((api.n3.BusWrapper) self).getState();
                        o1 = api.n3.BusWrapper$b.a;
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
                        o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                        ((api.e7.NoWhenBranchMatchedException) o0).$init();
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
                        o0 = api.n3.BusWrapper.e;
                        o1 = ((api.n3.BusWrapper) self).getState();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Can\'t capture the bus wrapper to post, current state: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o0).warn(o1);
                        i1 = 0;
                        o1 = null;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = api.n3.State.InProcess;
                        ((api.n3.BusWrapper) self).setState(o0);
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

    /** b()Ld7/c; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n3.BusWrapper) self).bus;
        return o0;
    }

    /** c(Ln3/a;)Ld7/c; */
    public static Object c(Object self, Object busType) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n3.BusWrapper$b.b;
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
                    busType = api.d7.PublishSubject.l();
                    api.kotlin.jvm.internal.Intrinsics.f(busType, o1);
                    block = 7; continue;
                case 4:
                    busType = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) busType).$init();
                    throw (Throwable) busType;
                case 5:
                    busType = api.d7.ReplaySubject.m(i0);
                    o0 = "createWithSize(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(busType, o0);
                    block = 7; continue;
                case 6:
                    busType = api.d7.ReplaySubject.l();
                    api.kotlin.jvm.internal.Intrinsics.f(busType, o1);
                case 7:
                    return busType;
            }
        }
    }

    /** d()Ln3/e; */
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
                        o0 = ((api.n3.BusWrapper) self).state;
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
                        ((api.n3.BusWrapper) self).f();
                        o0 = api.e7.Unit.a;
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
        o0 = ((api.n3.BusWrapper) self).type;
        o0 = ((api.n3.BusWrapper) self).c(o0);
        ((api.n3.BusWrapper) self).bus = o0;
        o0 = api.n3.State.Initialized;
        ((api.n3.BusWrapper) self).setState(o0);
        return;
    }

    /** g(Ln3/e;)V */
    public static void setState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.n3.BusWrapper) self).state = arg1;
                        arg1 = api.e7.Unit.a;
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
