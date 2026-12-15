package lowered.b7;

/** RxJavaPlugins.java (b7.a) */
public final class RxJavaPlugins {
    /** LS6/c; */
    public static volatile Object a;
    /** LS6/d; */
    public static volatile Object b;
    /** LS6/d; */
    public static volatile Object c;
    /** LS6/d; */
    public static volatile Object d;
    /** LS6/d; */
    public static volatile Object e;
    /** LS6/d; */
    public static volatile Object f;
    /** LS6/d; */
    public static volatile Object g;
    /** LS6/d; */
    public static volatile Object h;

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
                    arg1 = api.Z6.ExceptionHelper.d(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LS6/d;LS6/g;)LP6/g; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = api.b7.RxJavaPlugins.a(arg1, arg2);
        arg2 = "Scheduler Supplier result can\'t be null";
        api.java.util.Objects.requireNonNull(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.P6.Scheduler.class);
        return arg1;
    }

    /** c(LS6/g;)LP6/g; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.S6.Supplier) arg1).get();
                        o0 = "Scheduler Supplier result can\'t be null";
                        api.java.util.Objects.requireNonNull(arg1, o0);
                        arg1 = bridge.Runtime.cast(arg1, api.P6.Scheduler.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = api.Z6.ExceptionHelper.d(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ljava/util/concurrent/Executor;ZZ)LP6/g; */
    public static Object d(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.Y6.ExecutorScheduler.$allocate();
        ((api.Y6.ExecutorScheduler) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** e(LS6/g;)LP6/g; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Scheduler Supplier can\'t be null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    o0 = api.b7.RxJavaPlugins.c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.b7.RxJavaPlugins.c(arg1);
                    return arg1;
                case 2:
                    arg1 = api.b7.RxJavaPlugins.b(o0, arg1);
                    return arg1;
            }
        }
    }

    /** f(LS6/g;)LP6/g; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Scheduler Supplier can\'t be null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    o0 = api.b7.RxJavaPlugins.e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.b7.RxJavaPlugins.c(arg1);
                    return arg1;
                case 2:
                    arg1 = api.b7.RxJavaPlugins.b(o0, arg1);
                    return arg1;
            }
        }
    }

    /** g(LS6/g;)LP6/g; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Scheduler Supplier can\'t be null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    o0 = api.b7.RxJavaPlugins.f;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.b7.RxJavaPlugins.c(arg1);
                    return arg1;
                case 2:
                    arg1 = api.b7.RxJavaPlugins.b(o0, arg1);
                    return arg1;
            }
        }
    }

    /** h(LS6/g;)LP6/g; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Scheduler Supplier can\'t be null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    o0 = api.b7.RxJavaPlugins.d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.b7.RxJavaPlugins.c(arg1);
                    return arg1;
                case 2:
                    arg1 = api.b7.RxJavaPlugins.b(o0, arg1);
                    return arg1;
            }
        }
    }

    /** i(Ljava/lang/Throwable;)Z */
    public static int i(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.OnErrorNotImplementedException ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.R6.MissingBackpressureException ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.IllegalStateException ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = (arg1 instanceof api.java.lang.NullPointerException ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i0 = (arg1 instanceof api.java.lang.IllegalArgumentException ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    iA0 = (arg1 instanceof api.R6.CompositeException ? 1 : 0);
                    if (iA0 == 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** j(LP6/d;)LP6/d; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b7.RxJavaPlugins.h;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.b7.RxJavaPlugins.a(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.P6.Observable.class);
                case 2:
                    return arg1;
            }
        }
    }

    /** k(Ljava/lang/Throwable;)V */
    public static void k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b7.RxJavaPlugins.a;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "onError called with a null Throwable.";
                    arg1 = api.Z6.ExceptionHelper.a(arg1);
                    block = 4; continue;
                case 2:
                    i1 = api.b7.RxJavaPlugins.i(arg1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.R6.UndeliverableException.$allocate();
                    ((api.R6.UndeliverableException) o1).$init(arg1);
                    arg1 = o1;
                case 4:
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    try {
                        ((api.S6.Consumer) o0).accept(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return;
                case 7:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) o0).printStackTrace();
                    api.b7.RxJavaPlugins.o(o0);
                case 8:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    api.b7.RxJavaPlugins.o(arg1);
                    return;
            }
        }
    }

    /** l(Ljava/lang/Runnable;)Ljava/lang/Runnable; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "run is null";
                    api.java.util.Objects.requireNonNull(arg1, o0);
                    o0 = api.b7.RxJavaPlugins.b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.b7.RxJavaPlugins.a(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Runnable.class);
                    return arg1;
            }
        }
    }

    /** m(LP6/g;)LP6/g; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b7.RxJavaPlugins.g;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.b7.RxJavaPlugins.a(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.P6.Scheduler.class);
                    return arg1;
            }
        }
    }

    /** n(LP6/d;LP6/f;)LP6/f; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        return arg2;
    }

    /** o(Ljava/lang/Throwable;)V */
    public static void o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Thread.currentThread();
        o1 = ((api.java.lang.Thread) o0).getUncaughtExceptionHandler();
        ((api.java.lang.Thread$UncaughtExceptionHandler) o1).uncaughtException(o0, arg1);
        return;
    }
}
