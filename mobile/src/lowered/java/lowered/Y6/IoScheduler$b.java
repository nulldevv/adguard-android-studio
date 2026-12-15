package lowered.Y6;

/** IoScheduler.java (Y6.e$b) */
public final class IoScheduler$b {
    /** LQ6/a; */
    public Object e;
    /** LY6/e$a; */
    public Object i;
    /** LY6/e$c; */
    public Object j;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object k;

    /** <init>(LY6/e$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.P6.Scheduler$b) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init();
        ((api.Y6.IoScheduler$b) self).k = o0;
        ((api.Y6.IoScheduler$b) self).i = arg1;
        o0 = api.Q6.CompositeDisposable.$allocate();
        ((api.Q6.CompositeDisposable) o0).$init();
        ((api.Y6.IoScheduler$b) self).e = o0;
        arg1 = ((api.Y6.IoScheduler$a) arg1).b();
        ((api.Y6.IoScheduler$b) self).j = arg1;
        return;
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
                    o0 = ((api.Y6.IoScheduler$b) self).e;
                    i0 = ((api.Q6.CompositeDisposable) o0).g();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.T6.EmptyDisposable.INSTANCE;
                    return arg1;
                case 2:
                    o0 = ((api.Y6.IoScheduler$b) self).j;
                    o5 = ((api.Y6.IoScheduler$b) self).e;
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
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y6.IoScheduler$b) self).k;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).compareAndSet(i1, i2);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.Y6.IoScheduler$b) self).e;
                    ((api.Q6.CompositeDisposable) o0).dispose();
                    i0 = api.Y6.IoScheduler.j;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.Y6.IoScheduler$b) self).j;
                    o5 = api.java.util.concurrent.TimeUnit.NANOSECONDS;
                    i6 = 0;
                    o6 = null;
                    l3 = 0L;
                    o2 = self;
                    ((api.Y6.NewThreadWorker) o1).f(o2, l3, o5, o6);
                    block = 4; continue;
                case 3:
                    o0 = ((api.Y6.IoScheduler$b) self).i;
                    o1 = ((api.Y6.IoScheduler$b) self).j;
                    ((api.Y6.IoScheduler$a) o0).d(o1);
                case 4:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.Y6.IoScheduler$b) self).i;
        o1 = ((api.Y6.IoScheduler$b) self).j;
        ((api.Y6.IoScheduler$a) o0).d(o1);
        return;
    }
}
