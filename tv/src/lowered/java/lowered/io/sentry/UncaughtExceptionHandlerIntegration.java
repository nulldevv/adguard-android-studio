package lowered.io.sentry;

/** UncaughtExceptionHandlerIntegration.java (io.sentry.UncaughtExceptionHandlerIntegration) */
public final class UncaughtExceptionHandlerIntegration {
    /** Ljava/lang/Thread$UncaughtExceptionHandler; */
    public Object e;
    /** Lio/sentry/O; */
    public Object i;
    /** Lio/sentry/q2; */
    public Object j;
    public boolean k;
    /** Lio/sentry/c3; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.UncaughtExceptionHandler$a.c();
        ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).$init(o0);
        return;
    }

    /** <init>(Lio/sentry/c3;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).k = i0;
        o0 = "threadAdapter is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.UncaughtExceptionHandler.class);
        ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).l = arg1;
        return;
    }

    /** f(Ljava/lang/Thread;Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.protocol.Mechanism.$allocate();
        ((api.io.sentry.protocol.Mechanism) o0).$init();
        o1 = api.java.lang.Boolean.FALSE;
        ((api.io.sentry.protocol.Mechanism) o0).i(o1);
        o1 = "UncaughtExceptionHandler";
        ((api.io.sentry.protocol.Mechanism) o0).j(o1);
        o1 = api.io.sentry.exception.ExceptionMechanismException.$allocate();
        ((api.io.sentry.exception.ExceptionMechanismException) o1).$init(o0, arg2, arg1);
        return o1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).l;
                    o0 = ((api.io.sentry.UncaughtExceptionHandler) o0).b();
                    if (self != o0) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).l;
                    o1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).e;
                    ((api.io.sentry.UncaughtExceptionHandler) o0).a(o1);
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "UncaughtExceptionHandlerIntegration removed.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                case 3:
                    return;
            }
        }
    }

    /** u(Lio/sentry/O;Lio/sentry/q2;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).k;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg2 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Attempt to register a UncaughtExceptionHandlerIntegration twice.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                    return;
                case 2:
                    i0 = 1;
                    ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).k = i0;
                    o0 = "Hub is required";
                    arg1 = api.io.sentry.util.Objects.c(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.IHub.class);
                    ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).i = arg1;
                    arg1 = "SentryOptions is required";
                    arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
                    ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j = arg1;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.DEBUG;
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    i0 = ((api.io.sentry.SentryOptions) o0).isEnableUncaughtExceptionHandler();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "UncaughtExceptionHandlerIntegration enabled: %s";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o2, o0);
                    arg1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    iA1 = ((api.io.sentry.SentryOptions) arg1).isEnableUncaughtExceptionHandler();
                    if (iA1 == 0) { block = 8; continue; }
                case 3:
                    arg1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).l;
                    arg1 = ((api.io.sentry.UncaughtExceptionHandler) arg1).b();
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "default UncaughtExceptionHandler class=\'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o3 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(arg2, o2, o3);
                    i0 = (arg1 instanceof api.io.sentry.UncaughtExceptionHandlerIntegration ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.UncaughtExceptionHandlerIntegration.class);
                    arg1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) arg1).e;
                    ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).e = arg1;
                    block = 7; continue;
                case 6:
                    ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).e = arg1;
                case 7:
                    arg1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).l;
                    ((api.io.sentry.UncaughtExceptionHandler) arg1).a(self);
                    arg1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = "UncaughtExceptionHandlerIntegration installed.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, o1);
                    arg1 = "UncaughtExceptionHandler";
                    api.io.sentry.util.IntegrationUtils.a(arg1);
                case 8:
                    return;
            }
        }
    }

    /** uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V */
    public static void uncaughtException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    if (o0 == null) { block = 17; continue; }
                case 1:
                    o1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).i;
                    if (o1 == null) { block = 17; continue; }
                case 2:
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.INFO;
                    o2 = "Uncaught exception received.";
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o4);
                case 3:
                    try {
                        o0 = api.io.sentry.UncaughtExceptionHandlerIntegration$a.$allocate();
                        o1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                        l1 = ((api.io.sentry.SentryOptions) o1).getFlushTimeoutMillis();
                        o4 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                        o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                        ((api.io.sentry.UncaughtExceptionHandlerIntegration$a) o0).$init(l1, o4);
                        o1 = api.io.sentry.UncaughtExceptionHandlerIntegration.f(arg1, arg2);
                        o2 = api.io.sentry.SentryEvent.$allocate();
                        ((api.io.sentry.SentryEvent) o2).$init(o1);
                        o1 = api.io.sentry.SentryLevel.FATAL;
                        ((api.io.sentry.SentryEvent) o2).B0(o1);
                        o1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).i;
                        o1 = ((api.io.sentry.IHub) o1).k();
                        if (o1 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.io.sentry.SentryBaseEvent) o2).G();
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.io.sentry.SentryBaseEvent) o2).G();
                        ((api.io.sentry.UncaughtExceptionHandlerIntegration$a) o0).h(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = api.io.sentry.util.HintUtils.e(o0);
                        o4 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).i;
                        o4 = ((api.io.sentry.IHub) o4).z(o2, o1);
                        o5 = api.io.sentry.protocol.SentryId.i;
                        i4 = ((api.io.sentry.protocol.SentryId) o4).$equals(o5);
                        o1 = api.io.sentry.util.HintUtils.f(o1);
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o4 = api.io.sentry.hints.EventDropReason.MULTITHREADED_DEDUPLICATION;
                        i1 = ((api.java.lang.Object) o4).$equals(o1);
                        if (i1 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i0 = ((api.io.sentry.hints.BlockingFlushHint) o0).e();
                        if (i0 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                        o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                        o1 = api.io.sentry.SentryLevel.WARNING;
                        o4 = "Timed out waiting to flush event to disk before crashing. Event: %s";
                        o2 = ((api.io.sentry.SentryBaseEvent) o2).G();
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.io.sentry.ILogger) o0).c(o1, o4, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    o1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o4 = "Error sending uncaught exception to Sentry.";
                    ((api.io.sentry.ILogger) o1).b(o2, o4, o0);
                case 13:
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).e;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.INFO;
                    o2 = "Invoking inner uncaught exception handler.";
                    o3 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                    o0 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).e;
                    ((api.java.lang.Thread$UncaughtExceptionHandler) o0).uncaughtException(arg1, arg2);
                    block = 17; continue;
                case 15:
                    arg1 = ((api.io.sentry.UncaughtExceptionHandlerIntegration) self).j;
                    iA1 = ((api.io.sentry.SentryOptions) arg1).isPrintUncaughtStackTrace();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    ((api.java.lang.Throwable) arg2).printStackTrace();
                case 17:
                    return;
            }
        }
    }
}
