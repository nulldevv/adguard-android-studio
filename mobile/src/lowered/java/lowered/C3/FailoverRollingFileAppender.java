package lowered.C3;

/** FailoverRollingFileAppender.kt (C3.d) */
public final class FailoverRollingFileAppender {
    public String logTag;
    /** Ljava/lang/Object; */
    public Object syncRoot;
    public int checkPeriod;
    public long lastCheckTime;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).$init();
        o0 = api.C3.FailoverRollingFileAppender.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        o0 = ((api.kotlin.reflect.KClass) o0).getSimpleName();
        ((api.C3.FailoverRollingFileAppender) self).logTag = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.C3.FailoverRollingFileAppender) self).syncRoot = o0;
        i0 = 10000;
        ((api.C3.FailoverRollingFileAppender) self).checkPeriod = i0;
        l0 = api.java.lang.System.currentTimeMillis();
        ((api.C3.FailoverRollingFileAppender) self).lastCheckTime = l0;
        return;
    }

    /** doAppend(Ljava/lang/Object;)V */
    public static void doAppend(Object self, Object event) throws Throwable {
        ((api.C3.FailoverRollingFileAppender) self).f();
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$parent$doAppend(event);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C3.FailoverRollingFileAppender) self).syncRoot;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        l1 = api.java.lang.System.currentTimeMillis();
                        l3 = ((api.C3.FailoverRollingFileAppender) self).lastCheckTime;
                        l1 = l1 - l3;
                        i3 = ((api.C3.FailoverRollingFileAppender) self).checkPeriod;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    l3 = (long) i3;
                    i1 = Long.compare(l1, l3);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    try {
                        o1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                        ((api.java.util.concurrent.locks.ReentrantLock) o1).lock();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.ch.qos.logback.core.rolling.RollingFileAppender) self).getFile();
                        o2 = api.java.io.File.$allocate();
                        ((api.java.io.File) o2).$init(o1);
                        i2 = ((api.java.io.File) o2).exists();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 6:
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    try {
                        l1 = api.java.lang.System.currentTimeMillis();
                        ((api.C3.FailoverRollingFileAppender) self).lastCheckTime = l1;
                        o1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.concurrent.locks.ReentrantLock) o1).unlock();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 19; continue;
                case 10:
                    o1 = caughtError;
                    block = 23; continue;
                case 11:
                    try {
                        i2 = ((api.ch.qos.logback.core.FileAppender) self).openFile(o1);
                        if (i2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.C3.FailoverRollingFileAppender) self).logTag;
                        o2 = "Log file has been recovered";
                        api.android.util.Log.i(o1, o2);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o1 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o2 = ((api.C3.FailoverRollingFileAppender) self).logTag;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Failed to open file ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.android.util.Log.i(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        l1 = api.java.lang.System.currentTimeMillis();
                        ((api.C3.FailoverRollingFileAppender) self).lastCheckTime = l1;
                        o1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    block = 8; continue;
                case 17:
                    try {
                        o2 = ((api.C3.FailoverRollingFileAppender) self).logTag;
                        o3 = "Can\'t recover log file";
                        api.io.sentry.android.core.SentryLogcatAdapter.g(o2, o3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 18:
                    try {
                        l1 = api.java.lang.System.currentTimeMillis();
                        ((api.C3.FailoverRollingFileAppender) self).lastCheckTime = l1;
                        o1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    bridge.Runtime.unlock(o0);
                    return;
                case 21:
                    o1 = caughtError;
                case 22:
                    try {
                        l2 = api.java.lang.System.currentTimeMillis();
                        ((api.C3.FailoverRollingFileAppender) self).lastCheckTime = l2;
                        o2 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                        ((api.java.util.concurrent.locks.ReentrantLock) o2).unlock();
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 23:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
