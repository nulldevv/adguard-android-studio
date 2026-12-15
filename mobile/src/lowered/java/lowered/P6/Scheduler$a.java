package lowered.P6;

/** Scheduler.java (P6.g$a) */
public final class Scheduler$a {
    /** Ljava/lang/Runnable; */
    public Object e;
    /** LP6/g$b; */
    public Object i;
    /** Ljava/lang/Thread; */
    public Object j;

    /** <init>(Ljava/lang/Runnable;LP6/g$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P6.Scheduler$a) self).e = arg1;
        ((api.P6.Scheduler$a) self).i = arg2;
        return;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P6.Scheduler$a) self).j;
                    o1 = api.java.lang.Thread.currentThread();
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.P6.Scheduler$a) self).i;
                    i1 = (o0 instanceof api.Y6.NewThreadWorker ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.Y6.NewThreadWorker.class);
                    ((api.Y6.NewThreadWorker) o0).h();
                    block = 4; continue;
                case 3:
                    o0 = ((api.P6.Scheduler$a) self).i;
                    ((api.Q6.Disposable) o0).dispose();
                case 4:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.P6.Scheduler$a) self).j = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.P6.Scheduler$a) self).e;
                        ((api.java.lang.Runnable) o1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.P6.Scheduler$a) self).dispose();
                    ((api.P6.Scheduler$a) self).j = o0;
                    return;
                case 3:
                    o1 = caughtError;
                case 4:
                    try {
                        api.b7.RxJavaPlugins.k(o1);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    o1 = caughtError;
                    ((api.P6.Scheduler$a) self).dispose();
                    ((api.P6.Scheduler$a) self).j = o0;
                    throw (Throwable) o1;
            }
        }
    }
}
