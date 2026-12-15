package lowered.C3;

/** LoggerManager.kt (C3.r) */
public final class LoggerManager {
    /** LC3/r; */
    public static Object a;
    /** LC3/c; */
    public static Object callerThreadFailures;
    /** Ljava/lang/Object; */
    public static Object sync;
    public static volatile int d;
    /** Ljava/util/List; */
    public static Object internalLoggers;
    /** Ljava/util/List; */
    public static Object unprocessedMessages;
    /** Lt7/a; */
    public static Object callerThreadNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.C3.LoggerManager.$allocate();
        ((api.C3.LoggerManager) o0).$init();
        api.C3.LoggerManager.a = o0;
        o0 = api.C3.c.$allocate();
        ((api.C3.c) o0).$init();
        api.C3.LoggerManager.callerThreadFailures = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.C3.LoggerManager.sync = o0;
        o0 = api.C3.LogLevel.Info;
        i0 = ((api.C3.LogLevel) o0).getNumber();
        api.C3.LoggerManager.allowedLogLevel = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        api.C3.LoggerManager.internalLoggers = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        api.C3.LoggerManager.unprocessedMessages = o0;
        o0 = api.C3.LoggerManager$b.e;
        api.C3.LoggerManager.callerThreadNames = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LC3/e;)V */
    public static void a(Object self, Object internalLogger) throws Throwable {
        Object o0 = null;
        o0 = "internalLogger";
        api.kotlin.jvm.internal.Intrinsics.g(internalLogger, o0);
        o0 = api.C3.LoggerManager.internalLoggers;
        ((api.java.util.List) o0).add(internalLogger);
        return;
    }

    /** b(LC3/i;)Z */
    public static int b(Object self, Object logLevel) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.C3.LogLevel) logLevel).getNumber();
                    i0 = api.C3.LoggerManager.allowedLogLevel;
                    if (iA1 > i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    logLevel = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.LoggerManager.sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.C3.LogReentrancy.a;
                        ((api.C3.LogReentrancy) o1).g();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 2:
                    try {
                        o1 = api.C3.LoggerManager.internalLoggers;
                        o1 = api.f7.q.Z0(o1);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.C3.InternalLogger.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.C3.InternalLogger) o2).b();
                        o2 = api.e7.Unit.a;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 3; continue;
                case 7:
                    o1 = caughtError;
                    block = 15; continue;
                case 8:
                    o3 = caughtError;
                    block = 10; continue;
                case 9:
                    o1 = caughtError;
                    block = 11; continue;
                case 10:
                    try {
                        o4 = api.C3.LogFailures$g.a;
                        o5 = ((api.C3.InternalLogger) o2).c();
                        o6 = api.C3.LoggerManager.a;
                        o2 = ((api.C3.LoggerManager) o6).n(o2);
                        o6 = "sink flush";
                        ((api.C3.LogFailures$g) o4).h(o5, o2, o6, o3);
                        o2 = api.e7.Unit.a;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        o1 = api.C3.LogReentrancy.a;
                        ((api.C3.LogReentrancy) o1).j();
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return;
                case 14:
                    o1 = caughtError;
                    block = 16; continue;
                case 15:
                    try {
                        o2 = api.C3.LogReentrancy.a;
                        ((api.C3.LogReentrancy) o2).j();
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.C3.LoggerManager.callerThreadNames;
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
                    o2 = api.C3.LoggerManager.callerThreadFailures;
                    o3 = "LoggerManager";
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

    /** e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void e(Object self, Object label, Object message, Object callerThreadName) throws Throwable {
        Object o0 = null;
        o0 = "label";
        api.kotlin.jvm.internal.Intrinsics.g(label, o0);
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.LogLevel.Debug;
        ((api.C3.LoggerManager) self).l(o0, label, message, callerThreadName);
        return;
    }

    /** f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void f(Object self, Object label, Object message, Object callerThreadName) throws Throwable {
        Object o0 = null;
        o0 = "label";
        api.kotlin.jvm.internal.Intrinsics.g(label, o0);
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.LogLevel.Error;
        ((api.C3.LoggerManager) self).l(o0, label, message, callerThreadName);
        return;
    }

    /** g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void g(Object self, Object label, Object message, Object callerThreadName) throws Throwable {
        Object o0 = null;
        o0 = "label";
        api.kotlin.jvm.internal.Intrinsics.g(label, o0);
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.LogLevel.Info;
        ((api.C3.LoggerManager) self).l(o0, label, message, callerThreadName);
        return;
    }

    /** h()Z */
    public static int isDebugEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.LogLevel.Debug;
                    i0 = ((api.C3.LogLevel) o0).getNumber();
                    i1 = api.C3.LoggerManager.allowedLogLevel;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** i(LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void i(Object self, Object logLevel, Object threadName, Object label, Object message) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) o0).g();
                case 1:
                    try {
                        o0 = api.C3.LoggerManager.internalLoggers;
                        o0 = api.f7.q.Z0(o0);
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o3 = o1;
                        o3 = bridge.Runtime.cast(o3, api.C3.InternalLogger.class);
                        o2 = api.C3.LoggerManager.a;
                        o4 = logLevel;
                        o5 = threadName;
                        o6 = label;
                        o7 = message;
                        ((api.C3.LoggerManager) o2).q(o3, o4, o5, o6, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    logLevel = caughtError;
                    block = 7; continue;
                case 6:
                    logLevel = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) logLevel).j();
                    return;
                case 7:
                    threadName = api.C3.LogReentrancy.a;
                    ((api.C3.LogReentrancy) threadName).j();
                    throw (Throwable) logLevel;
            }
        }
    }

    /** j(LC3/e;Ljava/lang/Throwable;)V */
    public static void j(Object self, Object logger, Object failure) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.C3.LogFailures$g.a;
                        o1 = ((api.C3.InternalLogger) logger).d();
                        logger = ((api.C3.LoggerManager) self).n(logger);
                        o2 = "sink write";
                        ((api.C3.LogFailures$g) o0).h(o1, logger, o2, failure);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }

    /** k(Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.C3.LoggerManager) self).d();
                    o1 = api.C3.LoggerManager.sync;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(self);
                        arg1 = api.C3.LoggerManager.a;
                        o2 = api.C3.LogLevel.Trace;
                        o3 = "root";
                        o4 = api.C3.LoggerManager.unprocessedMessages;
                        i4 = ((api.java.util.List) o4).size();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Initiating a journal\u2026 Done. The unprocessed messages will be logged below, size: ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(i4);
                        o4 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.C3.LoggerManager) arg1).i(o2, o0, o3, o4);
                        arg1 = api.C3.LoggerManager.unprocessedMessages;
                        arg1 = api.f7.q.Z0(arg1);
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) arg1).next();
                        o2 = bridge.Runtime.cast(o2, api.C3.LoggerManager$a.class);
                        o3 = api.C3.LoggerManager.a;
                        o4 = ((api.C3.LoggerManager$a) o2).b();
                        o5 = ((api.C3.LoggerManager$a) o2).d();
                        o6 = ((api.C3.LoggerManager$a) o2).a();
                        o2 = ((api.C3.LoggerManager$a) o2).c();
                        ((api.C3.LoggerManager) o3).i(o4, o5, o6, o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.C3.LoggerManager.unprocessedMessages;
                        ((api.java.util.List) arg1).clear();
                        arg1 = api.C3.LoggerManager.a;
                        o2 = api.C3.LogLevel.Trace;
                        o3 = "root";
                        o4 = "All unprocessed messages has been logged";
                        ((api.C3.LoggerManager) arg1).i(o2, o0, o3, o4);
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o1);
                    return;
                case 7:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void l(Object self, Object logLevel, Object label, Object message, Object threadName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C3.LoggerManager) self).b(logLevel);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.C3.LogReentrancy.a;
                    i0 = ((api.C3.LogReentrancy) o0).m();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (threadName != null) { block = 6; continue; }
                case 5:
                    threadName = ((api.C3.LoggerManager) self).d();
                case 6:
                    o0 = api.C3.LoggerManager.sync;
                    bridge.Runtime.lock(o0);
                case 7:
                    try {
                        o1 = api.C3.LoggerManager.internalLoggers;
                        i1 = ((api.java.util.List) o1).isEmpty();
                        if (i1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o1 = api.C3.LoggerManager.unprocessedMessages;
                        o2 = api.C3.LoggerManager$a.$allocate();
                        ((api.C3.LoggerManager$a) o2).$init(logLevel, threadName, label, message);
                        ((api.java.util.List) o1).add(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    logLevel = caughtError;
                    block = 13; continue;
                case 11:
                    try {
                        o1 = api.C3.LoggerManager.a;
                        ((api.C3.LoggerManager) o1).i(logLevel, threadName, label, message);
                        logLevel = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) logLevel;
            }
        }
    }

    /** m(LC3/i;)V */
    public static void m(Object self, Object logLevel) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "logLevel";
        api.kotlin.jvm.internal.Intrinsics.g(logLevel, o0);
        iA1 = ((api.C3.LogLevel) logLevel).getNumber();
        api.C3.LoggerManager.allowedLogLevel = iA1;
        return;
    }

    /** n(LC3/e;)Ljava/lang/String; */
    public static Object n(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.Reflection.b(arg1);
                    arg1 = ((api.kotlin.reflect.KClass) arg1).getSimpleName();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "InternalLogger";
                case 2:
                    return arg1;
            }
        }
    }

    /** o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void o(Object self, Object label, Object message, Object callerThreadName) throws Throwable {
        Object o0 = null;
        o0 = "label";
        api.kotlin.jvm.internal.Intrinsics.g(label, o0);
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.LogLevel.Trace;
        ((api.C3.LoggerManager) self).l(o0, label, message, callerThreadName);
        return;
    }

    /** p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void p(Object self, Object label, Object message, Object callerThreadName) throws Throwable {
        Object o0 = null;
        o0 = "label";
        api.kotlin.jvm.internal.Intrinsics.g(label, o0);
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.C3.LogLevel.Warn;
        ((api.C3.LoggerManager) self).l(o0, label, message, callerThreadName);
        return;
    }

    /** q(LC3/e;LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void q(Object self, Object logger, Object logLevel, Object threadName, Object label, Object message) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.C3.InternalLogger) logger).e(logLevel, threadName, label, message);
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    logLevel = caughtError;
                    ((api.C3.LoggerManager) self).j(logger, logLevel);
                case 3:
                    return;
            }
        }
    }
}
