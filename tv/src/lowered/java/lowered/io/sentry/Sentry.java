package lowered.io.sentry;

/** Sentry.java (io.sentry.r1) */
public final class Sentry {
    /** Ljava/lang/ThreadLocal; */
    public static Object a;
    /** Lio/sentry/O; */
    public static volatile Object b;
    public static volatile boolean c;
    /** Ljava/nio/charset/Charset; */
    public static Object d;
    public static long e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.io.sentry.Sentry.a = o0;
        o0 = api.io.sentry.NoOpHub.a();
        api.io.sentry.Sentry.b = o0;
        i0 = 0;
        o0 = null;
        api.io.sentry.Sentry.c = i0;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.Sentry.d = o0;
        l0 = api.java.lang.System.currentTimeMillis();
        api.io.sentry.Sentry.e = l0;
        return;
    }

    /** A(Lio/sentry/q2;)V */
    public static void A(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getOptionsObservers();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IOptionsObserver.class);
                    o2 = ((api.io.sentry.SentryOptions) arg1).getRelease();
                    ((api.io.sentry.IOptionsObserver) o1).i(o2);
                    o2 = ((api.io.sentry.SentryOptions) arg1).getProguardUuid();
                    ((api.io.sentry.IOptionsObserver) o1).h(o2);
                    o2 = ((api.io.sentry.SentryOptions) arg1).getSdkVersion();
                    ((api.io.sentry.IOptionsObserver) o1).e(o2);
                    o2 = ((api.io.sentry.SentryOptions) arg1).getDist();
                    ((api.io.sentry.IOptionsObserver) o1).f(o2);
                    o2 = ((api.io.sentry.SentryOptions) arg1).getEnvironment();
                    ((api.io.sentry.IOptionsObserver) o1).d(o2);
                    o2 = ((api.io.sentry.SentryOptions) arg1).getTags();
                    ((api.io.sentry.IOptionsObserver) o1).c(o2);
                    o2 = ((api.io.sentry.SentryOptions) arg1).getExperimental();
                    o2 = ((api.io.sentry.ExperimentalOptions) o2).a();
                    o2 = ((api.io.sentry.SentryReplayOptions) o2).g();
                    ((api.io.sentry.IOptionsObserver) o1).g(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** B(Lio/sentry/q2;)V */
    public static void B(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg1).getExecutorService();
                        o1 = api.io.sentry.q1.$allocate();
                        ((api.io.sentry.q1) o1).$init(arg1);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Failed to notify options observers.";
                    ((api.io.sentry.ILogger) arg1).b(o1, o2, o0);
                case 3:
                    return;
            }
        }
    }

    /** C(Lio/sentry/q2;)Lio/sentry/X2; */
    public static Object C(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.io.sentry.TransactionContext.$allocate();
        o1 = "app.launch";
        o2 = "profile";
        ((api.io.sentry.TransactionContext) o0).$init(o1, o2);
        i1 = 1;
        ((api.io.sentry.TransactionContext) o0).w(i1);
        o1 = api.io.sentry.SamplingContext.$allocate();
        i2 = 0;
        o2 = null;
        ((api.io.sentry.SamplingContext) o1).$init(o0, o2);
        o0 = api.io.sentry.TracesSampler.$allocate();
        ((api.io.sentry.TracesSampler) o0).$init(arg1);
        arg1 = ((api.io.sentry.TracesSampler) o0).b(o1);
        return arg1;
    }

    /** D()V */
    public static void D() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        ((api.io.sentry.IHub) o0).p();
        return;
    }

    /** E(Lio/sentry/Y2;Lio/sentry/a3;)Lio/sentry/b0; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        arg1 = ((api.io.sentry.IHub) o0).q(arg1, arg2);
        return arg1;
    }

    /** a(Lio/sentry/q2;)V */
    public static void a(Object arg1) throws Throwable {
        api.io.sentry.Sentry.x(arg1);
        return;
    }

    /** b(Lio/sentry/q2;)V */
    public static void b(Object arg1) throws Throwable {
        api.io.sentry.Sentry.y(arg1);
        return;
    }

    /** c(Lio/sentry/q2;)V */
    public static void c(Object arg1) throws Throwable {
        api.io.sentry.Sentry.A(arg1);
        return;
    }

    /** d(Ljava/io/File;)V */
    public static void d(Object arg1) throws Throwable {
        api.io.sentry.Sentry.z(arg1);
        return;
    }

    /** e(Lio/sentry/e;)V */
    public static void e(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        ((api.io.sentry.IHub) o0).l(arg1);
        return;
    }

    /** f(Lio/sentry/e;Lio/sentry/C;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        ((api.io.sentry.IHub) o0).h(arg1, arg2);
        return;
    }

    /** g(Lio/sentry/r1$a;Lio/sentry/q2;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.io.sentry.Sentry$a) arg1).a(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Error in the \'OptionsConfiguration.configure\' callback.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** h(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        arg1 = ((api.io.sentry.IHub) o0).z(arg1, arg2);
        return arg1;
    }

    /** i(Ljava/lang/Throwable;)Lio/sentry/protocol/r; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        arg1 = ((api.io.sentry.IHub) o0).w(arg1);
        return arg1;
    }

    /** j(Ljava/lang/Throwable;Lio/sentry/C;)Lio/sentry/protocol/r; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        arg1 = ((api.io.sentry.IHub) o0).x(arg1, arg2);
        return arg1;
    }

    /** k()V */
    public static void k() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.io.sentry.Sentry.p();
                        o2 = api.io.sentry.NoOpHub.a();
                        api.io.sentry.Sentry.b = o2;
                        o2 = api.io.sentry.Sentry.a;
                        ((api.java.lang.ThreadLocal) o2).remove();
                        i2 = 0;
                        o2 = null;
                        ((api.io.sentry.IHub) o1).b(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** l(Lio/sentry/f1;)V */
    public static void l(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        ((api.io.sentry.IHub) o0).s(arg1);
        return;
    }

    /** m()V */
    public static void m() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        ((api.io.sentry.IHub) o0).n();
        return;
    }

    /** n(Lio/sentry/q2;Lio/sentry/O;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg1).getExecutorService();
                        o1 = api.io.sentry.PreviousSessionFinalizer.$allocate();
                        ((api.io.sentry.PreviousSessionFinalizer) o1).$init(arg1, arg2);
                        ((api.io.sentry.ISentryExecutorService) o0).submit(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = caughtError;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "Failed to finalize previous session.";
                    ((api.io.sentry.ILogger) arg1).b(o0, o1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** o(J)V */
    public static void o(long arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.Sentry.p();
        ((api.io.sentry.IHub) o0).g(arg1);
        return;
    }

    /** p()Lio/sentry/O; */
    public static Object p() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.io.sentry.Sentry.c;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.Sentry.b;
                    return o0;
                case 2:
                    o0 = api.io.sentry.Sentry.a;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.IHub.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i2 = (o1 instanceof api.io.sentry.NoOpHub ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.io.sentry.Sentry.b;
                    o1 = ((api.io.sentry.IHub) o1).j();
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                case 5:
                    return o1;
            }
        }
    }

    /** q()Lio/sentry/a0; */
    public static Object q() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.io.sentry.Sentry.c;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.io.sentry.util.Platform.a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.io.sentry.Sentry.p();
                    o0 = ((api.io.sentry.IHub) o0).k();
                    return o0;
                case 3:
                    o0 = api.io.sentry.Sentry.p();
                    o0 = ((api.io.sentry.IHub) o0).i();
                    return o0;
            }
        }
    }

    /** r(Lio/sentry/q2;Lio/sentry/Y;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.io.sentry.o1.$allocate();
                        ((api.io.sentry.o1) o0).$init(arg1);
                        ((api.io.sentry.ISentryExecutorService) arg2).submit(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = caughtError;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?";
                    ((api.io.sentry.ILogger) arg1).b(o0, o1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** s(Lio/sentry/O0;Lio/sentry/r1$a;Z)V */
    public static void s(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.io.sentry.OptionsContainer) arg1).b();
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
        api.io.sentry.Sentry.g(arg2, arg1);
        api.io.sentry.Sentry.t(arg1, arg3);
        return;
    }

    /** t(Lio/sentry/q2;Z)V */
    public static void t(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Sentry.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = api.io.sentry.Sentry.v();
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o2 = api.io.sentry.SentryLevel.WARNING;
                        o3 = "Sentry has been already initialized. Previous configuration will be overwritten.";
                        i4 = 0;
                        o4 = null;
                        o4 = new api.java.lang.Object[i4];
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = api.io.sentry.Sentry.u(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg1).getExecutorService();
                        o2 = api.io.sentry.n1.$allocate();
                        ((api.io.sentry.n1) o2).$init(arg1);
                        ((api.io.sentry.ISentryExecutorService) o1).submit(o2);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    o1 = caughtError;
                case 10:
                    try {
                        o2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        o4 = "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?";
                        ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o2 = api.io.sentry.SentryLevel.INFO;
                        o3 = "GlobalHubMode: \'%s\'";
                        o4 = api.java.lang.String.valueOf$3(arg2);
                        o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                        api.io.sentry.Sentry.c = arg2;
                        oA1 = api.io.sentry.Sentry.p();
                        o1 = api.io.sentry.Hub.$allocate();
                        ((api.io.sentry.Hub) o1).$init(arg1);
                        api.io.sentry.Sentry.b = o1;
                        o1 = api.io.sentry.Sentry.a;
                        o2 = api.io.sentry.Sentry.b;
                        ((api.java.lang.ThreadLocal) o1).set(o2);
                        i1 = 1;
                        ((api.io.sentry.IHub) oA1).b(i1);
                        oA1 = ((api.io.sentry.SentryOptions) arg1).getExecutorService();
                        arg2 = ((api.io.sentry.ISentryExecutorService) oA1).isClosed();
                        if (arg2 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        oA1 = api.io.sentry.SentryExecutorService.$allocate();
                        ((api.io.sentry.SentryExecutorService) oA1).$init();
                        ((api.io.sentry.SentryOptions) arg1).setExecutorService(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        oA1 = ((api.io.sentry.SentryOptions) arg1).getIntegrations();
                        oA1 = ((api.java.util.List) oA1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        i1 = ((api.java.util.Iterator) oA1).hasNext();
                        if (i1 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o1 = ((api.java.util.Iterator) oA1).next();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.Integration.class);
                        o2 = api.io.sentry.HubAdapter.a();
                        ((api.io.sentry.Integration) o1).u(o2, arg1);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        api.io.sentry.Sentry.B(arg1);
                        oA1 = api.io.sentry.HubAdapter.a();
                        api.io.sentry.Sentry.n(arg1, oA1);
                        oA1 = ((api.io.sentry.SentryOptions) arg1).getExecutorService();
                        api.io.sentry.Sentry.r(arg1, oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    bridge.Runtime.unlock(o0);
                    return;
                case 18:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** u(Lio/sentry/q2;)Z */
    public static int u(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.io.sentry.SentryOptions) arg1).isEnableExternalConfiguration();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.io.sentry.config.PropertiesProviderFactory.a();
                    o3 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o2 = api.io.sentry.ExternalOptions.g(o2, o3);
                    ((api.io.sentry.SentryOptions) arg1).merge(o2);
                case 2:
                    o2 = ((api.io.sentry.SentryOptions) arg1).getDsn();
                    i3 = ((api.io.sentry.SentryOptions) arg1).isEnabled();
                    if (i3 == 0) { block = 37; continue; }
                case 3:
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    i3 = ((api.java.lang.String) o2).isEmpty();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 37; continue;
                case 6:
                    if (o2 == null) { block = 36; continue; }
                case 7:
                    ((api.io.sentry.SentryOptions) arg1).retrieveParsedDsn();
                    o2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    i3 = ((api.io.sentry.SentryOptions) arg1).isDebug();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    i3 = (o2 instanceof api.io.sentry.NoOpLogger ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.io.sentry.SystemOutLogger.$allocate();
                    ((api.io.sentry.SystemOutLogger) o2).$init();
                    ((api.io.sentry.SentryOptions) arg1).setLogger(o2);
                    o2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                case 10:
                    o3 = api.io.sentry.SentryLevel.INFO;
                    o4 = ((api.io.sentry.SentryOptions) arg1).getDsn();
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "Initializing SDK with DSN: \'%s\'";
                    ((api.io.sentry.ILogger) o2).c(o3, o5, o4);
                    o4 = ((api.io.sentry.SentryOptions) arg1).getOutboxPath();
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    o2 = api.java.io.File.$allocate();
                    ((api.java.io.File) o2).$init(o4);
                    ((api.java.io.File) o2).mkdirs();
                    block = 13; continue;
                case 12:
                    o4 = "No outbox dir path is defined in options.";
                    o5 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                case 13:
                    o2 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
                    if (o2 == null) { block = 16; continue; }
                case 14:
                    o3 = api.java.io.File.$allocate();
                    ((api.java.io.File) o3).$init(o2);
                    ((api.java.io.File) o3).mkdirs();
                    o2 = ((api.io.sentry.SentryOptions) arg1).getEnvelopeDiskCache();
                    i2 = (o2 instanceof api.io.sentry.transport.NoOpEnvelopeCache ? 1 : 0);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o2 = api.io.sentry.cache.EnvelopeCache.x(arg1);
                    ((api.io.sentry.SentryOptions) arg1).setEnvelopeDiskCache(o2);
                case 16:
                    o2 = ((api.io.sentry.SentryOptions) arg1).getProfilingTracesDirPath();
                    i3 = ((api.io.sentry.SentryOptions) arg1).isProfilingEnabled();
                    if (i3 == 0) { block = 22; continue; }
                case 17:
                    if (o2 == null) { block = 22; continue; }
                case 18:
                    o3 = api.java.io.File.$allocate();
                    ((api.java.io.File) o3).$init(o2);
                    ((api.java.io.File) o3).mkdirs();
                case 19:
                    try {
                        o2 = ((api.io.sentry.SentryOptions) arg1).getExecutorService();
                        o4 = api.io.sentry.p1.$allocate();
                        ((api.io.sentry.p1) o4).$init(o3);
                        ((api.io.sentry.ISentryExecutorService) o2).submit(o4);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 22; continue;
                case 21:
                    o2 = caughtError;
                    o3 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o4 = api.io.sentry.SentryLevel.ERROR;
                    o5 = "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?";
                    ((api.io.sentry.ILogger) o3).b(o4, o5, o2);
                case 22:
                    o2 = ((api.io.sentry.SentryOptions) arg1).getModulesLoader();
                    i3 = ((api.io.sentry.SentryOptions) arg1).isSendModules();
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    o1 = api.io.sentry.internal.modules.NoOpModulesLoader.b();
                    ((api.io.sentry.SentryOptions) arg1).setModulesLoader(o1);
                    block = 26; continue;
                case 24:
                    i2 = (o2 instanceof api.io.sentry.internal.modules.NoOpModulesLoader ? 1 : 0);
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    o2 = api.io.sentry.internal.modules.CompositeModulesLoader.$allocate();
                    o3 = api.io.sentry.internal.modules.ManifestModulesLoader.$allocate();
                    o4 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.internal.modules.ManifestModulesLoader) o3).$init(o4);
                    o4 = api.io.sentry.internal.modules.ResourcesModulesLoader.$allocate();
                    o5 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.internal.modules.ResourcesModulesLoader) o4).$init(o5);
                    i5 = 2;
                    o5 = new api.io.sentry.internal.modules.IModulesLoader[i5];
                    ((Object[]) o5)[i1] = o3;
                    ((Object[]) o5)[i0] = o4;
                    o1 = api.java.util.Arrays.asList(o5);
                    o3 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.internal.modules.CompositeModulesLoader) o2).$init(o1, o3);
                    ((api.io.sentry.SentryOptions) arg1).setModulesLoader(o2);
                case 26:
                    o1 = ((api.io.sentry.SentryOptions) arg1).getDebugMetaLoader();
                    i1 = (o1 instanceof api.io.sentry.internal.debugmeta.NoOpDebugMetaLoader ? 1 : 0);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    o1 = api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader.$allocate();
                    o2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) o1).$init(o2);
                    ((api.io.sentry.SentryOptions) arg1).setDebugMetaLoader(o1);
                case 28:
                    o1 = ((api.io.sentry.SentryOptions) arg1).getDebugMetaLoader();
                    o1 = ((api.io.sentry.internal.debugmeta.IDebugMetaLoader) o1).a();
                    api.io.sentry.util.DebugMetaPropertiesApplier.c(arg1, o1);
                    o1 = ((api.io.sentry.SentryOptions) arg1).getMainThreadChecker();
                    i1 = (o1 instanceof api.io.sentry.util.thread.NoOpMainThreadChecker ? 1 : 0);
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    o1 = api.io.sentry.util.thread.MainThreadChecker.b();
                    ((api.io.sentry.SentryOptions) arg1).setMainThreadChecker(o1);
                case 30:
                    o1 = ((api.io.sentry.SentryOptions) arg1).getPerformanceCollectors();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    o1 = api.io.sentry.JavaMemoryCollector.$allocate();
                    ((api.io.sentry.JavaMemoryCollector) o1).$init();
                    ((api.io.sentry.SentryOptions) arg1).addPerformanceCollector(o1);
                case 32:
                    i1 = ((api.io.sentry.SentryOptions) arg1).isEnableBackpressureHandling();
                    if (i1 == 0) { block = 35; continue; }
                case 33:
                    i1 = api.io.sentry.util.Platform.c();
                    if (i1 == 0) { block = 35; continue; }
                case 34:
                    o1 = api.io.sentry.backpressure.BackpressureMonitor.$allocate();
                    o2 = api.io.sentry.HubAdapter.a();
                    ((api.io.sentry.backpressure.BackpressureMonitor) o1).$init(arg1, o2);
                    ((api.io.sentry.SentryOptions) arg1).setBackpressureMonitor(o1);
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getBackpressureMonitor();
                    ((api.io.sentry.backpressure.IBackpressureMonitor) arg1).start();
                case 35:
                    return i0;
                case 36:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 37:
                    api.io.sentry.Sentry.k();
                    return i1;
            }
        }
    }

    /** v()Z */
    public static int v() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.io.sentry.Sentry.p();
        i0 = ((api.io.sentry.IHub) o0).isEnabled();
        return i0;
    }

    /** w()Z */
    public static int w() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.io.sentry.Sentry.p();
        i0 = ((api.io.sentry.IHub) o0).e();
        return i0;
    }

    /** x(Lio/sentry/q2;)V */
    public static void x(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPathWithoutDsn();
                    if (o0 == null) { block = 27; continue; }
                case 1:
                    o1 = api.java.io.File.$allocate();
                    o2 = "app_start_profiling_config";
                    ((api.java.io.File) o1).$init$2(o0, o2);
                case 2:
                    try {
                        api.io.sentry.util.FileUtils.a(o1);
                        i0 = ((api.io.sentry.SentryOptions) arg1).isEnableAppStartProfiling();
                        if (i0 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.io.sentry.SentryOptions) arg1).isTracingEnabled();
                        if (i0 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        o1 = api.io.sentry.SentryLevel.INFO;
                        o2 = "Tracing is disabled and app start profiling will not start.";
                        i3 = 0;
                        o3 = null;
                        o3 = new api.java.lang.Object[i3];
                        ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        i0 = ((api.java.io.File) o1).createNewFile();
                        if (i0 == 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = api.io.sentry.Sentry.C(arg1);
                        o2 = api.io.sentry.SentryAppStartProfilingOptions.$allocate();
                        ((api.io.sentry.SentryAppStartProfilingOptions) o2).$init(arg1, o0);
                        o0 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o1 = api.java.io.BufferedWriter.$allocate();
                        o3 = api.java.io.OutputStreamWriter.$allocate();
                        o4 = api.io.sentry.Sentry.d;
                        ((api.java.io.OutputStreamWriter) o3).$init$2(o0, o4);
                        ((api.java.io.BufferedWriter) o1).$init(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        o3 = ((api.io.sentry.SentryOptions) arg1).getSerializer();
                        ((api.io.sentry.ISerializer) o3).a(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 11:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    block = 27; continue;
                case 14:
                    o1 = caughtError;
                    block = 21; continue;
                case 15:
                    o2 = caughtError;
                case 16:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 20; continue;
                case 18:
                    o1 = caughtError;
                case 19:
                    try {
                        ((api.java.lang.Throwable) o2).addSuppressed(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 20:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 21:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    block = 25; continue;
                case 23:
                    o0 = caughtError;
                case 24:
                    try {
                        ((api.java.lang.Throwable) o1).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 25:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 26:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Unable to create app start profiling config file. ";
                    ((api.io.sentry.ILogger) arg1).b(o1, o2, o0);
                case 27:
                    return;
            }
        }
    }

    /** y(Lio/sentry/q2;)V */
    public static void y(Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) arg1).loadLazyFields();
        return;
    }

    /** z(Ljava/io/File;)V */
    public static void z(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.io.File) arg1).listFiles();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[i1];
                    l3 = ((api.java.io.File) o2).lastModified();
                    l5 = api.io.sentry.Sentry.e;
                    o7 = api.java.util.concurrent.TimeUnit.MINUTES;
                    l8 = 5L;
                    l7 = ((api.java.util.concurrent.TimeUnit) o7).toMillis(l8);
                    l5 = l5 - l7;
                    i3 = Long.compare(l3, l5);
                    if (i3 >= 0) { block = 6; continue; }
                case 5:
                    api.io.sentry.util.FileUtils.a(o2);
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }
}
