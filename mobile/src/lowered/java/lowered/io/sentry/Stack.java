package lowered.io.sentry;

/** Stack.java (io.sentry.R2) */
public final class Stack {
    /** Ljava/util/Deque; */
    public Object a;
    /** Lio/sentry/ILogger; */
    public Object b;

    /** <init>(Lio/sentry/ILogger;Lio/sentry/R2$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.LinkedBlockingDeque.$allocate();
        ((api.java.util.concurrent.LinkedBlockingDeque) o0).$init();
        ((api.io.sentry.Stack) self).a = o0;
        o1 = "logger is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.Stack) self).b = arg1;
        arg1 = "rootStackItem is required";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.Stack$a.class);
        ((api.java.util.Deque) o0).push(arg1);
        return;
    }

    /** <init>(Lio/sentry/R2;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Stack) arg1).b;
                    o1 = api.io.sentry.Stack$a.$allocate();
                    o2 = ((api.io.sentry.Stack) arg1).a;
                    o2 = ((api.java.util.Deque) o2).getLast();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.Stack$a.class);
                    ((api.io.sentry.Stack$a) o1).$init(o2);
                    ((api.io.sentry.Stack) self).$init(o0, o1);
                    arg1 = ((api.io.sentry.Stack) arg1).a;
                    arg1 = ((api.java.util.Deque) arg1).descendingIterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.util.Iterator) arg1).next();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.io.sentry.Stack$a.$allocate();
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.Stack$a.class);
                    ((api.io.sentry.Stack$a) o0).$init(o1);
                    ((api.io.sentry.Stack) self).b(o0);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** a()Lio/sentry/R2$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Stack) self).a;
        o0 = ((api.java.util.Deque) o0).peek();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.Stack$a.class);
        return o0;
    }

    /** b(Lio/sentry/R2$a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Stack) self).a;
        ((api.java.util.Deque) o0).push(arg1);
        return;
    }
}
