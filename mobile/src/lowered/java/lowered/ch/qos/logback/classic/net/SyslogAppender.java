package lowered.ch.qos.logback.classic.net;

/** ch.qos.logback.classic.net.SyslogAppender */
public final class SyslogAppender {
    public static final String DEFAULT_STACKTRACE_PATTERN = "\t";
    public static final String DEFAULT_SUFFIX_PATTERN = "[%thread] %logger %msg";
    /** Lch/qos/logback/classic/PatternLayout; */
    public Object stackTraceLayout;
    public String stackTracePattern;
    public boolean throwableExcluded;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).$init();
        o0 = api.ch.qos.logback.classic.PatternLayout.$allocate();
        ((api.ch.qos.logback.classic.PatternLayout) o0).$init();
        ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTraceLayout = o0;
        o0 = "\t";
        ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTracePattern = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.net.SyslogAppender) self).throwableExcluded = i0;
        return;
    }

    /** handleThrowableFirstLine(Ljava/io/OutputStream;Lch/qos/logback/classic/spi/IThrowableProxy;Ljava/lang/String;Z)V */
    public static void handleThrowableFirstLine(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    arg3 = "Caused by: ";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                case 2:
                    arg3 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getClassName();
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getMessage();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = ((api.java.lang.String) arg2).getBytes();
                    ((api.java.io.OutputStream) arg1).write(arg2);
                    ((api.java.io.OutputStream) arg1).flush();
                    return;
            }
        }
    }

    /** setupStackTraceLayout()V */
    public static void setupStackTraceLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTraceLayout;
        o0 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).getInstanceConverterMap();
        o1 = api.ch.qos.logback.classic.pattern.SyslogStartConverter.class;
        o1 = ((api.java.lang.Class) o1).getName();
        o2 = "syslogStart";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTraceLayout;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).getPrefixPattern();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTracePattern;
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).setPattern(o1);
        o0 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTraceLayout;
        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
        ((api.ch.qos.logback.core.LayoutBase) o0).setContext(o1);
        o0 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTraceLayout;
        ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).start();
        return;
    }

    /** buildLayout()Lch/qos/logback/core/Layout; */
    public static Object buildLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.PatternLayout.$allocate();
                    ((api.ch.qos.logback.classic.PatternLayout) o0).$init();
                    o1 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).getInstanceConverterMap();
                    o2 = api.ch.qos.logback.classic.pattern.SyslogStartConverter.class;
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = "syslogStart";
                    ((api.java.util.Map) o1).put(o3, o2);
                    o1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).suffixPattern;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "[%thread] %logger %msg";
                    ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).suffixPattern = o1;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).getPrefixPattern();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).suffixPattern;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).setPattern(o1);
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                    ((api.ch.qos.logback.core.LayoutBase) o0).setContext(o1);
                    ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o0).start();
                    return o0;
            }
        }
    }

    /** createOutputStream()Lch/qos/logback/core/net/SyslogOutputStream; */
    public static Object createOutputStream(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.ch.qos.logback.core.net.SyslogOutputStream.$allocate();
        o1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).getSyslogHost();
        i2 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).getPort();
        ((api.ch.qos.logback.core.net.SyslogOutputStream) o0).$init(o1, i2);
        return o0;
    }

    /** getPrefixPattern()Ljava/lang/String; */
    public static Object getPrefixPattern(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "%syslogStart{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).getFacility();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "}%nopex{}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getSeverityForEvent(Ljava/lang/Object;)I */
    public static int getSeverityForEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        iA1 = api.ch.qos.logback.classic.util.LevelToSyslogSeverity.convert(arg1);
        return iA1;
    }

    /** getStackTracePattern()Ljava/lang/String; */
    public static Object getStackTracePattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTracePattern;
        return o0;
    }

    /** isThrowableExcluded()Z */
    public static int isThrowableExcluded(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).throwableExcluded;
        return i0;
    }

    /** postProcess(Ljava/lang/Object;Ljava/io/OutputStream;)V */
    public static void postProcess(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).throwableExcluded;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
                    o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThrowableProxy();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTraceLayout;
                    arg1 = ((api.ch.qos.logback.classic.PatternLayout) o1).doLayout(arg1);
                    i1 = 1;
                case 5:
                    if (o0 == null) { block = 12; continue; }
                case 6:
                    o2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) o0).getStackTraceElementProxyArray();
                case 7:
                    try {
                        ((api.ch.qos.logback.classic.net.SyslogAppender) self).handleThrowableFirstLine(arg2, o0, arg1, i1);
                        i1 = java.lang.reflect.Array.getLength(o2);
                        i3 = 0;
                        o3 = null;
                        i4 = i3;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        if (i4 >= i1) { block = 11; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        o5 = ((Object[]) o2)[i4];
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        ((api.java.lang.StringBuilder) o6).append(arg1);
                        ((api.java.lang.StringBuilder) o6).append$2(o5);
                        o5 = ((api.java.lang.StringBuilder) o6).$toString();
                        o5 = ((api.java.lang.String) o5).getBytes();
                        ((api.java.io.OutputStream) arg2).write(o5);
                        ((api.java.io.OutputStream) arg2).flush();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    i4 = i4 + 1;
                    block = 8; continue;
                case 11:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) o0).getCause();
                    i1 = i3;
                    block = 5; continue;
                case 12:
                    return;
            }
        }
    }

    /** setStackTracePattern(Ljava/lang/String;)V */
    public static void setStackTracePattern(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SyslogAppender) self).stackTracePattern = arg1;
        return;
    }

    /** setThrowableExcluded(Z)V */
    public static void setThrowableExcluded(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SyslogAppender) self).throwableExcluded = arg1;
        return;
    }

    /** stackTraceHeaderLine(Ljava/lang/StringBuilder;Z)Z */
    public static int stackTraceHeaderLine(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).$parent$start();
        ((api.ch.qos.logback.classic.net.SyslogAppender) self).setupStackTraceLayout();
        return;
    }
}
