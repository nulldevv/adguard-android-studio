package lowered.Y6;

/** ComputationScheduler.java (Y6.b$a) */
public final class ComputationScheduler$a {
    /** LT6/c; */
    public Object e;
    /** LQ6/a; */
    public Object i;
    /** LT6/c; */
    public Object j;
    /** LY6/b$c; */
    public Object k;
    public volatile boolean l;

    /** <init>(LY6/b$c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.P6.Scheduler$b) self).$init();
        ((api.Y6.ComputationScheduler$a) self).k = arg1;
        arg1 = api.T6.ListCompositeDisposable.$allocate();
        ((api.T6.ListCompositeDisposable) arg1).$init();
        ((api.Y6.ComputationScheduler$a) self).e = arg1;
        o0 = api.Q6.CompositeDisposable.$allocate();
        ((api.Q6.CompositeDisposable) o0).$init();
        ((api.Y6.ComputationScheduler$a) self).i = o0;
        o1 = api.T6.ListCompositeDisposable.$allocate();
        ((api.T6.ListCompositeDisposable) o1).$init();
        ((api.Y6.ComputationScheduler$a) self).j = o1;
        ((api.T6.ListCompositeDisposable) o1).b(arg1);
        ((api.T6.ListCompositeDisposable) o1).b(o0);
        return;
    }

    /** b(Ljava/lang/Runnable;)LQ6/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Y6.ComputationScheduler$a) self).l;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.T6.EmptyDisposable.INSTANCE;
                    return arg1;
                case 2:
                    o0 = ((api.Y6.ComputationScheduler$a) self).k;
                    o4 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    o5 = ((api.Y6.ComputationScheduler$a) self).e;
                    l2 = 0L;
                    o1 = arg1;
                    arg1 = ((api.Y6.NewThreadWorker) o0).f(o1, l2, o4, o5);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b; */
    public static Object c(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Y6.ComputationScheduler$a) self).l;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.T6.EmptyDisposable.INSTANCE;
                    return arg1;
                case 2:
                    o0 = ((api.Y6.ComputationScheduler$a) self).k;
                    o5 = ((api.Y6.ComputationScheduler$a) self).i;
                    o1 = arg1;
                    l2 = arg2;
                    o4 = arg3;
                    arg1 = ((api.Y6.NewThreadWorker) o0).f(o1, l2, o4, o5);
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
                    i0 = ((api.Y6.ComputationScheduler$a) self).l;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.Y6.ComputationScheduler$a) self).l = i0;
                    o0 = ((api.Y6.ComputationScheduler$a) self).j;
                    ((api.T6.ListCompositeDisposable) o0).dispose();
                case 2:
                    return;
            }
        }
    }
}
