package lowered.c8;

/** Concurrent.kt (c8.c) */
public final class Concurrent {
    /** Ljava/lang/reflect/Method; */
    public static Object REMOVE_FUTURE_ON_CANCEL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.util.concurrent.ScheduledThreadPoolExecutor.class;
                        o1 = "setRemoveOnCancelPolicy";
                        o2 = api.java.lang.Boolean.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.c8.Concurrent.REMOVE_FUTURE_ON_CANCEL = o0;
                    return;
            }
        }
    }

    /** a(Ljava/util/concurrent/Executor;)Z */
    public static int a(Object executor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i1 = (executor instanceof api.java.util.concurrent.ScheduledThreadPoolExecutor ? 1 : 0);
                        if (i1 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        executor = bridge.Runtime.cast(executor, api.java.util.concurrent.ScheduledThreadPoolExecutor.class);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        iA0 = 0;
                        executor = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        if (executor != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        o1 = api.c8.Concurrent.REMOVE_FUTURE_ON_CANCEL;
                        if (o1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o2 = api.java.lang.Boolean.TRUE;
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.java.lang.reflect.Method) o1).invoke(executor, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    iA0 = 1;
                    return iA0;
                case 10:
                    return i0;
            }
        }
    }
}
