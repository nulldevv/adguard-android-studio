package lowered.io.sentry.android.core;

/** EnvelopeFileObserverIntegration.java (io.sentry.android.core.EnvelopeFileObserverIntegration) */
public abstract class EnvelopeFileObserverIntegration {
    /** Lio/sentry/android/core/c0; */
    public Object e;
    /** Lio/sentry/ILogger; */
    public Object i;
    public boolean j;
    /** Ljava/lang/Object; */
    public Object k;

    /** n(Lio/sentry/q2;)Ljava/lang/String; */
    public abstract String n(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).j = i0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).k = o0;
        return;
    }

    /** f(Lio/sentry/android/core/EnvelopeFileObserverIntegration;Lio/sentry/O;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) arg1).p(arg2, arg3, arg4);
        return;
    }

    /** i()Lio/sentry/android/core/EnvelopeFileObserverIntegration; */
    public static Object i() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.android.core.EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.core.EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration) o0).$init(o1);
        return o0;
    }

    /** D(Lio/sentry/O;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void D(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null;
        int i1 = 0, i7 = 0;
        long l4 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.io.sentry.OutboxSender.$allocate();
                    o2 = ((api.io.sentry.SentryOptions) arg2).getEnvelopeReader();
                    o3 = ((api.io.sentry.SentryOptions) arg2).getSerializer();
                    o4 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    l5 = ((api.io.sentry.SentryOptions) arg2).getFlushTimeoutMillis();
                    i7 = ((api.io.sentry.SentryOptions) arg2).getMaxQueueSize();
                    o0 = o8;
                    o1 = arg1;
                    ((api.io.sentry.OutboxSender) o0).$init(o1, o2, o3, o4, l5, i7);
                    arg1 = api.io.sentry.android.core.EnvelopeFileObserver.$allocate();
                    o3 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    l4 = ((api.io.sentry.SentryOptions) arg2).getFlushTimeoutMillis();
                    o0 = arg1;
                    o1 = arg3;
                    o2 = o8;
                    ((api.io.sentry.android.core.EnvelopeFileObserver) o0).$init(o1, o2, o3, l4);
                    ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).e = arg1;
                case 1:
                    try {
                        ((api.android.os.FileObserver) arg1).startWatching();
                        arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        arg3 = api.io.sentry.SentryLevel.DEBUG;
                        o0 = "EnvelopeFileObserverIntegration installed.";
                        i1 = 0;
                        o1 = null;
                        o1 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) arg1).c(arg3, o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg3 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Failed to initialize EnvelopeFileObserverIntegration.";
                    ((api.io.sentry.ILogger) arg2).b(arg3, o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).k;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                case 1:
                    try {
                        ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).j = i1;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    o0 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).e;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    ((api.android.os.FileObserver) o0).stopWatching();
                    o0 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).i;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "EnvelopeFileObserverIntegration removed.";
                    i3 = 0;
                    o3 = null;
                    o3 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                case 5:
                    return;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    throw (Throwable) o1;
            }
        }
    }

    /** p(Lio/sentry/O;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void p(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).k;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).j;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).D(arg1, arg2, arg3);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = "SentryOptions is required";
                    api.io.sentry.util.Objects.c(arg2, o0);
                    o0 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).i = o0;
                    o0 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).n(arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).i;
                    arg2 = api.io.sentry.SentryLevel.WARNING;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    block = 6; continue;
                case 2:
                    o1 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).i;
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Registering EnvelopeFileObserverIntegration for path: %s";
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                case 3:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg2).getExecutorService();
                        o2 = api.io.sentry.android.core.d0.$allocate();
                        ((api.io.sentry.android.core.d0) o2).$init(self, arg1, arg2, o0);
                        ((api.io.sentry.ISentryExecutorService) o1).submit(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.android.core.EnvelopeFileObserverIntegration) self).i;
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "Failed to start EnvelopeFileObserverIntegration on executor thread.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg1);
                case 6:
                    return;
            }
        }
    }
}
