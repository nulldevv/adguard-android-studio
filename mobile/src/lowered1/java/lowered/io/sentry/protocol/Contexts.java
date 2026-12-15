package lowered.io.sentry.protocol;

/** Contexts.java (io.sentry.protocol.c) */
public final class Contexts {
    /** Ljava/lang/Object; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.util.concurrent.ConcurrentHashMap) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.protocol.Contexts) self).e = o0;
        return;
    }

    /** <init>(Lio/sentry/protocol/c;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.util.concurrent.ConcurrentHashMap) self).$init();
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.io.sentry.protocol.Contexts) self).e = o0;
                    arg1 = ((api.java.util.AbstractMap) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 28; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    if (o0 == null) { block = 1; continue; }
                case 3:
                    o1 = ((api.java.util.Map$Entry) o0).getValue();
                    o2 = "app";
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    i2 = (o1 instanceof api.io.sentry.protocol.App ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.io.sentry.protocol.App.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.App.class);
                    ((api.io.sentry.protocol.App) o0).$init(o1);
                    ((api.io.sentry.protocol.Contexts) self).f(o0);
                    block = 1; continue;
                case 6:
                    o2 = "browser";
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    i2 = (o1 instanceof api.io.sentry.protocol.Browser ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.io.sentry.protocol.Browser.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.Browser.class);
                    ((api.io.sentry.protocol.Browser) o0).$init(o1);
                    ((api.io.sentry.protocol.Contexts) self).g(o0);
                    block = 1; continue;
                case 9:
                    o2 = "device";
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    i2 = (o1 instanceof api.io.sentry.protocol.Device ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.io.sentry.protocol.Device.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.Device.class);
                    ((api.io.sentry.protocol.Device) o0).$init(o1);
                    ((api.io.sentry.protocol.Contexts) self).h(o0);
                    block = 1; continue;
                case 12:
                    o2 = "os";
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    i2 = (o1 instanceof api.io.sentry.protocol.OperatingSystem ? 1 : 0);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o0 = api.io.sentry.protocol.OperatingSystem.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.OperatingSystem.class);
                    ((api.io.sentry.protocol.OperatingSystem) o0).$init(o1);
                    ((api.io.sentry.protocol.Contexts) self).j(o0);
                    block = 1; continue;
                case 15:
                    o2 = "runtime";
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 18; continue; }
                case 16:
                    i2 = (o1 instanceof api.io.sentry.protocol.SentryRuntime ? 1 : 0);
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o0 = api.io.sentry.protocol.SentryRuntime.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.SentryRuntime.class);
                    ((api.io.sentry.protocol.SentryRuntime) o0).$init(o1);
                    ((api.io.sentry.protocol.Contexts) self).l(o0);
                    block = 1; continue;
                case 18:
                    o2 = "gpu";
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 21; continue; }
                case 19:
                    i2 = (o1 instanceof api.io.sentry.protocol.Gpu ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o0 = api.io.sentry.protocol.Gpu.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.Gpu.class);
                    ((api.io.sentry.protocol.Gpu) o0).$init(o1);
                    ((api.io.sentry.protocol.Contexts) self).i(o0);
                    block = 1; continue;
                case 21:
                    o2 = "trace";
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 24; continue; }
                case 22:
                    i2 = (o1 instanceof api.io.sentry.SpanContext ? 1 : 0);
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.io.sentry.SpanContext.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.SpanContext.class);
                    ((api.io.sentry.SpanContext) o0).$init$2(o1);
                    ((api.io.sentry.protocol.Contexts) self).m(o0);
                    block = 1; continue;
                case 24:
                    o2 = "response";
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 27; continue; }
                case 25:
                    i2 = (o1 instanceof api.io.sentry.protocol.Response ? 1 : 0);
                    if (i2 == 0) { block = 27; continue; }
                case 26:
                    o0 = api.io.sentry.protocol.Response.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.protocol.Response.class);
                    ((api.io.sentry.protocol.Response) o0).$init(o1);
                    ((api.io.sentry.protocol.Contexts) self).k(o0);
                    block = 1; continue;
                case 27:
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.java.util.AbstractMap) self).put(o0, o1);
                    block = 1; continue;
                case 28:
                    return;
            }
        }
    }

    /** a()Lio/sentry/protocol/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "app";
        o1 = api.io.sentry.protocol.App.class;
        o0 = ((api.io.sentry.protocol.Contexts) self).n(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.App.class);
        return o0;
    }

    /** b()Lio/sentry/protocol/e; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "device";
        o1 = api.io.sentry.protocol.Device.class;
        o0 = ((api.io.sentry.protocol.Contexts) self).n(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.Device.class);
        return o0;
    }

    /** c()Lio/sentry/protocol/l; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "os";
        o1 = api.io.sentry.protocol.OperatingSystem.class;
        o0 = ((api.io.sentry.protocol.Contexts) self).n(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.OperatingSystem.class);
        return o0;
    }

    /** d()Lio/sentry/protocol/t; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "runtime";
        o1 = api.io.sentry.protocol.SentryRuntime.class;
        o0 = ((api.io.sentry.protocol.Contexts) self).n(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.SentryRuntime.class);
        return o0;
    }

    /** e()Lio/sentry/L2; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "trace";
        o1 = api.io.sentry.SpanContext.class;
        o0 = ((api.io.sentry.protocol.Contexts) self).n(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.io.sentry.SpanContext.class);
        return o0;
    }

    /** f(Lio/sentry/protocol/a;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "app";
        ((api.java.util.AbstractMap) self).put(o0, arg1);
        return;
    }

    /** g(Lio/sentry/protocol/b;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "browser";
        ((api.java.util.AbstractMap) self).put(o0, arg1);
        return;
    }

    /** h(Lio/sentry/protocol/e;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "device";
        ((api.java.util.AbstractMap) self).put(o0, arg1);
        return;
    }

    /** i(Lio/sentry/protocol/g;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "gpu";
        ((api.java.util.AbstractMap) self).put(o0, arg1);
        return;
    }

    /** j(Lio/sentry/protocol/l;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "os";
        ((api.java.util.AbstractMap) self).put(o0, arg1);
        return;
    }

    /** k(Lio/sentry/protocol/n;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.Contexts) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = "response";
                        ((api.java.util.AbstractMap) self).put(o1, arg1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(Lio/sentry/protocol/t;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "runtime";
        ((api.java.util.AbstractMap) self).put(o0, arg1);
        return;
    }

    /** m(Lio/sentry/L2;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "traceContext is required";
        api.io.sentry.util.Objects.c(arg1, o0);
        o0 = "trace";
        ((api.java.util.AbstractMap) self).put(o0, arg1);
        return;
    }

    /** n(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.AbstractMap) self).get(arg1);
                    i0 = ((api.java.lang.Class) arg2).isInstance(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg2).cast(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = ((api.java.util.concurrent.ConcurrentHashMap) self).keys();
                    o0 = api.java.util.Collections.list(o0);
                    api.java.util.Collections.sort(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.java.util.AbstractMap) self).get(o1);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 1; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
