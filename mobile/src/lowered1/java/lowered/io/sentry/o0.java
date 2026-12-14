package lowered.io.sentry;

/** io.sentry.o0 */
public final class o0 {
    /** Lio/sentry/q0; */
    public Object a;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.io.sentry.q0.$allocate();
        ((api.io.sentry.q0) o0).$init(arg1);
        ((api.io.sentry.o0) self).a = o0;
        return;
    }

    /** a(Lio/sentry/N0;Lio/sentry/ILogger;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.N0) arg1).j();
                    block = 43; continue;
                case 2:
                    i0 = (arg3 instanceof api.java.lang.Character ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Character.class);
                    iA2 = ((api.java.lang.Character) arg3).charValue();
                    arg2 = api.java.lang.Character.$toString(iA2);
                    ((api.io.sentry.N0) arg1).c(arg2);
                    block = 43; continue;
                case 4:
                    i0 = (arg3 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    ((api.io.sentry.N0) arg1).c(arg3);
                    block = 43; continue;
                case 6:
                    i0 = (arg3 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg3).booleanValue();
                    ((api.io.sentry.N0) arg1).d(iA2);
                    block = 43; continue;
                case 8:
                    i0 = (arg3 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    ((api.io.sentry.N0) arg1).f(arg3);
                    block = 43; continue;
                case 10:
                    i0 = (arg3 instanceof api.java.util.Date ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Date.class);
                    ((api.io.sentry.o0) self).c(arg1, arg2, arg3);
                    block = 43; continue;
                case 12:
                    i0 = (arg3 instanceof api.java.util.TimeZone ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.TimeZone.class);
                    ((api.io.sentry.o0) self).e(arg1, arg2, arg3);
                    block = 43; continue;
                case 14:
                    i0 = (arg3 instanceof api.io.sentry.r0 ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg3 = bridge.Runtime.cast(arg3, api.io.sentry.r0.class);
                    ((api.io.sentry.r0) arg3).serialize(arg1, arg2);
                    block = 43; continue;
                case 16:
                    i0 = (arg3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Collection.class);
                    ((api.io.sentry.o0) self).b(arg1, arg2, arg3);
                    block = 43; continue;
                case 18:
                    o0 = ((api.java.lang.Object) arg3).$getClass();
                    i0 = ((api.java.lang.Class) o0).isArray();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Object[].class);
                    arg3 = api.java.util.Arrays.asList(arg3);
                    ((api.io.sentry.o0) self).b(arg1, arg2, arg3);
                    block = 43; continue;
                case 20:
                    i0 = (arg3 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map.class);
                    ((api.io.sentry.o0) self).d(arg1, arg2, arg3);
                    block = 43; continue;
                case 22:
                    i0 = (arg3 instanceof api.java.util.Locale ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    arg2 = ((api.java.lang.Object) arg3).$toString();
                    ((api.io.sentry.N0) arg1).c(arg2);
                    block = 43; continue;
                case 24:
                    i0 = (arg3 instanceof api.java.util.concurrent.atomic.AtomicIntegerArray ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.concurrent.atomic.AtomicIntegerArray.class);
                    arg3 = api.io.sentry.util.l.a(arg3);
                    ((api.io.sentry.o0) self).b(arg1, arg2, arg3);
                    block = 43; continue;
                case 26:
                    i0 = (arg3 instanceof api.java.util.concurrent.atomic.AtomicBoolean ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.concurrent.atomic.AtomicBoolean.class);
                    iA2 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg3).get();
                    ((api.io.sentry.N0) arg1).d(iA2);
                    block = 43; continue;
                case 28:
                    i0 = (arg3 instanceof api.java.net.URI ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    arg2 = ((api.java.lang.Object) arg3).$toString();
                    ((api.io.sentry.N0) arg1).c(arg2);
                    block = 43; continue;
                case 30:
                    i0 = (arg3 instanceof api.java.net.InetAddress ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    arg2 = ((api.java.lang.Object) arg3).$toString();
                    ((api.io.sentry.N0) arg1).c(arg2);
                    block = 43; continue;
                case 32:
                    i0 = (arg3 instanceof api.java.util.UUID ? 1 : 0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    arg2 = ((api.java.lang.Object) arg3).$toString();
                    ((api.io.sentry.N0) arg1).c(arg2);
                    block = 43; continue;
                case 34:
                    i0 = (arg3 instanceof api.java.util.Currency ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    arg2 = ((api.java.lang.Object) arg3).$toString();
                    ((api.io.sentry.N0) arg1).c(arg2);
                    block = 43; continue;
                case 36:
                    i0 = (arg3 instanceof api.java.util.Calendar ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Calendar.class);
                    arg3 = api.io.sentry.util.l.c(arg3);
                    ((api.io.sentry.o0) self).d(arg1, arg2, arg3);
                    block = 43; continue;
                case 38:
                    o0 = ((api.java.lang.Object) arg3).$getClass();
                    i0 = ((api.java.lang.Class) o0).isEnum();
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    arg2 = ((api.java.lang.Object) arg3).$toString();
                    ((api.io.sentry.N0) arg1).c(arg2);
                    block = 43; continue;
                case 40:
                    try {
                        o0 = ((api.io.sentry.o0) self).a;
                        arg3 = ((api.io.sentry.q0) o0).d(arg3, arg2);
                        ((api.io.sentry.o0) self).a(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 41:
                    block = 43; continue;
                case 42:
                    arg3 = caughtError;
                    o0 = api.io.sentry.h2.ERROR;
                    o1 = "Failed serializing unknown object.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg3);
                    arg2 = "[OBJECT]";
                    ((api.io.sentry.N0) arg1).c(arg2);
                case 43:
                    return;
            }
        }
    }

    /** b(Lio/sentry/N0;Lio/sentry/ILogger;Ljava/util/Collection;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.N0) arg1).o();
                    arg3 = ((api.java.util.Collection) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    ((api.io.sentry.o0) self).a(arg1, arg2, o0);
                    block = 1; continue;
                case 3:
                    ((api.io.sentry.N0) arg1).l();
                    return;
            }
        }
    }

    /** c(Lio/sentry/N0;Lio/sentry/ILogger;Ljava/util/Date;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg3 = api.io.sentry.j.g(arg3);
                        ((api.io.sentry.N0) arg1).c(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = caughtError;
                    o0 = api.io.sentry.h2.ERROR;
                    o1 = "Error when serializing Date";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg3);
                    ((api.io.sentry.N0) arg1).j();
                case 3:
                    return;
            }
        }
    }

    /** d(Lio/sentry/N0;Lio/sentry/ILogger;Ljava/util/Map;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.N0) arg1).m();
                    o0 = ((api.java.util.Map) arg3).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    i2 = (o1 instanceof api.java.lang.String ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.io.sentry.N0) arg1).n(o2);
                    o1 = ((api.java.util.Map) arg3).get(o1);
                    ((api.io.sentry.o0) self).a(arg1, arg2, o1);
                    block = 1; continue;
                case 4:
                    ((api.io.sentry.N0) arg1).k();
                    return;
            }
        }
    }

    /** e(Lio/sentry/N0;Lio/sentry/ILogger;Ljava/util/TimeZone;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg3 = ((api.java.util.TimeZone) arg3).getID();
                        ((api.io.sentry.N0) arg1).c(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = caughtError;
                    o0 = api.io.sentry.h2.ERROR;
                    o1 = "Error when serializing TimeZone";
                    ((api.io.sentry.ILogger) arg2).b(o0, o1, arg3);
                    ((api.io.sentry.N0) arg1).j();
                case 3:
                    return;
            }
        }
    }
}
