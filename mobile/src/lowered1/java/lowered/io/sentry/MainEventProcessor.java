package lowered.io.sentry;

/** MainEventProcessor.java (io.sentry.t0) */
public final class MainEventProcessor {
    /** Lio/sentry/q2; */
    public Object e;
    /** Lio/sentry/x2; */
    public Object i;
    /** Lio/sentry/b2; */
    public Object j;
    /** Lio/sentry/F; */
    public volatile Object k;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.MainEventProcessor) self).k = o0;
        o0 = "The SentryOptions is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryOptions.class);
        ((api.io.sentry.MainEventProcessor) self).e = arg1;
        o0 = api.io.sentry.SentryStackTraceFactory.$allocate();
        ((api.io.sentry.SentryStackTraceFactory) o0).$init(arg1);
        o1 = api.io.sentry.SentryExceptionFactory.$allocate();
        ((api.io.sentry.SentryExceptionFactory) o1).$init(o0);
        ((api.io.sentry.MainEventProcessor) self).j = o1;
        o1 = api.io.sentry.SentryThreadFactory.$allocate();
        ((api.io.sentry.SentryThreadFactory) o1).$init(o0, arg1);
        ((api.io.sentry.MainEventProcessor) self).i = o1;
        return;
    }

    /** D(Lio/sentry/u1;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).Q();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.protocol.User.$allocate();
                    ((api.io.sentry.protocol.User) o0).$init();
                    ((api.io.sentry.SentryBaseEvent) arg1).f0(o0);
                case 2:
                    arg1 = ((api.io.sentry.protocol.User) o0).l();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = "{{auto}}";
                    ((api.io.sentry.protocol.User) o0).o(arg1);
                case 4:
                    return;
            }
        }
    }

    /** E0(Lio/sentry/u1;)V */
    public static void E0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).L();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.MainEventProcessor) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getSdkVersion();
                    ((api.io.sentry.SentryBaseEvent) arg1).b0(o0);
                case 2:
                    return;
            }
        }
    }

    /** R(Lio/sentry/u1;)V */
    public static void R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.io.sentry.MainEventProcessor) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getProguardUuid();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.io.sentry.protocol.DebugImage.$allocate();
                    ((api.io.sentry.protocol.DebugImage) o1).$init();
                    o2 = "proguard";
                    ((api.io.sentry.protocol.DebugImage) o1).setType(o2);
                    o2 = ((api.io.sentry.MainEventProcessor) self).e;
                    o2 = ((api.io.sentry.SentryOptions) o2).getProguardUuid();
                    ((api.io.sentry.protocol.DebugImage) o1).setUuid(o2);
                    ((api.java.util.List) o0).add(o1);
                case 2:
                    o1 = ((api.io.sentry.MainEventProcessor) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getBundleIds();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.io.sentry.protocol.DebugImage.$allocate();
                    ((api.io.sentry.protocol.DebugImage) o3).$init();
                    o4 = "jvm";
                    ((api.io.sentry.protocol.DebugImage) o3).setType(o4);
                    ((api.io.sentry.protocol.DebugImage) o3).setDebugId(o2);
                    ((api.java.util.List) o0).add(o3);
                    block = 3; continue;
                case 5:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 12; continue; }
                case 6:
                    o1 = ((api.io.sentry.SentryBaseEvent) arg1).D();
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = api.io.sentry.protocol.DebugMeta.$allocate();
                    ((api.io.sentry.protocol.DebugMeta) o1).$init();
                case 8:
                    o2 = ((api.io.sentry.protocol.DebugMeta) o1).c();
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    ((api.io.sentry.protocol.DebugMeta) o1).d(o0);
                    block = 11; continue;
                case 10:
                    o2 = ((api.io.sentry.protocol.DebugMeta) o1).c();
                    ((api.java.util.List) o2).addAll(o0);
                case 11:
                    ((api.io.sentry.SentryBaseEvent) arg1).S(o1);
                case 12:
                    return;
            }
        }
    }

    /** X(Lio/sentry/u1;)V */
    public static void X(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).E();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.MainEventProcessor) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getDist();
                    ((api.io.sentry.SentryBaseEvent) arg1).T(o0);
                case 2:
                    return;
            }
        }
    }

    /** f0(Lio/sentry/u1;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).F();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.MainEventProcessor) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getEnvironment();
                    ((api.io.sentry.SentryBaseEvent) arg1).U(o0);
                case 2:
                    return;
            }
        }
    }

    /** s0(Lio/sentry/u1;)V */
    public static void s0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).I();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "java";
                    ((api.io.sentry.SentryBaseEvent) arg1).Y(o0);
                case 2:
                    return;
            }
        }
    }

    /** x0(Lio/sentry/u1;)V */
    public static void x0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).J();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.MainEventProcessor) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getRelease();
                    ((api.io.sentry.SentryBaseEvent) arg1).Z(o0);
                case 2:
                    return;
            }
        }
    }

    /** I0(Lio/sentry/u1;)V */
    public static void I0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).M();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.MainEventProcessor) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getServerName();
                    ((api.io.sentry.SentryBaseEvent) arg1).c0(o0);
                case 2:
                    o0 = ((api.io.sentry.MainEventProcessor) self).e;
                    i0 = ((api.io.sentry.SentryOptions) o0).isAttachServerName();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).M();
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    ((api.io.sentry.MainEventProcessor) self).p();
                    o0 = ((api.io.sentry.MainEventProcessor) self).k;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.io.sentry.MainEventProcessor) self).k;
                    o0 = ((api.io.sentry.HostnameCache) o0).d();
                    ((api.io.sentry.SentryBaseEvent) arg1).c0(o0);
                case 6:
                    return;
            }
        }
    }

    /** K(Lio/sentry/u1;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.MainEventProcessor) self).x0(arg1);
        ((api.io.sentry.MainEventProcessor) self).f0(arg1);
        ((api.io.sentry.MainEventProcessor) self).I0(arg1);
        ((api.io.sentry.MainEventProcessor) self).X(arg1);
        ((api.io.sentry.MainEventProcessor) self).E0(arg1);
        ((api.io.sentry.MainEventProcessor) self).P0(arg1);
        ((api.io.sentry.MainEventProcessor) self).D(arg1);
        return;
    }

    /** N(Lio/sentry/u1;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.MainEventProcessor) self).s0(arg1);
        return;
    }

    /** P0(Lio/sentry/u1;)V */
    public static void P0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    o1 = ((api.io.sentry.MainEventProcessor) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getTags();
                    ((api.java.util.HashMap) o0).$init(o1);
                    ((api.io.sentry.SentryBaseEvent) arg1).e0(o0);
                    block = 6; continue;
                case 2:
                    o0 = ((api.io.sentry.MainEventProcessor) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getTags();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.SentryBaseEvent) arg1).N();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i2 != 0) { block = 3; continue; }
                case 5:
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.io.sentry.SentryBaseEvent) arg1).d0(o2, o1);
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** Q0(Lio/sentry/a2;Lio/sentry/C;)V */
    public static void Q0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryEvent) arg1).t0();
                    if (o0 != null) { block = 22; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryEvent) arg1).p0();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 10; continue; }
                case 2:
                    i2 = ((api.java.util.List) o0).isEmpty();
                    if (i2 != 0) { block = 10; continue; }
                case 3:
                    o2 = ((api.java.util.List) o0).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.protocol.SentryException.class);
                    o4 = ((api.io.sentry.protocol.SentryException) o3).g();
                    if (o4 == null) { block = 4; continue; }
                case 6:
                    o4 = ((api.io.sentry.protocol.SentryException) o3).j();
                    if (o4 == null) { block = 4; continue; }
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 9:
                    o3 = ((api.io.sentry.protocol.SentryException) o3).j();
                    ((api.java.util.List) o1).add(o3);
                    block = 4; continue;
                case 10:
                    o2 = ((api.io.sentry.MainEventProcessor) self).e;
                    i2 = ((api.io.sentry.SentryOptions) o2).isAttachThreads();
                    if (i2 != 0) { block = 18; continue; }
                case 11:
                    o2 = api.io.sentry.hints.AbnormalExit.class;
                    i2 = api.io.sentry.util.HintUtils.h(arg2, o2);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o1 = ((api.io.sentry.MainEventProcessor) self).e;
                    i1 = ((api.io.sentry.SentryOptions) o1).isAttachStacktrace();
                    if (i1 == 0) { block = 22; continue; }
                case 14:
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 22; continue; }
                case 16:
                    iA2 = ((api.io.sentry.MainEventProcessor) self).v(arg2);
                    if (iA2 != 0) { block = 22; continue; }
                case 17:
                    arg2 = ((api.io.sentry.MainEventProcessor) self).i;
                    arg2 = ((api.io.sentry.SentryThreadFactory) arg2).a();
                    ((api.io.sentry.SentryEvent) arg1).E0(arg2);
                    block = 22; continue;
                case 18:
                    arg2 = api.io.sentry.util.HintUtils.g(arg2);
                    i0 = (arg2 instanceof api.io.sentry.hints.AbnormalExit ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg2 = bridge.Runtime.cast(arg2, api.io.sentry.hints.AbnormalExit.class);
                    iA2 = ((api.io.sentry.hints.AbnormalExit) arg2).d();
                    block = 21; continue;
                case 20:
                    iA2 = 0;
                    arg2 = null;
                case 21:
                    o0 = ((api.io.sentry.MainEventProcessor) self).i;
                    arg2 = ((api.io.sentry.SentryThreadFactory) o0).b(o1, iA2);
                    ((api.io.sentry.SentryEvent) arg1).E0(arg2);
                case 22:
                    return;
            }
        }
    }

    /** R0(Lio/sentry/u1;Lio/sentry/C;)Z */
    public static int R0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = api.io.sentry.util.HintUtils.u(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg2 = ((api.io.sentry.MainEventProcessor) self).e;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    arg1 = ((api.io.sentry.SentryBaseEvent) arg1).G();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Event was cached so not applying data relevant to the current app execution/version: %s";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.MainEventProcessor) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.MainEventProcessor) self).k;
                    ((api.io.sentry.HostnameCache) o0).c();
                case 2:
                    return;
            }
        }
    }

    /** f(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/r2; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.MainEventProcessor) self).N(arg1);
                    iA2 = ((api.io.sentry.MainEventProcessor) self).R0(arg1, arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.MainEventProcessor) self).K(arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** i(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.MainEventProcessor) self).N(arg1);
                    ((api.io.sentry.MainEventProcessor) self).l0(arg1);
                    ((api.io.sentry.MainEventProcessor) self).R(arg1);
                    ((api.io.sentry.MainEventProcessor) self).p0(arg1);
                    i0 = ((api.io.sentry.MainEventProcessor) self).R0(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.MainEventProcessor) self).K(arg1);
                    ((api.io.sentry.MainEventProcessor) self).Q0(arg1, arg2);
                case 2:
                    return arg1;
            }
        }
    }

    /** l0(Lio/sentry/a2;)V */
    public static void l0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryBaseEvent) arg1).P();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.io.sentry.MainEventProcessor) self).j;
                    o0 = ((api.io.sentry.SentryExceptionFactory) o1).c(o0);
                    ((api.io.sentry.SentryEvent) arg1).z0(o0);
                case 2:
                    return;
            }
        }
    }

    /** n(Lio/sentry/protocol/y;Lio/sentry/C;)Lio/sentry/protocol/y; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.MainEventProcessor) self).N(arg1);
                    ((api.io.sentry.MainEventProcessor) self).R(arg1);
                    iA2 = ((api.io.sentry.MainEventProcessor) self).R0(arg1, arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.MainEventProcessor) self).K(arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.MainEventProcessor) self).k;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = ((api.io.sentry.MainEventProcessor) self).k;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.io.sentry.HostnameCache.e();
                        ((api.io.sentry.MainEventProcessor) self).k = o0;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) o0;
                case 8:
                    return;
            }
        }
    }

    /** p0(Lio/sentry/a2;)V */
    public static void p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.MainEventProcessor) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getModulesLoader();
                    o0 = ((api.io.sentry.internal.modules.IModulesLoader) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.io.sentry.SentryEvent) arg1).s0();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.SentryEvent) arg1).D0(o0);
                    block = 5; continue;
                case 4:
                    ((api.java.util.Map) o1).putAll(o0);
                case 5:
                    return;
            }
        }
    }

    /** v(Lio/sentry/C;)Z */
    public static int v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.io.sentry.hints.Cached.class;
        iA1 = api.io.sentry.util.HintUtils.h(arg1, o0);
        return iA1;
    }
}
