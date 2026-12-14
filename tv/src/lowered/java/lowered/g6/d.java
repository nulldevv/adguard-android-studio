package lowered.g6;

/** g6.d */
public final class d {
    public boolean c;
    public boolean d;
    /** Ljava/util/concurrent/Executor; */
    public Object e;

    /** <init>(Ljava/util/concurrent/Executor;ZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.X5.g) self).$init();
        ((api.g6.d) self).e = arg1;
        ((api.g6.d) self).c = arg2;
        ((api.g6.d) self).d = arg3;
        return;
    }

    /** c()LX5/g$b; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        o0 = api.g6.d$c.$allocate();
        o1 = ((api.g6.d) self).e;
        i2 = ((api.g6.d) self).c;
        i3 = ((api.g6.d) self).d;
        ((api.g6.d$c) o0).$init(o1, i2, i3);
        return o0;
    }

    /** d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LY5/b; */
    public static Object d(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.j6.a.l(arg1);
                    o0 = ((api.g6.d) self).e;
                    i0 = (o0 instanceof api.java.util.concurrent.ScheduledExecutorService ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        o0 = api.g6.i.$allocate();
                        i1 = ((api.g6.d) self).c;
                        ((api.g6.i) o0).$init(arg1, i1);
                        arg1 = ((api.g6.d) self).e;
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.ScheduledExecutorService.class);
                        arg1 = ((api.java.util.concurrent.ScheduledExecutorService) arg1).schedule(o0, arg2, arg3);
                        ((api.g6.a) o0).b(arg1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    arg1 = caughtError;
                    api.j6.a.k(arg1);
                    arg1 = api.b6.b.INSTANCE;
                    return arg1;
                case 4:
                    o0 = api.g6.d$b.$allocate();
                    ((api.g6.d$b) o0).$init(arg1);
                    arg1 = api.g6.d$d.a;
                    o1 = api.g6.d$a.$allocate();
                    ((api.g6.d$a) o1).$init(self, o0);
                    arg1 = ((api.X5.g) arg1).d(o1, arg2, arg3);
                    oA2 = ((api.g6.d$b) o0).e;
                    ((api.b6.d) oA2).a(arg1);
                    return o0;
            }
        }
    }

    /** e(Ljava/lang/Runnable;)LY5/b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.j6.a.l(arg1);
                case 1:
                    try {
                        o0 = ((api.g6.d) self).e;
                        i0 = (o0 instanceof api.java.util.concurrent.ExecutorService ? 1 : 0);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.g6.i.$allocate();
                        i1 = ((api.g6.d) self).c;
                        ((api.g6.i) o0).$init(arg1, i1);
                        arg1 = ((api.g6.d) self).e;
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.ExecutorService.class);
                        arg1 = ((api.java.util.concurrent.ExecutorService) arg1).submit(o0);
                        ((api.g6.a) o0).b(arg1);
                        return o0;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.g6.d) self).c;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = api.g6.d$c$b.$allocate();
                        i1 = 0;
                        o1 = null;
                        ((api.g6.d$c$b) o0).$init(arg1, o1);
                        arg1 = ((api.g6.d) self).e;
                        ((api.java.util.concurrent.Executor) arg1).execute(o0);
                        return o0;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o0 = api.g6.d$c$a.$allocate();
                        ((api.g6.d$c$a) o0).$init(arg1);
                        arg1 = ((api.g6.d) self).e;
                        ((api.java.util.concurrent.Executor) arg1).execute(o0);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    return o0;
                case 8:
                    api.j6.a.k(arg1);
                    arg1 = api.b6.b.INSTANCE;
                    return arg1;
            }
        }
    }
}
