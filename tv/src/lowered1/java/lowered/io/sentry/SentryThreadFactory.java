package lowered.io.sentry;

/** SentryThreadFactory.java (io.sentry.x2) */
public final class SentryThreadFactory {
    /** Lio/sentry/w2; */
    public Object a;
    /** Lio/sentry/q2; */
    public Object b;

    /** <init>(Lio/sentry/w2;Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "The SentryStackTraceFactory is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryStackTraceFactory.class);
        ((api.io.sentry.SentryThreadFactory) self).a = arg1;
        arg1 = "The SentryOptions is required";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
        ((api.io.sentry.SentryThreadFactory) self).b = arg1;
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.java.lang.Thread.currentThread();
        o2 = ((api.java.lang.Thread) o1).getStackTrace();
        ((api.java.util.Map) o0).put(o1, o2);
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o0 = ((api.io.sentry.SentryThreadFactory) self).c(o0, o1, i2);
        return o0;
    }

    /** b(Ljava/util/List;Z)Ljava/util/List; */
    public static Object b(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Thread.getAllStackTraces();
        arg1 = ((api.io.sentry.SentryThreadFactory) self).c(o0, arg1, arg2);
        return arg1;
    }

    /** c(Ljava/util/Map;Ljava/util/List;Z)Ljava/util/List; */
    public static Object c(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    i1 = ((api.java.util.Map) arg1).isEmpty();
                    if (i1 != 0) { block = 12; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.java.util.Map) arg1).containsKey(o0);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.lang.Thread) o0).getStackTrace();
                    ((api.java.util.Map) arg1).put(o0, o2);
                case 3:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Thread.class);
                    if (o3 != o0) { block = 7; continue; }
                case 6:
                    if (arg3 == 0) { block = 9; continue; }
                case 7:
                    if (arg2 == null) { block = 10; continue; }
                case 8:
                    l3 = ((api.java.lang.Thread) o3).getId();
                    o3 = api.java.lang.Long.valueOf(l3);
                    i3 = ((api.java.util.List) arg2).contains(o3);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    i3 = 1;
                    block = 11; continue;
                case 10:
                    i3 = 0;
                    o3 = null;
                case 11:
                    o4 = ((api.java.util.Map$Entry) o2).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.StackTraceElement[].class);
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Thread.class);
                    o2 = ((api.io.sentry.SentryThreadFactory) self).d(i3, o4, o2);
                    ((api.java.util.List) o1).add(o2);
                    block = 4; continue;
                case 12:
                    i1 = 0;
                    o1 = null;
                case 13:
                    return o1;
            }
        }
    }

    /** d(Z[Ljava/lang/StackTraceElement;Ljava/lang/Thread;)Lio/sentry/protocol/x; */
    public static Object d(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.SentryThread.$allocate();
                    ((api.io.sentry.protocol.SentryThread) o0).$init();
                    o1 = ((api.java.lang.Thread) arg3).getName();
                    ((api.io.sentry.protocol.SentryThread) o0).w(o1);
                    i1 = ((api.java.lang.Thread) arg3).getPriority();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.io.sentry.protocol.SentryThread) o0).x(o1);
                    l1 = ((api.java.lang.Thread) arg3).getId();
                    o1 = api.java.lang.Long.valueOf(l1);
                    ((api.io.sentry.protocol.SentryThread) o0).u(o1);
                    i1 = ((api.java.lang.Thread) arg3).isDaemon();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.protocol.SentryThread) o0).s(o1);
                    arg3 = ((api.java.lang.Thread) arg3).getState();
                    arg3 = ((api.java.lang.Enum) arg3).name();
                    ((api.io.sentry.protocol.SentryThread) o0).z(arg3);
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    ((api.io.sentry.protocol.SentryThread) o0).q(oA1);
                    oA1 = ((api.io.sentry.SentryThreadFactory) self).a;
                    iA3 = 0;
                    arg3 = null;
                    oA1 = ((api.io.sentry.SentryStackTraceFactory) oA1).e(arg2, iA3);
                    arg2 = ((api.io.sentry.SentryThreadFactory) self).b;
                    iA2 = ((api.io.sentry.SentryOptions) arg2).isAttachStacktrace();
                    if (iA2 == 0) { block = 4; continue; }
                case 1:
                    if (oA1 == null) { block = 4; continue; }
                case 2:
                    iA2 = ((api.java.util.List) oA1).isEmpty();
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    arg2 = api.io.sentry.protocol.SentryStackTrace.$allocate();
                    ((api.io.sentry.protocol.SentryStackTrace) arg2).$init(oA1);
                    oA1 = api.java.lang.Boolean.TRUE;
                    ((api.io.sentry.protocol.SentryStackTrace) arg2).e(oA1);
                    ((api.io.sentry.protocol.SentryThread) o0).y(arg2);
                case 4:
                    return o0;
            }
        }
    }
}
