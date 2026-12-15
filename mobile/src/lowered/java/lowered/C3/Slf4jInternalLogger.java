package lowered.C3;

/** Slf4jInternalLogger.kt (C3.t) */
public final class Slf4jInternalLogger {
    /** LC3/n; */
    public Object log;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object rootLogDirPath) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rootLogDirPath";
                    api.kotlin.jvm.internal.Intrinsics.g(rootLogDirPath, o0);
                    ((api.C3.InternalLogger) self).$init();
                    o0 = api.C3.LoggerFactory.a;
                    o1 = api.C3.Slf4jInternalLogger.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o0 = ((api.C3.LoggerFactory) o0).b(o1);
                    ((api.C3.Slf4jInternalLogger) self).log = o0;
                    o1 = "Slf4j internal logger is initializing...";
                    ((api.C3.Logger) o0).info(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Root log directory: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(rootLogDirPath);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    o0 = api.o9.LoggerFactory.h();
                    o1 = "null cannot be cast to non-null type ch.qos.logback.core.Context";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.Context.class);
                    o1 = api.C3.FailoverRollingFileAppender.$allocate();
                    ((api.C3.FailoverRollingFileAppender) o1).$init();
                    o2 = "file";
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) o1).setName(o2);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).setContext(o0);
                    o2 = api.java.io.File.separator;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(rootLogDirPath);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o4 = "journal.log";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) o1).setFile(o3);
                    o3 = api.ch.qos.logback.classic.encoder.PatternLayoutEncoder.$allocate();
                    ((api.ch.qos.logback.classic.encoder.PatternLayoutEncoder) o3).$init();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o3).setContext(o0);
                    o4 = "%msg%n";
                    ((api.ch.qos.logback.core.pattern.PatternLayoutEncoderBase) o3).setPattern(o4);
                    ((api.ch.qos.logback.classic.encoder.PatternLayoutEncoder) o3).start();
                    ((api.ch.qos.logback.core.OutputStreamAppender) o1).setEncoder(o3);
                    o3 = api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy.$allocate();
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) o3).$init();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o3).setContext(o0);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(rootLogDirPath);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    rootLogDirPath = "journal.%d.log";
                    ((api.java.lang.StringBuilder) o4).append(rootLogDirPath);
                    rootLogDirPath = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o3).setFileNamePattern(rootLogDirPath);
                    iA1 = 5;
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) o3).setMaxHistory(iA1);
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o3).setParent(o1);
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) o3).start();
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) o1).setTriggeringPolicy(o3);
                    ((api.ch.qos.logback.core.rolling.RollingFileAppender) o1).start();
                    rootLogDirPath = "ROOT";
                    rootLogDirPath = api.o9.LoggerFactory.j(rootLogDirPath);
                    o2 = "null cannot be cast to non-null type ch.qos.logback.classic.Logger";
                    api.kotlin.jvm.internal.Intrinsics.e(rootLogDirPath, o2);
                    rootLogDirPath = bridge.Runtime.cast(rootLogDirPath, api.ch.qos.logback.classic.Logger.class);
                    o2 = api.ch.qos.logback.classic.Level.ALL;
                    ((api.ch.qos.logback.classic.Logger) rootLogDirPath).setLevel(o2);
                    ((api.ch.qos.logback.classic.Logger) rootLogDirPath).addAppender(o1);
                    rootLogDirPath = ((api.ch.qos.logback.core.Context) o0).getStatusManager();
                    rootLogDirPath = ((api.ch.qos.logback.core.status.StatusManager) rootLogDirPath).getCopyOfStatusList();
                    o0 = "getCopyOfStatusList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(rootLogDirPath, o0);
                    rootLogDirPath = ((api.java.lang.Iterable) rootLogDirPath).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) rootLogDirPath).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) rootLogDirPath).next();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.status.Status.class);
                    i1 = ((api.ch.qos.logback.core.status.Status) o0).getLevel();
                    i2 = 1;
                    o3 = "getMessage(...)";
                    if (i1 == i2) { block = 6; continue; }
                case 3:
                    i2 = 2;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    o1 = ((api.C3.Slf4jInternalLogger) self).log;
                    o0 = ((api.ch.qos.logback.core.status.Status) o0).getMessage();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.C3.Logger) o1).info(o0);
                    block = 1; continue;
                case 5:
                    o1 = ((api.C3.Slf4jInternalLogger) self).log;
                    o0 = ((api.ch.qos.logback.core.status.Status) o0).getMessage();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.C3.Logger) o1).error(o0);
                    block = 1; continue;
                case 6:
                    o1 = ((api.C3.Slf4jInternalLogger) self).log;
                    o0 = ((api.ch.qos.logback.core.status.Status) o0).getMessage();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.C3.Logger) o1).warn(o0);
                    block = 1; continue;
                case 7:
                    rootLogDirPath = ((api.C3.Slf4jInternalLogger) self).log;
                    o0 = "Slf4f internal logger is initialized";
                    ((api.C3.Logger) rootLogDirPath).info(o0);
                    return;
            }
        }
    }

    /** f(LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void f(Object self, Object logLevel, Object threadName, Object label, Object message) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "logLevel";
        api.kotlin.jvm.internal.Intrinsics.g(logLevel, o0);
        o0 = "threadName";
        api.kotlin.jvm.internal.Intrinsics.g(threadName, o0);
        o0 = "label";
        api.kotlin.jvm.internal.Intrinsics.g(label, o0);
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(message, o0);
        o0 = api.o9.LoggerFactory.j(label);
        o1 = "getLogger(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        threadName = ((api.C3.Slf4jInternalLogger) self).h(logLevel, threadName, label, message);
        ((api.C3.Slf4jInternalLogger) self).i(o0, logLevel, threadName);
        return;
    }

    /** g(LC3/i;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.Slf4jInternalLogger$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    arg1 = "\ud83d\udfeb TRACE";
                    block = 11; continue;
                case 6:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = "\ud83d\udfe9 DEBUG";
                    block = 11; continue;
                case 8:
                    arg1 = "\ud83d\udfe5 ERROR";
                    block = 11; continue;
                case 9:
                    arg1 = "\ud83d\udfe8 WARN ";
                    block = 11; continue;
                case 10:
                    arg1 = "\u2b1c INFO ";
                case 11:
                    return arg1;
            }
        }
    }

    /** h(LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object logLevel, Object threadName, Object label, Object message) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.android.icu.text.SimpleDateFormat.$allocate();
        o1 = "HH:mm:ss.SSS";
        o2 = api.java.util.Locale.US;
        ((api.android.icu.text.SimpleDateFormat) o0).$init(o1, o2);
        o1 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o1).$init();
        o0 = ((api.android.icu.text.DateFormat) o0).format(o1);
        logLevel = ((api.C3.Slf4jInternalLogger) self).g(logLevel);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = " [";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append(threadName);
        threadName = "] ";
        ((api.java.lang.StringBuilder) o1).append(threadName);
        ((api.java.lang.StringBuilder) o1).append(logLevel);
        logLevel = " ";
        ((api.java.lang.StringBuilder) o1).append(logLevel);
        ((api.java.lang.StringBuilder) o1).append(label);
        logLevel = " \u2014 ";
        ((api.java.lang.StringBuilder) o1).append(logLevel);
        ((api.java.lang.StringBuilder) o1).append(message);
        logLevel = ((api.java.lang.StringBuilder) o1).$toString();
        return logLevel;
    }

    /** i(Lo9/c;LC3/i;Ljava/lang/String;)V */
    public static void i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C3.Slf4jInternalLogger$a.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    if (iA2 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA2 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA2 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA2 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA2 != i0) { block = 6; continue; }
                case 5:
                    ((api.o9.Logger) arg1).trace(arg3);
                    block = 11; continue;
                case 6:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    ((api.o9.Logger) arg1).debug(arg3);
                    block = 11; continue;
                case 8:
                    ((api.o9.Logger) arg1).error(arg3);
                    block = 11; continue;
                case 9:
                    ((api.o9.Logger) arg1).warn(arg3);
                    block = 11; continue;
                case 10:
                    ((api.o9.Logger) arg1).info(arg3);
                case 11:
                    return;
            }
        }
    }
}
