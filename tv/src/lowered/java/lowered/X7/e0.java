package lowered.X7;

/** X7.e0 */
public final class e0 {
    /** Ljava/util/concurrent/Executor; */
    public Object i;

    /** <init>(Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.X7.d0) self).$init();
        ((api.X7.e0) self).i = arg1;
        arg1 = ((api.X7.e0) self).A0();
        api.c8.c.a(arg1);
        return;
    }

    /** A0()Ljava/util/concurrent/Executor; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X7.e0) self).i;
        return o0;
    }

    /** N(Lr6/g;Ljava/util/concurrent/RejectedExecutionException;)V */
    public static void N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "The task was rejected";
        arg2 = api.X7.c0.a(o0, arg2);
        api.X7.r0.c(arg1, arg2);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.e0) self).A0();
                    i1 = (o0 instanceof api.java.util.concurrent.ExecutorService ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ExecutorService.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.concurrent.ExecutorService) o0).shutdown();
                case 5:
                    return;
            }
        }
    }

    /** dispatch(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.X7.e0) self).A0();
                        o1 = api.X7.c.a();
                        if (o1 == null) { block = 4; continue; }
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.X7.b) o1).h(arg2);
                        if (o1 != null) { block = 5; continue; }
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = arg2;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.concurrent.Executor) o0).execute(o1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 10; continue;
                case 7:
                    o1 = api.X7.c.a();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.X7.b) o1).e();
                case 9:
                    ((api.X7.e0) self).N(arg1, o0);
                    o0 = api.X7.T.b();
                    ((api.X7.D) o0).dispatch(arg1, arg2);
                case 10:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.e0 ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.e0.class);
                    arg1 = ((api.X7.e0) arg1).A0();
                    o0 = ((api.X7.e0) self).A0();
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X7.e0) self).A0();
        i0 = api.java.lang.System.identityHashCode(o0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X7.e0) self).A0();
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }
}
