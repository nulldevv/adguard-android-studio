package lowered.io.sentry;

/** io.sentry.ShutdownHookIntegration */
public final class ShutdownHookIntegration {
    /** Ljava/lang/Runtime; */
    public Object e;
    /** Ljava/lang/Thread; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Runtime.getRuntime();
        ((api.io.sentry.ShutdownHookIntegration) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/Runtime;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "Runtime is required";
        arg1 = api.io.sentry.util.p.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Runtime.class);
        ((api.io.sentry.ShutdownHookIntegration) self).e = arg1;
        return;
    }

    /** K(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.q2) arg2).getFlushTimeoutMillis();
        ((api.io.sentry.O) arg1).g(l0);
        return;
    }

    /** f(Lio/sentry/ShutdownHookIntegration;Lio/sentry/q2;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ShutdownHookIntegration) arg1).N(arg2);
        return;
    }

    /** i(Lio/sentry/ShutdownHookIntegration;)V */
    public static void i(Object arg1) throws Throwable {
        ((api.io.sentry.ShutdownHookIntegration) arg1).D();
        return;
    }

    /** n(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.io.sentry.ShutdownHookIntegration.K(arg1, arg2);
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.ShutdownHookIntegration) self).e;
        o1 = ((api.io.sentry.ShutdownHookIntegration) self).i;
        ((api.java.lang.Runtime) o0).removeShutdownHook(o1);
        return;
    }

    /** N(Lio/sentry/q2;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.io.sentry.ShutdownHookIntegration) self).e;
        o1 = ((api.io.sentry.ShutdownHookIntegration) self).i;
        ((api.java.lang.Runtime) o0).addShutdownHook(o1);
        arg1 = ((api.io.sentry.q2) arg1).getLogger();
        o0 = api.io.sentry.h2.DEBUG;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o2 = "ShutdownHookIntegration installed.";
        ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
        arg1 = "ShutdownHook";
        api.io.sentry.util.k.a(arg1);
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.ShutdownHookIntegration) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.G2.$allocate();
                    ((api.io.sentry.G2) o0).$init(self);
                    ((api.io.sentry.ShutdownHookIntegration) self).p(o0);
                case 2:
                    return;
            }
        }
    }

    /** p(Ljava/lang/Runnable;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.java.lang.Throwable) arg1).getMessage();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o1 = "Shutdown in progress";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o1 = "VM already shutting down";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    api.io.sentry.util.p.c(arg1, o0);
                    o0 = "SentryOptions is required";
                    api.io.sentry.util.p.c(arg2, o0);
                    i0 = ((api.io.sentry.q2) arg2).isEnableShutdownHook();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Thread.$allocate();
                    o1 = api.io.sentry.H2.$allocate();
                    ((api.io.sentry.H2) o1).$init(arg1, arg2);
                    ((api.java.lang.Thread) o0).$init$2(o1);
                    ((api.io.sentry.ShutdownHookIntegration) self).i = o0;
                    arg1 = api.io.sentry.I2.$allocate();
                    ((api.io.sentry.I2) arg1).$init(self, arg2);
                    ((api.io.sentry.ShutdownHookIntegration) self).p(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.io.sentry.q2) arg2).getLogger();
                    arg2 = api.io.sentry.h2.INFO;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "enableShutdownHook is disabled.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                case 3:
                    return;
            }
        }
    }
}
