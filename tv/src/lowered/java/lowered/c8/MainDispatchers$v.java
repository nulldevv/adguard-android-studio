package lowered.c8;

/** MainDispatchers.kt (c8.v) */
public final class MainDispatchers$v {

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** a(Ljava/lang/Throwable;Ljava/lang/String;)Lc8/w; */
    public static Object a(Object cause, Object errorHint) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cause == null) { block = 2; continue; }
                case 1:
                    throw (Throwable) cause;
                case 2:
                    api.c8.MainDispatchers$v.d();
                    cause = api.m6.ExceptionsH.$allocate();
                    ((api.m6.ExceptionsH) cause).$init();
                    throw (Throwable) cause;
            }
        }
    }

    /** b(Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)Lc8/w; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = arg3 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    arg1 = api.c8.MainDispatchers$v.a(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** c(LX7/x0;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.X7.MainCoroutineDispatcher) arg1).getImmediate();
        iA0 = (arg1 instanceof api.c8.MainDispatchers$w ? 1 : 0);
        return iA0;
    }

    /** d()Ljava/lang/Void; */
    public static Object d() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. \'kotlinx-coroutines-android\' and ensure it has the same version as \'kotlinx-coroutines-core\'";
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** e(Lc8/t;Ljava/util/List;)LX7/x0; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.c8.MainDispatcherFactory) arg1).b(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = caughtError;
                    arg1 = ((api.c8.MainDispatcherFactory) arg1).a();
                    arg1 = api.c8.MainDispatchers$v.a(arg2, arg1);
                case 3:
                    return arg1;
            }
        }
    }
}
