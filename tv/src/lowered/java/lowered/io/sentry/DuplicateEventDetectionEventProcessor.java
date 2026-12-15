package lowered.io.sentry;

/** DuplicateEventDetectionEventProcessor.java (io.sentry.s) */
public final class DuplicateEventDetectionEventProcessor {
    /** Ljava/util/Map; */
    public Object e;
    /** Lio/sentry/q2; */
    public Object i;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.WeakHashMap.$allocate();
        ((api.java.util.WeakHashMap) o0).$init();
        o0 = api.java.util.Collections.synchronizedMap(o0);
        ((api.io.sentry.DuplicateEventDetectionEventProcessor) self).e = o0;
        o0 = "options are required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
        ((api.io.sentry.DuplicateEventDetectionEventProcessor) self).i = arg1;
        return;
    }

    /** a(Ljava/lang/Throwable;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 1:
                    o1 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.lang.Throwable) arg1).getCause();
                    ((api.java.util.List) o0).add(o1);
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** b(Ljava/util/Map;Ljava/util/List;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i0 = ((api.java.util.Map) arg1).containsKey(o0);
                    if (i0 == 0) { block = 1; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** i(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.io.sentry.DuplicateEventDetectionEventProcessor) self).i;
                    iA2 = ((api.io.sentry.SentryOptions) arg2).isEnableDeduplication();
                    if (iA2 == 0) { block = 7; continue; }
                case 1:
                    arg2 = ((api.io.sentry.SentryBaseEvent) arg1).O();
                    if (arg2 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.io.sentry.DuplicateEventDetectionEventProcessor) self).e;
                    i0 = ((api.java.util.Map) o0).containsKey(arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.io.sentry.DuplicateEventDetectionEventProcessor) self).e;
                    o2 = api.io.sentry.DuplicateEventDetectionEventProcessor.a(arg2);
                    i0 = api.io.sentry.DuplicateEventDetectionEventProcessor.b(o0, o2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.io.sentry.DuplicateEventDetectionEventProcessor) self).e;
                    ((api.java.util.Map) o0).put(arg2, o1);
                    block = 8; continue;
                case 6:
                    arg2 = ((api.io.sentry.DuplicateEventDetectionEventProcessor) self).i;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o2 = "Duplicate Exception detected. Event %s will be discarded.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o2, arg1);
                    return o1;
                case 7:
                    arg2 = ((api.io.sentry.DuplicateEventDetectionEventProcessor) self).i;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Event deduplication is disabled.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                case 8:
                    return arg1;
            }
        }
    }
}
