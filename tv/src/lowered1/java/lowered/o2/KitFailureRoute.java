package lowered.o2;

/** KitFailureRoute.android.kt (o2.c) */
public final class KitFailureRoute {
    /** LF2/n; */
    public static Object LOG;
    /** Ljava/lang/Thread$UncaughtExceptionHandler; */
    public static Object kitThreadPoolExceptionHandler;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.F2.LoggerFactory.a;
        o1 = "ThreadFactory";
        o0 = ((api.F2.LoggerFactory) o0).a(o1);
        api.o2.KitFailureRoute.LOG = o0;
        o0 = api.o2.b.$allocate();
        ((api.o2.b) o0).$init();
        api.o2.KitFailureRoute.kitThreadPoolExceptionHandler = o0;
        return;
    }

    /** a(Ljava/lang/Thread;Ljava/lang/Throwable;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.o2.KitFailureRoute.b(arg1, arg2);
        return;
    }

    /** b(Ljava/lang/Thread;Ljava/lang/Throwable;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.getDefaultUncaughtExceptionHandler();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.Thread$UncaughtExceptionHandler) o0).uncaughtException(arg1, arg2);
                    block = 3; continue;
                case 2:
                    o0 = api.o2.KitFailureRoute.LOG;
                    arg1 = ((api.java.lang.Thread) arg1).getName();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Uncaught exception in an executor thread  ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\n";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).error(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** c(Ljava/lang/ThreadGroup;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.getDefaultUncaughtExceptionHandler();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = api.o2.KitFailureRoute$a.e;
                    arg1 = api.U7.k.i(arg1, o0);
                    arg1 = ((api.U7.Sequence) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.ThreadGroup.class);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o1 = api.java.lang.ThreadGroup.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                    block = 7; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                case 7:
                    return iA0;
            }
        }
    }

    /** d(Ljava/lang/Throwable;)V */
    public static void d(Object failure) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "failure";
                    api.kotlin.jvm.internal.Intrinsics.f(failure, o0);
                    o0 = api.java.lang.Thread.currentThread();
                    o1 = ((api.java.lang.Thread) o0).getUncaughtExceptionHandler();
                    i2 = (o1 instanceof api.java.lang.ThreadGroup ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.ThreadGroup.class);
                    i2 = api.o2.KitFailureRoute.c(o2);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.o2.KitFailureRoute.kitThreadPoolExceptionHandler;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.java.lang.Thread$UncaughtExceptionHandler) o1).uncaughtException(o0, failure);
                case 5:
                    return;
            }
        }
    }
}
