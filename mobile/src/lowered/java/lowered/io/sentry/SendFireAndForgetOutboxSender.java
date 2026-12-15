package lowered.io.sentry;

/** SendFireAndForgetOutboxSender.java (io.sentry.m1) */
public final class SendFireAndForgetOutboxSender {
    /** Lio/sentry/i1; */
    public Object a;

    /** <init>(Lio/sentry/i1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "SendFireAndForgetDirPath is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SendCachedEnvelopeFireAndForgetIntegration$i1.class);
        ((api.io.sentry.SendFireAndForgetOutboxSender) self).a = arg1;
        return;
    }

    /** d(Lio/sentry/O;Lio/sentry/q2;)Lio/sentry/h1; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i9 = 0, iA1 = 0;
        long l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Hub is required";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = "SentryOptions is required";
                    api.io.sentry.util.Objects.c(arg2, o0);
                    o0 = ((api.io.sentry.SendFireAndForgetOutboxSender) self).a;
                    o0 = ((api.io.sentry.SendCachedEnvelopeFireAndForgetIntegration$i1) o0).a();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    i1 = ((api.io.sentry.SendCachedEnvelopeFireAndForgetIntegration$k1) self).e(o0, o1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = api.io.sentry.OutboxSender.$allocate();
                    o4 = ((api.io.sentry.SentryOptions) arg2).getEnvelopeReader();
                    o5 = ((api.io.sentry.SentryOptions) arg2).getSerializer();
                    o6 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    l7 = ((api.io.sentry.SentryOptions) arg2).getFlushTimeoutMillis();
                    i9 = ((api.io.sentry.SentryOptions) arg2).getMaxQueueSize();
                    o2 = o1;
                    o3 = arg1;
                    ((api.io.sentry.OutboxSender) o2).$init(o3, o4, o5, o6, l7, i9);
                    arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg1 = ((api.io.sentry.SendCachedEnvelopeFireAndForgetIntegration$k1) self).a(o1, o0, arg1);
                    return arg1;
                case 4:
                    arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg2 = api.io.sentry.SentryLevel.ERROR;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "No outbox dir path is defined in options.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
