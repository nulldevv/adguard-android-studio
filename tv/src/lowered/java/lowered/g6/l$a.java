package lowered.g6;

/** g6.l$a */
public final class l$a {
    /** Ljava/util/concurrent/ScheduledExecutorService; */
    public Object e;
    /** LY5/a; */
    public Object i;
    public volatile boolean j;

    /** <init>(Ljava/util/concurrent/ScheduledExecutorService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.X5.g$b) self).$init();
        ((api.g6.l$a) self).e = arg1;
        arg1 = api.Y5.a.$allocate();
        ((api.Y5.a) arg1).$init();
        ((api.g6.l$a) self).i = arg1;
        return;
    }

    /** c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LY5/b; */
    public static Object c(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g6.l$a) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.b6.b.INSTANCE;
                    return arg1;
                case 2:
                    arg1 = api.j6.a.l(arg1);
                    o0 = api.g6.j.$allocate();
                    o1 = ((api.g6.l$a) self).i;
                    ((api.g6.j) o0).$init(arg1, o1);
                    arg1 = ((api.g6.l$a) self).i;
                    ((api.Y5.a) arg1).b(o0);
                    l1 = 0L;
                    iA1 = Long.compare(arg2, l1);
                    if (iA1 > 0) { block = 5; continue; }
                case 3:
                    try {
                        arg1 = ((api.g6.l$a) self).e;
                        arg1 = ((api.java.util.concurrent.ExecutorService) arg1).submit(o0);
                        block = 6; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.g6.l$a) self).e;
                        arg1 = ((api.java.util.concurrent.ScheduledExecutorService) arg1).schedule(o0, arg2, arg3);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.g6.j) o0).a(arg1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    return o0;
                case 8:
                    ((api.g6.l$a) self).dispose();
                    api.j6.a.k(arg1);
                    arg1 = api.b6.b.INSTANCE;
                    return arg1;
            }
        }
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g6.l$a) self).j;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.g6.l$a) self).j = i0;
                    o0 = ((api.g6.l$a) self).i;
                    ((api.Y5.a) o0).dispose();
                case 2:
                    return;
            }
        }
    }
}
