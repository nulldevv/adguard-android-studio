package lowered.C3;

/** AsyncLoggerDecorator.kt (C3.a) */
public final class AsyncLoggerDecorator {
    /** LC3/a$c; */
    public static Object k;
    /** LC3/n; */
    public Object delegate;
    /** Lt7/a; */
    public Object callerThreadName;
    /** Lt7/a; */
    public Object dispatcherSource;
    /** Lkotlin/jvm/functions/Function1; */
    public volatile Object d;
    /** Lm3/c; */
    public Object resolution;
    public volatile boolean f;
    /** Lm3/c; */
    public Object diagnosed;
    /** LC3/c; */
    public Object deliveryFailures;
    /** LC3/c; */
    public Object callerThreadFailures;
    /** LC3/c; */
    public Object labelFailures;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C3.AsyncLoggerDecorator$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C3.AsyncLoggerDecorator$c) o0).$init(o1);
        api.C3.AsyncLoggerDecorator.k = o0;
        return;
    }

    /** <init>(LC3/n;)V */
    public static void initialize(Object self, Object delegate) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(delegate, o0);
        o0 = api.C3.AsyncLoggerDecorator$a.e;
        o1 = api.C3.AsyncLoggerDecorator$b.e;
        ((api.C3.AsyncLoggerDecorator) self).$init(delegate, o0, o1);
        return;
    }

    /** <init>(LC3/n;Lt7/a;Lt7/a;)V */
    public static void initialize$2(Object self, Object delegate, Object callerThreadName, Object dispatcherSource) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(delegate, o0);
        o0 = "callerThreadName";
        api.kotlin.jvm.internal.Intrinsics.g(callerThreadName, o0);
        o0 = "dispatcherSource";
        api.kotlin.jvm.internal.Intrinsics.g(dispatcherSource, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C3.AsyncLoggerDecorator) self).delegate = delegate;
        ((api.C3.AsyncLoggerDecorator) self).callerThreadName = callerThreadName;
        ((api.C3.AsyncLoggerDecorator) self).dispatcherSource = dispatcherSource;
        delegate = api.m3.AtomicInt.$allocate();
        iA2 = 0;
        callerThreadName = null;
        ((api.m3.AtomicInt) delegate).$init(iA2);
        ((api.C3.AsyncLoggerDecorator) self).resolution = delegate;
        delegate = api.m3.AtomicInt.$allocate();
        ((api.m3.AtomicInt) delegate).$init(iA2);
        ((api.C3.AsyncLoggerDecorator) self).diagnosed = delegate;
        delegate = api.C3.c.$allocate();
        ((api.C3.c) delegate).$init();
        ((api.C3.AsyncLoggerDecorator) self).deliveryFailures = delegate;
        delegate = api.C3.c.$allocate();
        ((api.C3.c) delegate).$init();
        ((api.C3.AsyncLoggerDecorator) self).callerThreadFailures = delegate;
        delegate = api.C3.c.$allocate();
        ((api.C3.c) delegate).$init();
        ((api.C3.AsyncLoggerDecorator) self).labelFailures = delegate;
        return;
    }

    /** r(LC3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V */
    public static void r(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.C3.AsyncLoggerDecorator) arg1).w(arg2, arg3, arg4);
        return;
    }

    /** s(LC3/a;)LC3/n; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.C3.AsyncLoggerDecorator) arg1).delegate;
        return arg1;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        api.C3.Logger$a.d(self, arg1);
        return;
    }

    /** b(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.Logger$a.e(self, arg1, arg2);
        return;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.C3.Logger$a.k(self);
        return i0;
    }

    /** d(Lt7/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        api.C3.Logger$a.b(self, arg1);
        return;
    }

    /** debug(Ljava/lang/String;)V */
    public static void debug(Object self, Object message) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.AsyncLoggerDecorator$f.$allocate();
        ((api.C3.AsyncLoggerDecorator$f) o0).$init(self, message);
        ((api.C3.AsyncLoggerDecorator) self).u(o0);
        return;
    }

    /** debug(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void debug$2(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.Logger$a.a(self, arg1, arg2);
        return;
    }

    /** e(Lt7/a;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        api.C3.Logger$a.f(self, arg1);
        return;
    }

    /** error(Ljava/lang/String;)V */
    public static void error(Object self, Object message) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.AsyncLoggerDecorator$g.$allocate();
        ((api.C3.AsyncLoggerDecorator$g) o0).$init(self, message);
        ((api.C3.AsyncLoggerDecorator) self).u(o0);
        return;
    }

    /** error(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void error$2(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.Logger$a.c(self, arg1, arg2);
        return;
    }

    /** f()Ljava/lang/String; */
    public static Object getLabel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.C3.AsyncLoggerDecorator) self).delegate;
                        o0 = ((api.C3.Logger) o0).getLabel();
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = caughtError;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    block = 6; continue;
                case 4:
                    o1 = api.C3.LogFailures$g.a;
                    o2 = ((api.C3.AsyncLoggerDecorator) self).labelFailures;
                    o3 = "AsyncLoggerDecorator(unknown)";
                    o4 = "label";
                    ((api.C3.LogFailures$g) o1).h(o2, o3, o4, o0);
                    o0 = "unknown";
                case 5:
                    return o0;
                case 6:
                    throw (Throwable) o0;
            }
        }
    }

    /** g(Ljava/lang/Throwable;Lt7/a;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.Logger$a.i(self, arg1, arg2);
        return;
    }

    /** info(Ljava/lang/String;)V */
    public static void info(Object self, Object message) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.AsyncLoggerDecorator$h.$allocate();
        ((api.C3.AsyncLoggerDecorator$h) o0).$init(self, message);
        ((api.C3.AsyncLoggerDecorator) self).u(o0);
        return;
    }

    /** info(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void info$2(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.Logger$a.g(self, arg1, arg2);
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        api.C3.Logger$a.h(self, arg1);
        return;
    }

    /** k(Lt7/a;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        api.C3.Logger$a.o(self, arg1);
        return;
    }

    /** m(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.Logger$a.n(self, arg1, arg2);
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        api.C3.Logger$a.m(self, arg1);
        return;
    }

    /** o(Lt7/a;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        api.C3.Logger$a.j(self, arg1);
        return;
    }

    /** t(Ljava/lang/String;Ljava/lang/Exception;)V */
    public static void t(Object self, Object message, Object failure) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.C3.AsyncLoggerDecorator) self).broken = i0;
                    o1 = ((api.C3.AsyncLoggerDecorator) self).diagnosed;
                    i0 = ((api.m3.AtomicInt) o1).c(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) o0).e(self);
                case 3:
                    try {
                        o0 = api.C3.LogFailures$g.a;
                        o1 = ((api.C3.AsyncLoggerDecorator) self).y();
                        o2 = "dispatcher";
                        failure = ((api.C3.LogFailures$g) o0).a(o1, o2, failure);
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(message);
                        message = "\n";
                        ((api.java.lang.StringBuilder) o0).append(message);
                        ((api.java.lang.StringBuilder) o0).append(failure);
                        message = ((api.java.lang.StringBuilder) o0).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        failure = ((api.C3.AsyncLoggerDecorator) self).delegate;
                        ((api.C3.Logger) failure).error(message);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    message = caughtError;
                    block = 9; continue;
                case 7:
                    try {
                        failure = api.C3.LogFailures$g.a;
                        ((api.C3.LogFailures$g) failure).k(message);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    message = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) message).h(self);
                    return;
                case 9:
                    failure = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) failure).h(self);
                    throw (Throwable) message;
            }
        }
    }

    /** trace(Ljava/lang/String;)V */
    public static void trace(Object self, Object message) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.AsyncLoggerDecorator$i.$allocate();
        ((api.C3.AsyncLoggerDecorator$i) o0).$init(self, message);
        ((api.C3.AsyncLoggerDecorator) self).u(o0);
        return;
    }

    /** u(Lkotlin/jvm/functions/Function1;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.LogReentrancy.a;
                    i1 = ((api.C3.LogReentrancy) o0).m();
                    if (i1 != 0) { block = 16; continue; }
                case 1:
                    i0 = ((api.C3.LogReentrancy) o0).l(self);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    o0 = ((api.C3.AsyncLoggerDecorator) self).v();
                    i1 = ((api.C3.AsyncLoggerDecorator) self).broken;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    block = 7; continue;
                case 5:
                    o1 = ((api.C3.AsyncLoggerDecorator) self).dispatch;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = ((api.C3.AsyncLoggerDecorator) self).x();
                case 7:
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    ((api.C3.AsyncLoggerDecorator) self).w(o0, arg1, i2);
                    return;
                case 9:
                    o3 = api.C3.AsyncLoggerDecorator$d.$allocate();
                    ((api.C3.AsyncLoggerDecorator$d) o3).$init(self, o0, arg1);
                case 10:
                    try {
                        o4 = api.C3.AsyncLoggerDecorator$e.$allocate();
                        ((api.C3.AsyncLoggerDecorator$e) o4).$init(o3);
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(o4);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 16; continue;
                case 12:
                    o1 = caughtError;
                    i3 = ((api.C3.AsyncLoggerDecorator$d) o3).a();
                    o4 = "The dispatcher of the asynchronous logger failed; messages are written synchronously from now on";
                    ((api.C3.AsyncLoggerDecorator) self).t(o4, o1);
                    if (i3 == 0) { block = 16; continue; }
                case 13:
                    ((api.C3.AsyncLoggerDecorator) self).w(o0, arg1, i2);
                    block = 16; continue;
                case 14:
                    i1 = ((api.C3.AsyncLoggerDecorator$d) o3).a();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    ((api.C3.AsyncLoggerDecorator) self).w(o0, arg1, i2);
                case 16:
                    return;
            }
        }
    }

    /** v()Ljava/lang/String; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.C3.AsyncLoggerDecorator) self).callerThreadName;
                        o0 = ((api.t7.Functions$a) o0).invoke();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = caughtError;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    block = 6; continue;
                case 4:
                    o1 = api.C3.LogFailures$g.a;
                    o2 = ((api.C3.AsyncLoggerDecorator) self).callerThreadFailures;
                    o3 = ((api.C3.AsyncLoggerDecorator) self).y();
                    o4 = "caller-thread source";
                    ((api.C3.LogFailures$g) o1).h(o2, o3, o4, o0);
                    o0 = "unknown";
                case 5:
                    return o0;
                case 6:
                    throw (Throwable) o0;
            }
        }
    }

    /** w(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V */
    public static void w(Object self, Object threadName, Object arg2, int asynchronous) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) o0).e(self);
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(threadName);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.C3.LogReentrancy) o0).h(self);
                    block = 9; continue;
                case 3:
                    threadName = caughtError;
                    block = 11; continue;
                case 4:
                    threadName = caughtError;
                case 5:
                    try {
                        arg2 = api.C3.LogFailures$g.a;
                        oA3 = ((api.C3.AsyncLoggerDecorator) self).deliveryFailures;
                        o0 = ((api.C3.AsyncLoggerDecorator) self).y();
                        o1 = "delivery";
                        ((api.C3.LogFailures$g) arg2).h(oA3, o0, o1, threadName);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    threadName = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) threadName).h(self);
                    block = 9; continue;
                case 7:
                    threadName = caughtError;
                    if (asynchronous == 0) { block = 10; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    return;
                case 10:
                    try {
                        throw (Throwable) threadName;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    arg2 = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) arg2).h(self);
                    throw (Throwable) threadName;
            }
        }
    }

    /** warn(Ljava/lang/String;)V */
    public static void warn(Object self, Object message) throws Throwable {
        Object o0 = null;
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.AsyncLoggerDecorator$j.$allocate();
        ((api.C3.AsyncLoggerDecorator$j) o0).$init(self, message);
        ((api.C3.AsyncLoggerDecorator) self).u(o0);
        return;
    }

    /** warn(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void warn$2(Object self, Object arg1, Object arg2) throws Throwable {
        api.C3.Logger$a.l(self, arg1, arg2);
        return;
    }

    /** x()Lkotlin/jvm/functions/Function1; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C3.AsyncLoggerDecorator) self).resolution;
                    i1 = 1;
                    i0 = ((api.m3.AtomicInt) o0).c(i1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    try {
                        o2 = ((api.C3.AsyncLoggerDecorator) self).dispatcherSource;
                        o2 = ((api.t7.Functions$a) o2).invoke();
                        o2 = bridge.Runtime.cast(o2, api.kotlin.jvm.functions.Function1.class);
                        if (o2 == null) { block = 8; continue; }
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.C3.AsyncLoggerDecorator) self).dispatch = o2;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o1 = o2;
                    block = 8; continue;
                case 6:
                    o1 = caughtError;
                    block = 16; continue;
                case 7:
                    o2 = caughtError;
                    block = 12; continue;
                case 8:
                    o2 = ((api.C3.AsyncLoggerDecorator) self).dispatch;
                    if (o2 != null) { block = 11; continue; }
                case 9:
                    i2 = ((api.C3.AsyncLoggerDecorator) self).broken;
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.C3.AsyncLoggerDecorator) self).resolution;
                    ((api.m3.AtomicInt) o2).d(i0);
                case 11:
                    return o1;
                case 12:
                    try {
                        o3 = "Cannot resolve the dispatcher of the asynchronous logger; messages are written synchronously from now on";
                        ((api.C3.AsyncLoggerDecorator) self).t(o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    o2 = ((api.C3.AsyncLoggerDecorator) self).dispatch;
                    if (o2 != null) { block = 23; continue; }
                case 14:
                    i2 = ((api.C3.AsyncLoggerDecorator) self).broken;
                    if (i2 != 0) { block = 23; continue; }
                case 15:
                    o2 = ((api.C3.AsyncLoggerDecorator) self).resolution;
                    ((api.m3.AtomicInt) o2).d(i0);
                    block = 23; continue;
                case 16:
                    o2 = ((api.C3.AsyncLoggerDecorator) self).dispatch;
                    if (o2 != null) { block = 19; continue; }
                case 17:
                    i2 = ((api.C3.AsyncLoggerDecorator) self).broken;
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    o2 = ((api.C3.AsyncLoggerDecorator) self).resolution;
                    ((api.m3.AtomicInt) o2).d(i0);
                case 19:
                    throw (Throwable) o1;
                case 20:
                    o2 = ((api.C3.AsyncLoggerDecorator) self).dispatch;
                    if (o2 != null) { block = 23; continue; }
                case 21:
                    i2 = ((api.C3.AsyncLoggerDecorator) self).broken;
                    if (i2 != 0) { block = 23; continue; }
                case 22:
                    block = 15; continue;
                case 23:
                    return o1;
            }
        }
    }

    /** y()Ljava/lang/String; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) o0).e(self);
                case 1:
                    try {
                        o1 = ((api.C3.AsyncLoggerDecorator) self).delegate;
                        o1 = api.C3.LoggerExtenstions.b(o1);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "AsyncLoggerDecorator(";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ")";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.C3.LogReentrancy) o0).h(self);
                    return o1;
                case 3:
                    o0 = caughtError;
                    o1 = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) o1).h(self);
                    throw (Throwable) o0;
            }
        }
    }
}
