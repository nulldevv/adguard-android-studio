package lowered.g6;

/** ExecutorScheduler.java (g6.d$b) */
public final class ExecutorScheduler$b {
    /** Lb6/d; */
    public Object e;
    /** Lb6/d; */
    public Object i;

    /** <init>(Ljava/lang/Runnable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.util.concurrent.atomic.AtomicReference) self).$init(arg1);
        arg1 = api.b6.SequentialDisposable.$allocate();
        ((api.b6.SequentialDisposable) arg1).$init();
        ((api.g6.ExecutorScheduler$b) self).e = arg1;
        arg1 = api.b6.SequentialDisposable.$allocate();
        ((api.b6.SequentialDisposable) arg1).$init();
        ((api.g6.ExecutorScheduler$b) self).i = arg1;
        return;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).getAndSet(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.g6.ExecutorScheduler$b) self).e;
                    ((api.b6.SequentialDisposable) o0).dispose();
                    o0 = ((api.g6.ExecutorScheduler$b) self).i;
                    ((api.b6.SequentialDisposable) o0).dispose();
                case 2:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).get();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Runnable.class);
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    try {
                        ((api.java.lang.Runnable) o0).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.java.util.concurrent.atomic.AtomicReference) self).lazySet(o1);
                        o0 = ((api.g6.ExecutorScheduler$b) self).e;
                        o1 = api.b6.DisposableHelper.DISPOSED;
                        ((api.java.util.concurrent.atomic.AtomicReference) o0).lazySet(o1);
                        o0 = ((api.g6.ExecutorScheduler$b) self).i;
                        ((api.java.util.concurrent.atomic.AtomicReference) o0).lazySet(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        ((api.java.util.concurrent.atomic.AtomicReference) self).lazySet(o1);
                        o1 = ((api.g6.ExecutorScheduler$b) self).e;
                        o2 = api.b6.DisposableHelper.DISPOSED;
                        ((api.java.util.concurrent.atomic.AtomicReference) o1).lazySet(o2);
                        o1 = ((api.g6.ExecutorScheduler$b) self).i;
                        o2 = api.b6.DisposableHelper.DISPOSED;
                        ((api.java.util.concurrent.atomic.AtomicReference) o1).lazySet(o2);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    api.j6.RxJavaPlugins.k(o0);
                    throw (Throwable) o0;
                case 7:
                    return;
            }
        }
    }
}
