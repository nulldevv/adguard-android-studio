package lowered.d6;

/** d6.b */
public final class b {
    /** La6/c; */
    public Object e;
    /** La6/c; */
    public Object i;
    /** La6/a; */
    public Object j;
    /** La6/c; */
    public Object k;

    /** <init>(La6/c;La6/c;La6/a;La6/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.util.concurrent.atomic.AtomicReference) self).$init();
        ((api.d6.b) self).e = arg1;
        ((api.d6.b) self).i = arg2;
        ((api.d6.b) self).j = arg3;
        ((api.d6.b) self).k = arg4;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d6.b) self).f();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = api.b6.a.DISPOSED;
                    ((api.java.util.concurrent.atomic.AtomicReference) self).lazySet(o0);
                case 2:
                    try {
                        o0 = ((api.d6.b) self).j;
                        ((api.a6.a) o0).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    api.Z5.b.b(o0);
                    api.j6.a.k(o0);
                case 5:
                    return;
            }
        }
    }

    /** b(LY5/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.b6.a.setOnce(self, arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.d6.b) self).k;
                        ((api.a6.c) o0).accept(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    api.Z5.b.b(o0);
                    ((api.Y5.b) arg1).dispose();
                    ((api.d6.b) self).onError(o0);
                case 4:
                    return;
            }
        }
    }

    /** c(Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d6.b) self).f();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.d6.b) self).e;
                        ((api.a6.c) o0).accept(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    api.Z5.b.b(arg1);
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).get();
                    o0 = bridge.Runtime.cast(o0, api.Y5.b.class);
                    ((api.Y5.b) o0).dispose();
                    ((api.d6.b) self).onError(arg1);
                case 4:
                    return;
            }
        }
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        api.b6.a.dispose(self);
        return;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).get();
                    o1 = api.b6.a.DISPOSED;
                    if (o0 != o1) { block = 2; continue; }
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

    /** onError(Ljava/lang/Throwable;)V */
    public static void onError(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d6.b) self).f();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = api.b6.a.DISPOSED;
                    ((api.java.util.concurrent.atomic.AtomicReference) self).lazySet(o0);
                case 2:
                    try {
                        o0 = ((api.d6.b) self).i;
                        ((api.a6.c) o0).accept(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = caughtError;
                    api.Z5.b.b(o0);
                    o1 = api.Z5.a.$allocate();
                    arg1 = new api.java.lang.Throwable[] {(api.java.lang.Throwable) arg1, (api.java.lang.Throwable) o0};
                    ((api.Z5.a) o1).$init$2(arg1);
                    api.j6.a.k(o1);
                    block = 6; continue;
                case 5:
                    api.j6.a.k(arg1);
                case 6:
                    return;
            }
        }
    }
}
