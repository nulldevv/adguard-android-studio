package lowered.V5;

/** V5.a */
public final class a {
    /** La6/d; */
    public static volatile Object a;
    /** La6/d; */
    public static volatile Object b;

    /** a(La6/d;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.a6.d) arg1).apply(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = api.Z5.b.a(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(La6/d;Ljava/util/concurrent/Callable;)LX5/g; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.V5.a.a(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.X5.g.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "Scheduler Callable returned null";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/util/concurrent/Callable;)LX5/g; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.util.concurrent.Callable) arg1).call();
                        arg1 = bridge.Runtime.cast(arg1, api.X5.g.class);
                        if (arg1 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = api.java.lang.NullPointerException.$allocate();
                        o0 = "Scheduler Callable returned null";
                        ((api.java.lang.NullPointerException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    arg1 = caughtError;
                    arg1 = api.Z5.b.a(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ljava/util/concurrent/Callable;)LX5/g; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.V5.a.a;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.V5.a.c(arg1);
                    return arg1;
                case 3:
                    arg1 = api.V5.a.b(o0, arg1);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "scheduler == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(LX5/g;)LX5/g; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.V5.a.b;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    arg1 = api.V5.a.a(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.X5.g.class);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "scheduler == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
