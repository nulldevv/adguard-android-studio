package lowered.N6;

/** RxAndroidPlugins.java (N6.a) */
public final class RxAndroidPlugins {
    /** LS6/d; */
    public static volatile Object a;
    /** LS6/d; */
    public static volatile Object b;

    /** a(LS6/d;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.S6.Function) arg1).apply(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = api.R6.Exceptions.a(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LS6/d;Ljava/util/concurrent/Callable;)LP6/g; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.N6.RxAndroidPlugins.a(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.P6.Scheduler.class);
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

    /** c(Ljava/util/concurrent/Callable;)LP6/g; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.util.concurrent.Callable) arg1).call();
                        arg1 = bridge.Runtime.cast(arg1, api.P6.Scheduler.class);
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
                    arg1 = api.R6.Exceptions.a(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ljava/util/concurrent/Callable;)LP6/g; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.N6.RxAndroidPlugins.a;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.N6.RxAndroidPlugins.c(arg1);
                    return arg1;
                case 3:
                    arg1 = api.N6.RxAndroidPlugins.b(o0, arg1);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "scheduler == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(LP6/g;)LP6/g; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.N6.RxAndroidPlugins.b;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    arg1 = api.N6.RxAndroidPlugins.a(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.P6.Scheduler.class);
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
